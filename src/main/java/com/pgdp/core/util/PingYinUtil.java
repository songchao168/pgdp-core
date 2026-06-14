/*     */ package com.pgdp.core.util;
/*     */ 
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PingYinUtil
/*     */ {
/*     */   public static void main(String[] args) {
/*  16 */     String str = "这是一个测试";
/*  17 */     System.out.println("中文首字母：" + getPYIndexStr(str, true));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getPYIndexStr(String strChinese, boolean bUpCase) {
/*     */     try {
/*  25 */       StringBuffer buffer = new StringBuffer();
/*  26 */       byte[] b = strChinese.getBytes("GBK");
/*  27 */       for (int i = 0; i < b.length; i++) {
/*  28 */         if ((b[i] & 0xFF) > 128) {
/*  29 */           int char1 = b[i++] & 0xFF;
/*  30 */           char1 <<= 8;
/*  31 */           int chart = char1 + (b[i] & 0xFF);
/*  32 */           buffer.append(getPYIndexChar((char)chart, bUpCase));
/*     */         } else {
/*     */           
/*  35 */           char c = (char)b[i];
/*  36 */           if (!Character.isJavaIdentifierPart(c))
/*     */           {
/*  38 */             c = 'A'; } 
/*  39 */           buffer.append(c);
/*     */         } 
/*  41 */       }  return buffer.toString();
/*  42 */     } catch (Exception e) {
/*  43 */       System.out.println("取中文拼音有错" + 
/*  44 */           e.getMessage());
/*     */       
/*  46 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static char getPYIndexChar(char strChinese, boolean bUpCase) {
/*     */     char result;
/*  54 */     int charGBK = strChinese;
/*     */ 
/*     */ 
/*     */     
/*  58 */     if (charGBK >= 45217 && charGBK <= 45252) {
/*     */       
/*  60 */       result = 'A';
/*     */ 
/*     */     
/*     */     }
/*  64 */     else if (charGBK >= 45253 && charGBK <= 45760) {
/*     */       
/*  66 */       result = 'B';
/*     */ 
/*     */     
/*     */     }
/*  70 */     else if (charGBK >= 45761 && charGBK <= 46317) {
/*     */       
/*  72 */       result = 'C';
/*     */ 
/*     */     
/*     */     }
/*  76 */     else if (charGBK >= 46318 && charGBK <= 46825) {
/*     */       
/*  78 */       result = 'D';
/*     */ 
/*     */     
/*     */     }
/*  82 */     else if (charGBK >= 46826 && charGBK <= 47009) {
/*     */       
/*  84 */       result = 'E';
/*     */ 
/*     */     
/*     */     }
/*  88 */     else if (charGBK >= 47010 && charGBK <= 47296) {
/*     */       
/*  90 */       result = 'F';
/*     */ 
/*     */     
/*     */     }
/*  94 */     else if (charGBK >= 47297 && charGBK <= 47613) {
/*     */       
/*  96 */       result = 'G';
/*     */ 
/*     */     
/*     */     }
/* 100 */     else if (charGBK >= 47614 && charGBK <= 48118) {
/*     */       
/* 102 */       result = 'H';
/*     */ 
/*     */     
/*     */     }
/* 106 */     else if (charGBK >= 48119 && charGBK <= 49061) {
/*     */       
/* 108 */       result = 'J';
/*     */ 
/*     */     
/*     */     }
/* 112 */     else if (charGBK >= 49062 && charGBK <= 49323) {
/*     */       
/* 114 */       result = 'K';
/*     */ 
/*     */     
/*     */     }
/* 118 */     else if (charGBK >= 49324 && charGBK <= 49895) {
/*     */       
/* 120 */       result = 'L';
/*     */ 
/*     */     
/*     */     }
/* 124 */     else if (charGBK >= 49896 && charGBK <= 50370) {
/*     */       
/* 126 */       result = 'M';
/*     */ 
/*     */     
/*     */     }
/* 130 */     else if (charGBK >= 50371 && charGBK <= 50613) {
/*     */       
/* 132 */       result = 'N';
/*     */ 
/*     */     
/*     */     }
/* 136 */     else if (charGBK >= 50614 && charGBK <= 50621) {
/*     */       
/* 138 */       result = 'O';
/*     */ 
/*     */     
/*     */     }
/* 142 */     else if (charGBK >= 50622 && charGBK <= 50905) {
/*     */       
/* 144 */       result = 'P';
/*     */ 
/*     */     
/*     */     }
/* 148 */     else if (charGBK >= 50906 && charGBK <= 51386) {
/*     */       
/* 150 */       result = 'Q';
/*     */ 
/*     */     
/*     */     }
/* 154 */     else if (charGBK >= 51387 && charGBK <= 51445) {
/*     */       
/* 156 */       result = 'R';
/*     */ 
/*     */     
/*     */     }
/* 160 */     else if (charGBK >= 51446 && charGBK <= 52217) {
/*     */       
/* 162 */       result = 'S';
/*     */ 
/*     */     
/*     */     }
/* 166 */     else if (charGBK >= 52218 && charGBK <= 52697) {
/*     */       
/* 168 */       result = 'T';
/*     */ 
/*     */     
/*     */     }
/* 172 */     else if (charGBK >= 52698 && charGBK <= 52979) {
/*     */       
/* 174 */       result = 'W';
/*     */ 
/*     */     
/*     */     }
/* 178 */     else if (charGBK >= 52980 && charGBK <= 53688) {
/*     */       
/* 180 */       result = 'X';
/*     */ 
/*     */     
/*     */     }
/* 184 */     else if (charGBK >= 53689 && charGBK <= 54480) {
/*     */       
/* 186 */       result = 'Y';
/*     */ 
/*     */     
/*     */     }
/* 190 */     else if (charGBK >= 54481 && charGBK <= 55289) {
/*     */       
/* 192 */       result = 'Z';
/*     */     }
/*     */     else {
/*     */       
/* 196 */       result = (char)(65 + (new Random()).nextInt(25));
/*     */     } 
/* 198 */     if (!bUpCase)
/*     */     {
/* 200 */       result = Character.toLowerCase(result);
/*     */     }
/* 202 */     return result;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\PingYinUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */