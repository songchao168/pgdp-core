/*     */ package com.pgdp.core.qr;
/*     */ 
/*     */ import com.google.zxing.BarcodeFormat;
/*     */ import com.google.zxing.EncodeHintType;
/*     */ import com.google.zxing.MultiFormatWriter;
/*     */ import com.google.zxing.WriterException;
/*     */ import com.google.zxing.common.BitMatrix;
/*     */ import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.Graphics;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Image;
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.image.AffineTransformOp;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.imageio.ImageIO;
/*     */ import org.slf4j.Logger;
/*     */ import org.slf4j.LoggerFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImgQrTool
/*     */ {
/*  31 */   private static Logger log = LoggerFactory.getLogger(ImgQrTool.class);
/*     */   
/*     */   private static final int IMAGE_WIDTH = 80;
/*     */   
/*     */   private static final int IMAGE_HEIGHT = 80;
/*     */   
/*     */   private static final int IMAGE_HALF_WIDTH = 40;
/*     */   
/*     */   private static final int FRAME_WIDTH = 2;
/*  40 */   private static MultiFormatWriter mutiWriter = new MultiFormatWriter();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void encode(String content, int width, int height, String srcImagePath, String destImagePath) {
/*     */     try {
/*  55 */       ImageIO.write(genBarcode(content, width, height, srcImagePath), "jpg", new File(destImagePath));
/*  56 */     } catch (IOException e) {
/*  57 */       e.printStackTrace();
/*  58 */     } catch (WriterException e) {
/*  59 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void encode(String content, int width, int height, String srcImagePath, OutputStream outputStream) {
/*     */     try {
/*  75 */       ImageIO.write(genBarcode(content, width, height, srcImagePath), "jpg", outputStream);
/*  76 */     } catch (IOException e) {
/*  77 */       e.printStackTrace();
/*  78 */     } catch (WriterException e) {
/*  79 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void createSimpleQr(String content, int width, int height, String destImagePath) {
/*  91 */     FileOutputStream output = null;
/*     */     
/*     */     try {
/*  94 */       String format = "jpg";
/*  95 */       Map<EncodeHintType, Object> hints = new HashMap<>();
/*  96 */       hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
/*  97 */       BitMatrix bitMatrix = (new MultiFormatWriter()).encode(content, BarcodeFormat.QR_CODE, width, height, hints);
/*  98 */       File dest = new File(destImagePath);
/*  99 */       output = new FileOutputStream(dest);
/* 100 */       MatrixToImageWriter.writeToStream(bitMatrix, format, output);
/* 101 */     } catch (Exception e) {
/* 102 */       log.error("生成二维码出错！ImgQrTool：createSimpleQr()", e);
/*     */     } finally {
/*     */       try {
/* 105 */         output.close();
/* 106 */       } catch (IOException e) {
/* 107 */         log.error("生成二维码出错！ImgQrTool：createSimpleQr()", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BufferedImage genBarcode(String content, int width, int height, String srcImagePath) throws WriterException, IOException {
/* 115 */     BufferedImage scaleImage = scale(srcImagePath, 80, 80, true);
/* 116 */     int[][] srcPixels = new int[80][80];
/* 117 */     for (int i = 0; i < scaleImage.getWidth(); i++) {
/* 118 */       for (int j = 0; j < scaleImage.getHeight(); j++) {
/* 119 */         srcPixels[i][j] = scaleImage.getRGB(i, j);
/*     */       }
/*     */     } 
/*     */     
/* 123 */     Map<EncodeHintType, Object> hint = new HashMap<>();
/* 124 */     hint.put(EncodeHintType.CHARACTER_SET, "utf-8");
/* 125 */     hint.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
/* 126 */     hint.put(EncodeHintType.MARGIN, Integer.valueOf(1));
/*     */ 
/*     */     
/* 129 */     BitMatrix matrix = mutiWriter.encode(content, BarcodeFormat.QR_CODE, width, height, hint);
/*     */ 
/*     */     
/* 132 */     int halfW = matrix.getWidth() / 2;
/* 133 */     int halfH = matrix.getHeight() / 2;
/* 134 */     int[] pixels = new int[width * height];
/*     */     
/* 136 */     for (int y = 0; y < matrix.getHeight(); y++) {
/* 137 */       for (int x = 0; x < matrix.getWidth(); x++) {
/*     */         
/* 139 */         if (x > halfW - 40 && x < halfW + 40 && y > halfH - 40 && 
/* 140 */           y < halfH + 40) {
/* 141 */           pixels[y * width + x] = srcPixels[x - halfW + 40][y - halfH + 40];
/*     */         
/*     */         }
/* 144 */         else if ((x > halfW - 40 - 2 && x < halfW - 40 + 2 && 
/* 145 */           y > halfH - 40 - 2 && y < halfH + 40 + 2) || (
/* 146 */           x > halfW + 40 - 2 && x < halfW + 40 + 2 && 
/* 147 */           y > halfH - 40 - 2 && 
/* 148 */           y < halfH + 40 + 2) || (
/* 149 */           x > halfW - 40 - 2 && x < halfW + 40 + 2 && 
/* 150 */           y > halfH - 40 - 2 && 
/* 151 */           y < halfH - 40 + 2) || (
/* 152 */           x > halfW - 40 - 2 && x < halfW + 40 + 2 && 
/* 153 */           y > halfH + 40 - 2 && 
/* 154 */           y < halfH + 40 + 2)) {
/* 155 */           pixels[y * width + x] = 268435455;
/*     */         } else {
/*     */           
/* 158 */           pixels[y * width + x] = matrix.get(x, y) ? -16777216 : 268435455;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 163 */     BufferedImage image = new BufferedImage(width, height, 1);
/* 164 */     image.getRaster().setDataElements(0, 0, width, height, pixels);
/*     */     
/* 166 */     return image;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static BufferedImage scale(String srcImageFile, int height, int width, boolean hasFiller) throws IOException {
/* 180 */     double ratio = 0.0D;
/* 181 */     File file = new File(srcImageFile);
/* 182 */     BufferedImage srcImage = ImageIO.read(file);
/* 183 */     Image destImage = srcImage.getScaledInstance(width, height, 4);
/*     */     
/* 185 */     if (srcImage.getHeight() > height || srcImage.getWidth() > width) {
/* 186 */       if (srcImage.getHeight() > srcImage.getWidth()) {
/* 187 */         ratio = (new Integer(height)).doubleValue() / srcImage.getHeight();
/*     */       } else {
/* 189 */         ratio = (new Integer(width)).doubleValue() / srcImage.getWidth();
/*     */       } 
/* 191 */       AffineTransformOp op = new AffineTransformOp(AffineTransform.getScaleInstance(ratio, ratio), null);
/* 192 */       destImage = op.filter(srcImage, (BufferedImage)null);
/*     */     } 
/* 194 */     if (hasFiller) {
/* 195 */       BufferedImage image = new BufferedImage(width, height, 1);
/* 196 */       Graphics2D graphic = image.createGraphics();
/* 197 */       graphic.setColor(Color.white);
/* 198 */       graphic.fillRect(0, 0, width, height);
/* 199 */       if (width == destImage.getWidth(null)) {
/* 200 */         graphic.drawImage(destImage, 0, (height - destImage.getHeight(null)) / 2, destImage.getWidth(null), 
/* 201 */             destImage.getHeight(null), Color.white, null);
/*     */       } else {
/* 203 */         graphic.drawImage(destImage, (width - destImage.getWidth(null)) / 2, 0, destImage.getWidth(null), 
/* 204 */             destImage.getHeight(null), Color.white, null);
/* 205 */       }  graphic.dispose();
/* 206 */       destImage = image;
/*     */     } 
/* 208 */     return (BufferedImage)destImage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void createQrWithFontsAbove(QrImage para) {
/*     */     try {
/* 217 */       BufferedImage qrImage = genBarcode(para.getQrContent(), para.getQrWidth(), para.getQrHeight(), para.getQrIconFilePath());
/*     */       
/* 219 */       int qrImageWidth = qrImage.getWidth();
/* 220 */       int qrImageHeight = qrImage.getHeight();
/*     */       
/* 222 */       String[] splitStrLines = null;
/* 223 */       splitStrLines = splitStrLines(para.getWordContent(), qrImageWidth / para.getWordSize());
/* 224 */       int fontsImageHeight = splitStrLines.length * para.getWordSize() + 10;
/*     */ 
/*     */       
/* 227 */       BufferedImage imageWithFonts = new BufferedImage(qrImageWidth, fontsImageHeight, 6);
/* 228 */       Graphics fontsImageGraphics = imageWithFonts.getGraphics();
/* 229 */       fontsImageGraphics.fillRect(0, 0, qrImageWidth, fontsImageHeight);
/* 230 */       fontsImageGraphics.setColor(Color.black);
/* 231 */       fontsImageGraphics.setFont(new Font("宋体", 0, para.getWordSize()));
/*     */ 
/*     */       
/* 234 */       if (para.getWordContent().length() > qrImageWidth / para.getWordSize()) {
/* 235 */         for (int i = 0; i < splitStrLines.length; i++) {
/* 236 */           fontsImageGraphics.drawString(splitStrLines[i], 0, para.getWordSize() * (i + 1));
/*     */         }
/*     */       } else {
/* 239 */         fontsImageGraphics.drawString(
/* 240 */             para.getWordContent(), (
/* 241 */             qrImageWidth / para.getWordSize() - para.getWordContent().length()) / 2 * para.getWordSize() + 20, 
/* 242 */             para.getWordSize());
/*     */       } 
/*     */ 
/*     */       
/* 246 */       int[] ImageArrayFonts = new int[qrImageWidth * fontsImageHeight];
/* 247 */       ImageArrayFonts = imageWithFonts.getRGB(0, 0, qrImageWidth, fontsImageHeight, ImageArrayFonts, 0, qrImageWidth);
/*     */       
/* 249 */       int[] ImageArrayQr = new int[qrImageWidth * qrImageHeight];
/* 250 */       ImageArrayQr = qrImage.getRGB(0, 0, qrImageWidth, qrImageHeight, ImageArrayQr, 0, qrImageWidth);
/*     */ 
/*     */       
/* 253 */       BufferedImage ImageNew = new BufferedImage(qrImageWidth, qrImageHeight + fontsImageHeight, 1);
/* 254 */       ImageNew.setRGB(0, 0, qrImageWidth, fontsImageHeight, ImageArrayFonts, 0, qrImageWidth);
/* 255 */       ImageNew.setRGB(0, fontsImageHeight, qrImageWidth, qrImageHeight, ImageArrayQr, 0, qrImageWidth);
/*     */       
/* 257 */       File outFile = new File(para.getFileOutputPath());
/* 258 */       ImageIO.write(ImageNew, "jpg", outFile);
/* 259 */     } catch (Exception e) {
/* 260 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String[] splitStrLines(String str, int len) {
/* 268 */     int blocks = str.length() / len + 1;
/* 269 */     String[] strs = new String[blocks];
/* 270 */     for (int i = 0; i < blocks; i++) {
/* 271 */       if ((i + 1) * len > str.length()) {
/* 272 */         strs[i] = str.substring(i * len);
/*     */       } else {
/* 274 */         strs[i] = str.substring(i * len, (i + 1) * len);
/*     */       } 
/*     */     } 
/* 277 */     return strs;
/*     */   }
/*     */   
/*     */   public static void main(String[] args) throws IOException {
/* 281 */     for (int i = 1; i <= 1; i++) {
/* 282 */       QrImage para = (new QrImage.Builder())
/* 283 */         .setFileOutputPath("D:\\二维码\\test\\" + i + ".jpg")
/* 284 */         .setQrContent("http://www.baidu.com?a=123")
/* 285 */         .setQrHeight(300)
/* 286 */         .setQrWidth(300)
/* 287 */         .setQrIconFilePath("D:\\二维码\\中间图标\\1.png")
/* 288 */         .setTopWrodHeight(100)
/* 289 */         .setWordContent("test1")
/* 290 */         .setWordSize(18).build();
/* 291 */       createQrWithFontsAbove(para);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\qr\ImgQrTool.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */