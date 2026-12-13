package com.fuint.module.tz.service.giftcard;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class GiftCardQrcodeHelper {


    /**
     * @param backGroundImg
     * @param qrCodeImg
     * @param cardNo        标题
     * @return BufferedImage
     * @throws IOException
     */
    public static BufferedImage mergeImage(BufferedImage backGroundImg, Image qrCodeImg, String cardNo)
            throws IOException {
        Font font = new Font("微软雅黑", Font.BOLD, 21);
        int w1 = backGroundImg.getWidth();
        int h1 = backGroundImg.getHeight();
        int w2 = qrCodeImg.getWidth(null);
        int h2 = qrCodeImg.getHeight(null);
        BufferedImage newImage = new BufferedImage(
                w1, h1,
                BufferedImage.TYPE_INT_RGB);
        ;
        // 新的图
        Graphics2D graphics = (Graphics2D) newImage.getGraphics();
        //设置透明  start
//        newImage = graphics.getDeviceConfiguration().createCompatibleImage(w1, h1, Transparency.TRANSLUCENT);
//        graphics = newImage.createGraphics();
        graphics.drawImage(backGroundImg, 0, 0,
                null);
        graphics.drawImage(qrCodeImg, (newImage.getWidth()) / 2 - (w2 / 2), 15,
                null);
        graphics.setFont(font);
        graphics.setColor(Color.BLACK);
        char[] array = cardNo.toCharArray();
        int orgStringWight = graphics.getFontMetrics().stringWidth(cardNo);
        double scale = orgStringWight / 176.0;
        int orgStringLength = cardNo.length();
        int tempx = (w1 - w2) / 2 + 5;
        int startY = 230;
        for (char c : array) {
            graphics.drawString(String.valueOf(c), tempx, startY);
            tempx = (int) (tempx + (double) orgStringWight / (double) orgStringLength * (1 + scale));
        }
        return newImage;
    }


}
