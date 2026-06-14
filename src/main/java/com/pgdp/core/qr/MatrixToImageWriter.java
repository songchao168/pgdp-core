/*     */ package com.pgdp.core.qr;
/*     */ 
/*     */ import com.google.zxing.common.BitMatrix;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Path;
/*     */ import javax.imageio.ImageIO;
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
/*     */ public final class MatrixToImageWriter
/*     */ {
/*  36 */   private static final MatrixToImageConfig DEFAULT_CONFIG = new MatrixToImageConfig();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BufferedImage toBufferedImage(BitMatrix matrix) {
/*  45 */     return toBufferedImage(matrix, DEFAULT_CONFIG);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BufferedImage toBufferedImage(BitMatrix matrix, MatrixToImageConfig config) {
/*  52 */     int width = matrix.getWidth();
/*  53 */     int height = matrix.getHeight();
/*  54 */     BufferedImage image = new BufferedImage(width, height, config.getBufferedImageColorModel());
/*  55 */     int onColor = config.getPixelOnColor();
/*  56 */     int offColor = config.getPixelOffColor();
/*  57 */     for (int x = 0; x < width; x++) {
/*  58 */       for (int y = 0; y < height; y++) {
/*  59 */         image.setRGB(x, y, matrix.get(x, y) ? onColor : offColor);
/*     */       }
/*     */     } 
/*  62 */     return image;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void writeToFile(BitMatrix matrix, String format, File file) throws IOException {
/*  70 */     writeToPath(matrix, format, file.toPath());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeToPath(BitMatrix matrix, String format, Path file) throws IOException {
/*  79 */     writeToPath(matrix, format, file, DEFAULT_CONFIG);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void writeToFile(BitMatrix matrix, String format, File file, MatrixToImageConfig config) throws IOException {
/*  88 */     writeToPath(matrix, format, file.toPath(), config);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeToPath(BitMatrix matrix, String format, Path file, MatrixToImageConfig config) throws IOException {
/*  96 */     BufferedImage image = toBufferedImage(matrix, config);
/*  97 */     if (!ImageIO.write(image, format, file.toFile())) {
/*  98 */       throw new IOException("Could not write an image of format " + format + " to " + file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeToStream(BitMatrix matrix, String format, OutputStream stream) throws IOException {
/* 108 */     writeToStream(matrix, format, stream, DEFAULT_CONFIG);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeToStream(BitMatrix matrix, String format, OutputStream stream, MatrixToImageConfig config) throws IOException {
/* 116 */     BufferedImage image = toBufferedImage(matrix, config);
/* 117 */     if (!ImageIO.write(image, format, stream))
/* 118 */       throw new IOException("Could not write an image of format " + format); 
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\qr\MatrixToImageWriter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */