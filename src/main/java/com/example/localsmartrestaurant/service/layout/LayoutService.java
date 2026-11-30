package com.example.localsmartrestaurant.service.layout;

import com.example.localsmartrestaurant.dto.PrintJobDto;
import com.example.localsmartrestaurant.dto.PrinterDto;

public interface LayoutService {
    byte[] generateLayout(PrintJobDto job);
    byte[] generateTestLayout(PrinterDto printer);
}
