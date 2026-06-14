/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import java.nio.charset.Charset;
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
/*     */ public class HexKit
/*     */ {
/*  20 */   private static final char[] DIGITS_LOWER = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
/*     */ 
/*     */ 
/*     */   
/*  24 */   private static final char[] DIGITS_UPPER = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encodeHex(byte[] data) {
/*  34 */     return encodeHex(data, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encodeHex(String str, Charset charset) {
/*  45 */     return encodeHex(StrKit.getBytes(str, charset), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encodeHex(byte[] data, boolean toLowerCase) {
/*  56 */     return encodeHex(data, toLowerCase ? DIGITS_LOWER : DIGITS_UPPER);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String encodeHexStr(byte[] data) {
/*  66 */     return encodeHexStr(data, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String encodeHexStr(byte[] data, boolean toLowerCase) {
/*  77 */     return encodeHexStr(data, toLowerCase ? DIGITS_LOWER : DIGITS_UPPER);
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
/*     */   public static String decodeHexStr(String hexStr, Charset charset) {
/*  89 */     if (StrKit.isEmpty(hexStr)) {
/*  90 */       return hexStr;
/*     */     }
/*  92 */     return decodeHexStr(hexStr.toCharArray(), charset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String decodeHexStr(char[] hexData, Charset charset) {
/* 103 */     return StrKit.str(decodeHex(hexData), charset);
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
/*     */   public static byte[] decodeHex(char[] hexData) {
/* 115 */     int len = hexData.length;
/*     */     
/* 117 */     if ((len & 0x1) != 0) {
/* 118 */       throw new RuntimeException("Odd number of characters.");
/*     */     }
/*     */     
/* 121 */     byte[] out = new byte[len >> 1];
/*     */ 
/*     */     
/* 124 */     for (int i = 0, j = 0; j < len; i++) {
/* 125 */       int f = toDigit(hexData[j], j) << 4;
/* 126 */       j++;
/* 127 */       f |= toDigit(hexData[j], j);
/* 128 */       j++;
/* 129 */       out[i] = (byte)(f & 0xFF);
/*     */     } 
/*     */     
/* 132 */     return out;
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
/*     */   private static String encodeHexStr(byte[] data, char[] toDigits) {
/* 144 */     return new String(encodeHex(data, toDigits));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static char[] encodeHex(byte[] data, char[] toDigits) {
/* 155 */     int l = data.length;
/* 156 */     char[] out = new char[l << 1];
/*     */     
/* 158 */     for (int i = 0, j = 0; i < l; i++) {
/* 159 */       out[j++] = toDigits[(0xF0 & data[i]) >>> 4];
/* 160 */       out[j++] = toDigits[0xF & data[i]];
/*     */     } 
/* 162 */     return out;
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
/*     */   private static int toDigit(char ch, int index) {
/* 174 */     int digit = Character.digit(ch, 16);
/* 175 */     if (digit == -1) {
/* 176 */       throw new RuntimeException("Illegal hexadecimal character " + ch + " at index " + index);
/*     */     }
/* 178 */     return digit;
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
/*     */   public static String binary2Hex(String bString) {
/* 190 */     if (bString == null || bString.equals("") || bString.length() % 8 != 0)
/* 191 */       return null; 
/* 192 */     StringBuffer tmp = new StringBuffer();
/* 193 */     int iTmp = 0;
/* 194 */     for (int i = 0; i < bString.length(); i += 4) {
/* 195 */       iTmp = 0;
/* 196 */       for (int j = 0; j < 4; j++) {
/* 197 */         iTmp += Integer.parseInt(bString.substring(i + j, i + j + 1)) << 4 - j - 1;
/*     */       }
/* 199 */       tmp.append(Integer.toHexString(iTmp));
/*     */     } 
/* 201 */     return tmp.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String hex2Binary(String hexString) {
/* 210 */     if (hexString == null || hexString.length() % 2 != 0)
/* 211 */       return null; 
/* 212 */     String bString = "";
/* 213 */     for (int i = 0; i < hexString.length(); i++) {
/* 214 */       String tmp = "0000" + Integer.toBinaryString(Integer.parseInt(hexString.substring(i, i + 1), 16));
/* 215 */       bString = String.valueOf(bString) + tmp.substring(tmp.length() - 4);
/*     */     } 
/* 217 */     return bString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String binary2Hex(byte[] buf) {
/* 226 */     StringBuffer sb = new StringBuffer();
/* 227 */     for (int i = 0; i < buf.length; i++) {
/* 228 */       String hex = Integer.toHexString(buf[i] & 0xFF);
/* 229 */       if (hex.length() == 1) {
/* 230 */         hex = String.valueOf('0') + hex;
/*     */       }
/* 232 */       sb.append(hex.toUpperCase());
/*     */     } 
/* 234 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] hex2Byte(String hexStr) {
/* 243 */     if (hexStr.length() < 1)
/* 244 */       return null; 
/* 245 */     byte[] result = new byte[hexStr.length() / 2];
/* 246 */     for (int i = 0; i < hexStr.length() / 2; i++) {
/* 247 */       int high = Integer.parseInt(hexStr.substring(i * 2, i * 2 + 1), 16);
/* 248 */       int low = Integer.parseInt(hexStr.substring(i * 2 + 1, i * 2 + 2), 16);
/* 249 */       result[i] = (byte)(high * 16 + low);
/*     */     } 
/* 251 */     return result;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\HexKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */