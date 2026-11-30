package com.example.localsmartrestaurant.service.printer;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE,makeFinal = true)
public class PrinterServiceImplement implements PrinterService {

    @Override
    public List<String> getAllPrinterName() {
        PrintService[] services =
                PrintServiceLookup.lookupPrintServices(null, null);
        return List.of(services).stream().map(x->x.getName()).toList();
    }


}
