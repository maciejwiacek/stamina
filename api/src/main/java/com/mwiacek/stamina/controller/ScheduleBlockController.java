package com.mwiacek.stamina.controller;

import com.mwiacek.stamina.dto.CompleteBlockResponse;
import com.mwiacek.stamina.dto.CreateScheduleBlockRequest;
import com.mwiacek.stamina.dto.ScheduleBlockResponse;
import com.mwiacek.stamina.entity.ScheduleBlock;
import com.mwiacek.stamina.service.ScheduleBlockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocks")
@RequiredArgsConstructor
public class ScheduleBlockController {

    private final ScheduleBlockService scheduleBlockService;

    @GetMapping
    public ResponseEntity<List<ScheduleBlock>> getTodayBlocks() {
        return new ResponseEntity<>(scheduleBlockService.getTodayBlocks(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ScheduleBlockResponse> createBlock(@RequestBody CreateScheduleBlockRequest request) {
        return new ResponseEntity<>(scheduleBlockService.createBlock(request), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<CompleteBlockResponse> completeBlockAndGetXP(@PathVariable Long id) {
        return new ResponseEntity<>(scheduleBlockService.completeBlockAndGetXP(id), HttpStatus.OK);
    }

}
