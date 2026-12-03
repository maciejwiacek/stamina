package com.mwiacek.stamina.service;

import com.mwiacek.stamina.dto.CompleteBlockResponse;
import com.mwiacek.stamina.dto.CreateScheduleBlockRequest;
import com.mwiacek.stamina.dto.ScheduleBlockResponse;
import com.mwiacek.stamina.entity.ScheduleBlock;
import com.mwiacek.stamina.entity.ScheduleBlockType;
import com.mwiacek.stamina.repository.ScheduleBlockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleBlockService {

    private final ScheduleBlockRepository scheduleBlockRepository;
    private final Clock clock;

    @Transactional(readOnly = true)
    public List<ScheduleBlock> getTodayBlocks() {
        LocalDate today = LocalDate.now(clock);
        return scheduleBlockRepository.findByDate(today);
    }

    @Transactional
    public ScheduleBlockResponse createBlock(CreateScheduleBlockRequest request) {
        ScheduleBlock block = ScheduleBlock.builder()
                .title(request.title())
                .type(request.type())
                .date(request.date())
                .startTime(request.startTime())
                .endTime(request.endTime())
                .completed(false)
                .xpValue(request.type().equals(ScheduleBlockType.WORK) ? 150 : 170)
                .build();

        ScheduleBlock saved = scheduleBlockRepository.save(block);
        return ScheduleBlockResponse.toDto(saved);
    }

    @Transactional
    public CompleteBlockResponse completeBlockAndGetXP(Long id) {
        ScheduleBlock block = scheduleBlockRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Schedule block with id " + id + " not found"
                ));

        if (block.isCompleted()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Block already completed");
        }

        block.setCompleted(true);

        return new CompleteBlockResponse(block.getId(), block.isCompleted(), block.getXpValue());
    }
}
