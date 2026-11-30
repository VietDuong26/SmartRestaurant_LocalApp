package com.example.localsmartrestaurant.service.layout;

import com.example.localsmartrestaurant.dto.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.anastaciocintra.escpos.EscPos;
import com.github.anastaciocintra.escpos.image.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.xhtmlrenderer.resource.XMLResource;
import org.xhtmlrenderer.swing.Java2DRenderer;

import static com.example.localsmartrestaurant.common.Constant.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LayoutServiceImplement implements LayoutService {
    ObjectMapper objectMapper;


    @Override
    public byte[] generateLayout(PrintJobDto job) {
        return convertToByteLayout(generateHtmlLayout(job));
    }

    @Override
    public byte[] generateTestLayout(PrinterDto printer) {
        switch (printer.getRuleName()) {
            case "KITCHEN_ORDER" -> {
                return convertToByteLayout(kitchenOrderTestLayout);
            }
            case "VOID_ITEM" -> {
                return convertToByteLayout(voidItemTestLayout);
            }
            case "PROVISIONAL_BILL" -> {
                return convertToByteLayout(provisionalBillTestLayout);
            }
            case "RECEIPT" -> {
                return convertToByteLayout(receiptTestLayout);
            }
            default -> {
                return new byte[0];
            }
        }
    }

    private byte[] convertToByteLayout(String htmlLayout) {
        try {
            Document document = XMLResource.load(
                    new ByteArrayInputStream(
                            htmlLayout.getBytes(StandardCharsets.UTF_8)
                    )
            ).getDocument();

            Java2DRenderer renderer = new Java2DRenderer(
                    document,
                    576
            );

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            EscPos escPos = new EscPos(output);
            BufferedImage image = renderer.getImage();
            RasterBitImageWrapper imageWrapper = new RasterBitImageWrapper();

            Bitonal algorithm = new BitonalThreshold();

            EscPosImage escposImage = new EscPosImage(
                    new CoffeeImageImpl(image),
                    algorithm
            );
            escPos.write(imageWrapper, escposImage);
            escPos.feed(5);
            escPos.cut(EscPos.CutMode.FULL);
            escPos.close();
            byte[] data = output.toByteArray();
            return data;
        } catch (Exception e) {
            log.error("Error", e);
        }
        return new byte[0];
    }

    private String generateHtmlLayout(PrintJobDto job) {
        try {
            switch (job.getType()) {
                case "KITCHEN_ORDER" -> {
                    KitchenContentData kitchenContentData =
                            objectMapper.readValue(job.getContentData(), KitchenContentData.class);
                    String layout = kitchenLayout
                            .replace("{{type}}", "PHIẾU MÓN")
                            .replace("{{tableName+areaName}}", kitchenContentData.getTableName()
                                    + "-" + kitchenContentData.getAreaName())
                            .replace("{{userName}}", "" + kitchenContentData.getUserName())
                            .replace("{{createdAt}}", kitchenContentData.getCreatedAt().toString())
                            .replace("{{totalItems}}", kitchenContentData.getTotalItems().toString());
                    String itemList = "";
                    for (OrderItemDto item : kitchenContentData.getItems()) {
                        itemList += "            <tr>\n" +
                                "                <td>\n" +
                                "                    <div style=\"font-weight:bold;\">" + item.getProductName() + "</div>\n";
                        if (item.getNote() != null) {
                            itemList += "<div style=\"font-style:italic\">" + item.getNote() + "</div>\n";
                        }
                        itemList += "                </td>\n" +
                                "\n" +
                                "                <td style=\"text-align:right;vertical-align:bottom;\">" + item.getQuantity() + "</td>\n" +
                                "            </tr>\n" +
                                "\n";
                    }
                    return layout.replace("{{itemList}}", itemList);
                }
                case "VOID_ITEM" -> {
                    KitchenContentData kitchenContentData =
                            objectMapper.readValue(job.getContentData(), KitchenContentData.class);
                    String layout = kitchenLayout
                            .replace("{{type}}", "XÓA MÓN")
                            .replace("{{tableName+areaName}}", kitchenContentData.getTableName()
                                    + "-" + kitchenContentData.getAreaName())
                            .replace("{{userName}}", "" + kitchenContentData.getUserName())
                            .replace("{{createdAt}}", kitchenContentData.getCreatedAt().toString())
                            .replace("{{totalItems}}", kitchenContentData.getTotalItems().toString());
                    String itemList = "";
                    for (OrderItemDto item : kitchenContentData.getItems()) {
                        itemList += "            <tr>\n" +
                                "                <td>\n" +
                                "                    <div style=\"font-weight:bold;text-decoration: line-through;\">" + item.getProductName() + "</div>\n";
                        itemList += "                </td>\n" +
                                "\n" +
                                "                <td style=\"text-align:right;vertical-align:bottom;\">" + item.getQuantity() + "</td>\n" +
                                "            </tr>\n" +
                                "\n";
                    }
                    return layout.replace("{{itemList}}", itemList);
                }
                case "RECEIPT" -> {
                    ReceiptContentData receiptContentData =
                            objectMapper.readValue(job.getContentData(), ReceiptContentData.class);
                    String layout = receiptLayout
                            .replace("{{shopName}}", receiptContentData.getShopName())
                            .replace("{{orderId}}", receiptContentData.getOrderId().toString())
                            .replace("{{type}}", "Hóa đơn thanh toán")
                            .replace("{{tableName+areaName}}", receiptContentData.getTableName()
                                    + "-" + receiptContentData.getAreaName())
                            .replace("{{createdAt}}", receiptContentData.getCreatedAt().toString())
                            .replace("{{printedAt}}", LocalDateTime.now().toString())
                            .replace("{{totalItems}}", receiptContentData.getTotalItems().toString())
                            .replace("{{totalPrice}}", receiptContentData.getTotalAmount().toString())
                            .replace("{{shopAddress}}", receiptContentData.getShopAddress())
                            .replace("{{shopPhoneNumber}}", receiptContentData.getPhoneNumber())
                            .replace("{{paymentMethod}}", receiptContentData.getPaymentMethod());
                    StringBuilder itemList = new StringBuilder();

                    for (OrderItemDto item : receiptContentData.getItems()) {

                        itemList.append("            <tr>\n")
                                .append("                <td>\n")
                                .append("                    <div style=\"font-weight:bold;\">")
                                .append(item.getProductName())
                                .append("</div>\n");

                        if (item.getNote() != null && !item.getNote().isBlank()) {
                            itemList.append("                    <div style=\"font-style:italic;\">")
                                    .append(item.getNote())
                                    .append("</div>\n");
                        }

                        itemList.append("                    <div>")
                                .append(item.getPrice())
                                .append("</div>\n")
                                .append("                </td>\n")
                                .append("                <td style=\"text-align:center;vertical-align:bottom;\">")
                                .append(item.getQuantity())
                                .append("</td>\n")
                                .append("                <td style=\"text-align:right;vertical-align:bottom;\">")
                                .append(item.getTotalPrice())
                                .append("</td>\n")
                                .append("            </tr>\n");
                    }

                    return layout.replace("{{itemList}}", itemList);
                }
                case "PROVISIONAL_BILL" -> {
                    ReceiptContentData receiptContentData =
                            objectMapper.readValue(job.getContentData(), ReceiptContentData.class);
                    String layout = receiptLayout
                            .replace("{{shopName}}", receiptContentData.getShopName())
                            .replace("{{orderId}}", receiptContentData.getOrderId().toString())
                            .replace("{{type}}", "Hóa đơn tạm tính")
                            .replace("{{tableName+areaName}}", receiptContentData.getTableName()
                                    + "-" + receiptContentData.getAreaName())
                            .replace("{{createdAt}}", receiptContentData.getCreatedAt().toString())
                            .replace("{{printedAt}}", LocalDateTime.now().toString())
                            .replace("{{totalItems}}", receiptContentData.getTotalItems().toString())
                            .replace("{{totalPrice}}", receiptContentData.getTotalAmount().toString())
                            .replace("{{shopAddress}}", receiptContentData.getShopAddress())
                            .replace("{{shopPhoneNumber}}", receiptContentData.getPhoneNumber())
                            .replace("{{paymentMethod}}", "Chưa thanh toán");
                    StringBuilder itemList = new StringBuilder();

                    for (OrderItemDto item : receiptContentData.getItems()) {

                        itemList.append("            <tr>\n")
                                .append("                <td>\n")
                                .append("                    <div style=\"font-weight:bold;\">")
                                .append(item.getProductName())
                                .append("</div>\n");

                        if (item.getNote() != null && !item.getNote().isBlank()) {
                            itemList.append("                    <div style=\"font-style:italic;\">")
                                    .append(item.getNote())
                                    .append("</div>\n");
                        }

                        itemList.append("                    <div>")
                                .append(item.getPrice())
                                .append("</div>\n")
                                .append("                </td>\n")
                                .append("                <td style=\"text-align:center;vertical-align:bottom;\">")
                                .append(item.getQuantity())
                                .append("</td>\n")
                                .append("                <td style=\"text-align:right;vertical-align:bottom;\">")
                                .append(item.getTotalPrice())
                                .append("</td>\n")
                                .append("            </tr>\n");
                    }

                    return layout.replace("{{itemList}}", itemList);
                }
            }
        } catch (Exception e) {
            log.error("Error", e);
        }
        return null;
    }


}
