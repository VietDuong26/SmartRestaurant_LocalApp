package com.example.localsmartrestaurant.common;

public final class Constant {
 public static final String receiptLayout =
            "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<!DOCTYPE html>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "    <title>Document</title>\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0; padding:0;\">\n" +
            "    <div style=\"width:544px; font-size:35px; font-family:Arial, Helvetica, sans-serif;\">\n" +
            "\n" +
            "        <div style=\"font-size:50px; text-align:center; font-weight:bold;text-transform: uppercase;\">\n" +
            "            {{shopName}}\n" +
            "        </div>\n" +
            "\n" +
            "        <div style=\"text-align:center; font-weight:bold;\">\n" +
            "            {{type}}\n" +
            "        </div>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse;\">\n" +
            "            <tr>\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "                    <div>Số hóa đơn:</div>\n" +
            "                 </td>\n"+
            "                <td style=\"width:60%;text-align:right\">\n" +
            "                 <div>#{{orderId}}</div>\n" +
            "                 </td>\n"+
            "            </tr>"+
            "            <tr>\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "                    <div>Bàn:</div>\n" +
            "                 </td>\n"+
            "                <td style=\"width:60%;text-align:right\">\n" +
            "                 <div>{{tableName+areaName}}</div>\n" +
            "                 </td>\n"+
            "            </tr>"+
            "            <tr>\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "                    <div>Giờ vào:</div>\n" +
            "                 </td>\n"+
            "                <td style=\"width:60%;text-align:right\">\n" +
            "                 <div>{{createdAt}}</div>\n" +
            "                 </td>\n"+
            "            </tr>"+
            "            <tr>\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "                    <div>Giờ in:</div>\n" +
            "                 </td>\n"+
            "                <td style=\"width:60%;text-align:right\">\n" +
            "                 <div>{{printedAt}}</div>\n" +
            "                 </td>\n"+
            "            </tr>"+
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse; table-layout:fixed;\">\n" +
            "            <colgroup>\n" +
            "                <col style=\"width:50%;\" />\n" +
            "                <col style=\"width:8%;\" />\n" +
            "                <col style=\"width:42%;\" />\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "                <td>Tên món</td>\n" +
            "                <td style=\"text-align:center;\">SL</td>\n" +
            "                <td style=\"text-align:right;\">Tạm tính</td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "                <td colspan=\"3\">\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n{{itemList}}" +
            "            <tr>\n" +
            "                <td colspan=\"3\">\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "                <td>\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center; vertical-align:bottom;\">\n" +
            "                    {{totalItems}}\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">{{totalPrice}}&#8363;</td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "                <td colspan=\"3\">\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px;\">\n" +
            "                <td colspan=\"2\">\n" +
            "                    <div>Thanh toán</div>\n" +
            "                </td>\n" +
            "                <td style=\"text-align:right;\">\n" +
            "                    <div>{{paymentMethod}}</div>\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px; font-weight:bold;\">\n" +
            "                <td colspan=\"2\">\n" +
            "                    <div>Tổng tiền</div>\n" +
            "                </td>\n" +
            "                <td style=\"text-align:right;\">\n" +
            "                    <div>{{totalPrice}}&#8363;</div>\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" + "<hr style=\"border-top: 1px dashed #000;\" />\n" +
            "        <div\n" +
            "            style=\"text-align: center;font-size: 20px;\">\n" +
            "            <div style=\"text-transform: uppercase;width: 100%;\">{{shopName}}</div>\n" +
            "            <div>Địa chỉ: {{shopAddress}}</div>\n" +
            "            <div>SĐT: {{shopPhoneNumber}}</div>\n" +
            "            <div>Cảm ơn quý khách! Hẹn gặp lại</div>\n" +
            "        </div>" +
            "    </div>\n" +
            "</body>\n" +
            "</html>\n";
    public static final String kitchenLayout = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<!DOCTYPE html>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "    <title>Document</title>\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0;padding:0;font-size:35px\">\n" +
            "    <div style=\"width:544px;margin-left:16px;margin-right:16px;\">\n" +
            "\n" +
            "        <div style=\"font-weight:bold;font-size:50px;text-align:center;text-transform:uppercase;\">{{type}}</div>\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;\">\n" +
            "            <tr>\n" +
            "                <td style=\"width:40%;font-weight:bold;vertical-align:top;\">\n" +
            "                    <div>Bàn:</div>\n" +
            "                    <div>Người đặt:</div>\n" +
            "                    <div>Thời gian:</div>\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right;vertical-align:top;\">\n" +
            "                    <div>{{tableName+areaName}}</div>\n" +
            "                    <div>{{userName}}</div>\n" +
            "                    <div>{{createdAt}}</div>\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;table-layout:fixed;\">\n" +
            "            <colgroup>\n" +
            "                <col style=\"width:75%;\" />\n" +
            "                <col style=\"width:25%;\" />\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "                <td>Tên món</td>\n" +
            "                <td style=\"text-align:right;\">SL</td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "                <td colspan=\"2\">\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n{{itemList}}" +
            "            <tr>\n" +
            "                <td colspan=\"2\">\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "                </td>\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "                <td>\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">{{totalItems}}</td>\n" +
            "            </tr>\n" +
            "        </table>\n" +
            "\n" +
            "    </div>\n" +
            "</body>\n" +
            "\n" +
            "</html>";
    public static final String kitchenOrderTestLayout="<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "\n" +
            "    <title>Document</title>\n" +
            "\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0;padding:0;font-size:35px\">\n" +
            "\n" +
            "    <div style=\"width:544px;margin-left:16px;margin-right:16px;\">\n" +
            "\n" +
            "        <div style=\"font-weight:bold;font-size:50px;text-align:center;text-transform:uppercase;\">PHIẾU MÓN</div>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;\">\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%;font-weight:bold;vertical-align:top;\">\n" +
            "\n" +
            "                    <div>Bàn:</div>\n" +
            "\n" +
            "                    <div>Người đặt:</div>\n" +
            "\n" +
            "                    <div>Thời gian:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right;vertical-align:top;\">\n" +
            "\n" +
            "                    <div>Bàn 01-Khu A</div>\n" +
            "\n" +
            "                    <div>Nguyen Van A</div>\n" +
            "\n" +
            "                    <div>2026-11-28T20:34:05.189439900</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;table-layout:fixed;\">\n" +
            "\n" +
            "            <colgroup>\n" +
            "\n" +
            "                <col style=\"width:75%;\" />\n" +
            "\n" +
            "                <col style=\"width:25%;\" />\n" +
            "\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "\n" +
            "                <td>Tên món</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">SL</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Nuoc cam</div>\n" +
            "\n" +
            "                    <div style=\"font-style:italic\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Coca</div>\n" +
            "\n" +
            "                    <div style=\"font-style:italic\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">2</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "    </div>\n" +
            "\n" +
            "</body>\n" +
            "\n" +
            "</html>";
    public static final String voidItemTestLayout="<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "\n" +
            "    <title>Document</title>\n" +
            "\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0;padding:0;font-size:35px\">\n" +
            "\n" +
            "    <div style=\"width:544px;margin-left:16px;margin-right:16px;\">\n" +
            "\n" +
            "        <div style=\"font-weight:bold;font-size:50px;text-align:center;text-transform:uppercase;\">XÓA MÓN</div>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;\">\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%;font-weight:bold;vertical-align:top;\">\n" +
            "\n" +
            "                    <div>Bàn:</div>\n" +
            "\n" +
            "                    <div>Người đặt:</div>\n" +
            "\n" +
            "                    <div>Thời gian:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right;vertical-align:top;\">\n" +
            "\n" +
            "                    <div>Bàn 01-Khu A</div>\n" +
            "\n" +
            "                    <div>Nguyen Van A</div>\n" +
            "\n" +
            "                    <div>2026-11-28T20:34:05.189440</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%;border-collapse:collapse;table-layout:fixed;\">\n" +
            "\n" +
            "            <colgroup>\n" +
            "\n" +
            "                <col style=\"width:75%;\" />\n" +
            "\n" +
            "                <col style=\"width:25%;\" />\n" +
            "\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "\n" +
            "                <td>Tên món</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">SL</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;text-decoration: line-through;\">Nuoc cam</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <hr style=\"border:none;border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "    </div>\n" +
            "\n" +
            "</body>\n" +
            "\n" +
            "</html>";
    public static final String provisionalBillTestLayout="<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "\n" +
            "    <title>Document</title>\n" +
            "\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0; padding:0;\">\n" +
            "\n" +
            "    <div style=\"width:544px; font-size:35px; font-family:Arial, Helvetica, sans-serif;\">\n" +
            "\n" +
            "        <div style=\"font-size:50px; text-align:center; font-weight:bold;text-transform: uppercase;\">\n" +
            "            SHOP ABC\n" +
            "        </div>\n" +
            "\n" +
            "        <div style=\"text-align:center; font-weight:bold;\">\n" +
            "            Hóa đơn tạm tính\n" +
            "        </div>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse;\">\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Số hóa đơn:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>#99</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Bàn:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>Bàn 01-Khu A</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Giờ vào:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>2026-11-28T20:34:05.189440</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Giờ in:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>2026-11-28T20:37:29.489733500</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse; table-layout:fixed;\">\n" +
            "\n" +
            "            <colgroup>\n" +
            "\n" +
            "                <col style=\"width:50%;\" />\n" +
            "\n" +
            "                <col style=\"width:8%;\" />\n" +
            "\n" +
            "                <col style=\"width:42%;\" />\n" +
            "\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "\n" +
            "                <td>Tên món</td>\n" +
            "\n" +
            "                <td style=\"text-align:center;\">SL</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">Tạm tính</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Nuoc cam</div>\n" +
            "\n" +
            "                    <div>15000.00</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">15000.00</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Coca</div>\n" +
            "\n" +
            "                    <div>15000.00</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">15000.00</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center; vertical-align:bottom;\">\n" +
            "                    2\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">30000.00₫</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px;\">\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <div>Thanh toán</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">\n" +
            "\n" +
            "                    <div>Chưa thanh toán</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px; font-weight:bold;\">\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <div>Tổng tiền</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">\n" +
            "\n" +
            "                    <div>30000.00₫</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top: 1px dashed #000;\" />\n" +
            "\n" +
            "        <div style=\"text-align: center;font-size: 20px;\">\n" +
            "\n" +
            "            <div style=\"text-transform: uppercase;width: 100%;\">SHOP ABC</div>\n" +
            "\n" +
            "            <div>Địa chỉ: ABC</div>\n" +
            "\n" +
            "            <div>SĐT: 0987654321</div>\n" +
            "\n" +
            "            <div>Cảm ơn quý khách! Hẹn gặp lại</div>\n" +
            "\n" +
            "        </div>\n" +
            "\n" +
            "    </div>\n" +
            "\n" +
            "</body>\n" +
            "\n" +
            "</html>";
    public static final String receiptTestLayout="<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n" +
            "<html xmlns=\"http://www.w3.org/1999/xhtml\" lang=\"vi\">\n" +
            "\n" +
            "<head>\n" +
            "\n" +
            "    <meta charset=\"UTF-8\" />\n" +
            "\n" +
            "    <title>Document</title>\n" +
            "\n" +
            "</head>\n" +
            "\n" +
            "<body style=\"margin:0; padding:0;\">\n" +
            "\n" +
            "    <div style=\"width:544px; font-size:35px; font-family:Arial, Helvetica, sans-serif;\">\n" +
            "\n" +
            "        <div style=\"font-size:50px; text-align:center; font-weight:bold;text-transform: uppercase;\">\n" +
            "            SHOP ABC\n" +
            "        </div>\n" +
            "\n" +
            "        <div style=\"text-align:center; font-weight:bold;\">\n" +
            "            Hóa đơn thanh toán\n" +
            "        </div>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse;\">\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Số hóa đơn:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>#99</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Bàn:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>Bàn 01-Khu A</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Giờ vào:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>2026-11-28T20:34:05.189440</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td style=\"width:40%; font-weight:bold;\">\n" +
            "\n" +
            "                    <div>Giờ in:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"width:60%;text-align:right\">\n" +
            "\n" +
            "                    <div>2026-11-28T20:37:29.489733500</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top:1px dashed #000;\" />\n" +
            "\n" +
            "        <table style=\"width:100%; border-collapse:collapse; table-layout:fixed;\">\n" +
            "\n" +
            "            <colgroup>\n" +
            "\n" +
            "                <col style=\"width:50%;\" />\n" +
            "\n" +
            "                <col style=\"width:8%;\" />\n" +
            "\n" +
            "                <col style=\"width:42%;\" />\n" +
            "\n" +
            "            </colgroup>\n" +
            "\n" +
            "            <tr style=\"font-weight:bold;\">\n" +
            "\n" +
            "                <td>Tên món</td>\n" +
            "\n" +
            "                <td style=\"text-align:center;\">SL</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">Tạm tính</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Nuoc cam</div>\n" +
            "\n" +
            "                    <div>15000.00</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">15000.00</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Coca</div>\n" +
            "\n" +
            "                    <div>15000.00</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center;vertical-align:bottom;\">1</td>\n" +
            "\n" +
            "                <td style=\"text-align:right;vertical-align:bottom;\">15000.00</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td>\n" +
            "\n" +
            "                    <div style=\"font-weight:bold;\">Tổng số món:</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:center; vertical-align:bottom;\">\n" +
            "                    2\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">30000.00₫</td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr>\n" +
            "\n" +
            "                <td colspan=\"3\">\n" +
            "\n" +
            "                    <hr style=\"border:none; border-top:1px dashed #000;\" />\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px;\">\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <div>Thanh toán</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">\n" +
            "\n" +
            "                    <div>CASH</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "            <tr style=\"font-size:35px; font-weight:bold;\">\n" +
            "\n" +
            "                <td colspan=\"2\">\n" +
            "\n" +
            "                    <div>Tổng tiền</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "                <td style=\"text-align:right;\">\n" +
            "\n" +
            "                    <div>30000.00₫</div>\n" +
            "\n" +
            "                </td>\n" +
            "\n" +
            "            </tr>\n" +
            "\n" +
            "        </table>\n" +
            "\n" +
            "        <hr style=\"border-top: 1px dashed #000;\" />\n" +
            "\n" +
            "        <div style=\"text-align: center;font-size: 20px;\">\n" +
            "\n" +
            "            <div style=\"text-transform: uppercase;width: 100%;\">SHOP ABC</div>\n" +
            "\n" +
            "            <div>Địa chỉ: ABC</div>\n" +
            "\n" +
            "            <div>SĐT: 0987654321</div>\n" +
            "\n" +
            "            <div>Cảm ơn quý khách! Hẹn gặp lại</div>\n" +
            "\n" +
            "        </div>\n" +
            "\n" +
            "    </div>\n" +
            "\n" +
            "</body>\n" +
            "\n" +
            "</html>";
}
