package com.example.localsmartrestaurant.service.host;


import com.example.localsmartrestaurant.dto.MessageRequest;
import com.example.localsmartrestaurant.dto.PrintJobDto;
import com.example.localsmartrestaurant.dto.PrinterDto;
import com.example.localsmartrestaurant.dto.RegistRequest;
import com.example.localsmartrestaurant.service.layout.LayoutService;
import com.example.localsmartrestaurant.service.printer.PrinterService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.stereotype.Service;

import javax.print.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

import static java.awt.Desktop.Action.PRINT;


@Slf4j
@Service
@RequiredArgsConstructor
public class HostServiceImplement implements HostService {
    final LayoutService layoutService;

    final PrinterService printerService;

    final ObjectMapper objectMapper;
    @Value("${app.destination}")
    String destination;

    StompSession session;

    @Override
    public void setSession(StompSession session) {
        this.session = session;
    }


    @Override
    public void handleMessage(MessageRequest message) {
        switch (message.getCommand()) {
            case GET_PRINTERS -> getPrinters(message);

            case PRINT -> print(message);

            case TEST_PRINT -> testPrint(message);
        }
    }

    private void getPrinters(MessageRequest message) {
        session.send(destination + "/printers", new MessageRequest<>(message.getId(),
                message.getCommand(),
                printerService.getAllPrinterName()));
    }

    private void print(MessageRequest<PrintJobDto> message) {
        try {
            PrintJobDto job = objectMapper.convertValue(message.getT(), PrintJobDto.class);
            createPrintJob(job.getPrinterSystemName(), layoutService.generateLayout(job));
        } catch (Exception e) {
            log.error("Error:", e);
        }
    }

    private void testPrint(MessageRequest<PrinterDto> message) {
        try {
            PrinterDto printer = objectMapper.convertValue(message.getT(), PrinterDto.class);
            createPrintJob(printer.getSystemName(), layoutService.generateTestLayout(printer));
        } catch (Exception e) {
            log.error("Error:", e);
        }
    }

    private void createPrintJob(String printerSystemName, byte[] byteLayout) throws PrintException {
        PrintService printer = Arrays.stream(PrintServiceLookup.lookupPrintServices(null, null))
                .filter(x -> x.getName().equals(printerSystemName)).findFirst().orElse(null);
        if (printer == null) {
            log.error("Không tìm thấy máy in");
        }
        DocPrintJob printJob = printer.createPrintJob();
        Doc doc = new SimpleDoc(
                byteLayout,
                DocFlavor.BYTE_ARRAY.AUTOSENSE,
                null
        );
        printJob.print(doc, null);
    }
}
