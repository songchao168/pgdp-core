/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import java.security.MessageDigest;
/*    */ import java.security.NoSuchAlgorithmException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MD5Util
/*    */ {
/*    */   public static String encrypt(String source) {
/* 15 */     return encodeMd5(source.getBytes());
/*    */   }
/*    */   
/*    */   private static String encodeMd5(byte[] source) {
/*    */     try {
/* 20 */       return encodeHex(MessageDigest.getInstance("MD5").digest(source));
/* 21 */     } catch (NoSuchAlgorithmException e) {
/* 22 */       throw new IllegalStateException(e.getMessage(), e);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static String encodeHex(byte[] bytes) {
/* 27 */     StringBuffer buffer = new StringBuffer(bytes.length * 2);
/* 28 */     for (int i = 0; i < bytes.length; i++) {
/* 29 */       if ((bytes[i] & 0xFF) < 16)
/* 30 */         buffer.append("0"); 
/* 31 */       buffer.append(Long.toString((bytes[i] & 0xFF), 16));
/*    */     } 
/* 33 */     return buffer.toString();
/*    */   }
/*    */   
/*    */   public static void main(String[] args) {
/* 37 */     System.out.println(encrypt("123456"));
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\MD5Util.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */