/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import java.math.BigDecimal;
/*    */ import java.math.RoundingMode;
/*    */ import java.text.DecimalFormat;
/*    */ import java.text.NumberFormat;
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
/*    */ public class NumUtil
/*    */ {
/*    */   public static String keepRandomPoint(Double value, int n) {
/* 21 */     if (value == null) {
/* 22 */       value = Double.valueOf(0.0D);
/* 23 */       return (new BigDecimal(value.doubleValue())).setScale(n, RoundingMode.HALF_UP).toString();
/*    */     } 
/* 25 */     return (new BigDecimal(value.doubleValue())).setScale(n, RoundingMode.HALF_UP).toString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String keep2Point(double value) {
/* 34 */     return keepRandomPoint(Double.valueOf(value), 2);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String keep1Point(double value) {
/* 42 */     return keepRandomPoint(Double.valueOf(value), 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String keepRandomPointZero(double value, int n) {
/* 50 */     DecimalFormat df = new DecimalFormat("#0.00");
/* 51 */     return df.format(Double.valueOf(keepRandomPoint(Double.valueOf(value), n)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String keep2PointZero(double value) {
/* 59 */     return keepRandomPointZero(value, 2);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String percentRandomPoint(double value, int n) {
/* 67 */     NumberFormat percent = NumberFormat.getPercentInstance();
/* 68 */     percent.setGroupingUsed(false);
/* 69 */     percent.setMaximumFractionDigits(n);
/* 70 */     return percent.format(value);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String percent2Point(double value) {
/* 78 */     return percentRandomPoint(value, 2);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String latLngPoint(double value) {
/* 86 */     return keepRandomPoint(Double.valueOf(value), 3);
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\NumUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */