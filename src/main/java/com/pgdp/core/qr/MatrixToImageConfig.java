/*    */ package com.pgdp.core.qr;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MatrixToImageConfig
/*    */ {
/*    */   public static final int BLACK = -16777216;
/*    */   public static final int WHITE = -1;
/*    */   private final int onColor;
/*    */   private final int offColor;
/*    */   
/*    */   public MatrixToImageConfig() {
/* 37 */     this(-16777216, -1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MatrixToImageConfig(int onColor, int offColor) {
/* 45 */     this.onColor = onColor;
/* 46 */     this.offColor = offColor;
/*    */   }
/*    */   
/*    */   public int getPixelOnColor() {
/* 50 */     return this.onColor;
/*    */   }
/*    */   
/*    */   public int getPixelOffColor() {
/* 54 */     return this.offColor;
/*    */   }
/*    */ 
/*    */   
/*    */   int getBufferedImageColorModel() {
/* 59 */     return (this.onColor == -16777216 && this.offColor == -1) ? 12 : 1;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\qr\MatrixToImageConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */