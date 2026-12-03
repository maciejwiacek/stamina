import { Component } from '@angular/core';
import {LucideCircleX, LucidePlay} from '@lucide/angular';

@Component({
  selector: 'app-home',
  imports: [
    LucidePlay,
    LucideCircleX
  ],
  templateUrl: './home.page.html',
  styleUrl: './home.page.css',
})
export class HomePage {}
