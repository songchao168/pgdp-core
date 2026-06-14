/*     */ package com.pgdp.core.util;
/*     */ 
/*     */ import com.pgdp.core.support.StrKit;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.lang.reflect.Array;
/*     */ import java.math.BigDecimal;
/*     */ import java.net.URISyntaxException;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Random;
/*     */ import java.util.Set;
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
/*     */ public class ToolUtil
/*     */ {
/*     */   public static String getRandomString(int length) {
/*  41 */     String base = "abcdefghijklmnopqrstuvwxyz0123456789";
/*  42 */     Random random = new Random();
/*  43 */     StringBuffer sb = new StringBuffer();
/*  44 */     for (int i = 0; i < length; i++) {
/*  45 */       int number = random.nextInt(base.length());
/*  46 */       sb.append(base.charAt(number));
/*     */     } 
/*  48 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String dateType(Object o) {
/*  58 */     if (o instanceof Date) {
/*  59 */       return DateUtil.getDay((Date)o);
/*     */     }
/*  61 */     return o.toString();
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
/*     */   public static String getExceptionMsg(Exception e) {
/*  73 */     StringWriter sw = new StringWriter();
/*     */     try {
/*  75 */       e.printStackTrace(new PrintWriter(sw));
/*     */     } finally {
/*     */       try {
/*  78 */         sw.close();
/*  79 */       } catch (IOException e1) {
/*  80 */         e1.printStackTrace();
/*     */       } 
/*     */     } 
/*  83 */     return sw.getBuffer().toString().replaceAll("\\$", "T");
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
/*     */   public static boolean equals(Object obj1, Object obj2) {
/*  96 */     return (obj1 != null) ? obj1.equals(obj2) : ((obj2 == null));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int length(Object obj) {
/* 106 */     if (obj == null) {
/* 107 */       return 0;
/*     */     }
/* 109 */     if (obj instanceof CharSequence) {
/* 110 */       return ((CharSequence)obj).length();
/*     */     }
/* 112 */     if (obj instanceof Collection) {
/* 113 */       return ((Collection)obj).size();
/*     */     }
/* 115 */     if (obj instanceof Map) {
/* 116 */       return ((Map)obj).size();
/*     */     }
/*     */ 
/*     */     
/* 120 */     if (obj instanceof Iterator) {
/* 121 */       Iterator<?> iter = (Iterator)obj;
/* 122 */       int count = 0;
/* 123 */       while (iter.hasNext()) {
/* 124 */         count++;
/* 125 */         iter.next();
/*     */       } 
/* 127 */       return count;
/*     */     } 
/* 129 */     if (obj instanceof Enumeration) {
/* 130 */       Enumeration<?> enumeration = (Enumeration)obj;
/* 131 */       int count = 0;
/* 132 */       while (enumeration.hasMoreElements()) {
/* 133 */         count++;
/* 134 */         enumeration.nextElement();
/*     */       } 
/* 136 */       return count;
/*     */     } 
/* 138 */     if (obj.getClass().isArray()) {
/* 139 */       return Array.getLength(obj);
/*     */     }
/* 141 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean contains(Object obj, Object element) {
/* 152 */     if (obj == null) {
/* 153 */       return false;
/*     */     }
/* 155 */     if (obj instanceof String) {
/* 156 */       if (element == null) {
/* 157 */         return false;
/*     */       }
/* 159 */       return ((String)obj).contains(element.toString());
/*     */     } 
/* 161 */     if (obj instanceof Collection) {
/* 162 */       return ((Collection)obj).contains(element);
/*     */     }
/* 164 */     if (obj instanceof Map) {
/* 165 */       return ((Map)obj).values().contains(element);
/*     */     }
/*     */     
/* 168 */     if (obj instanceof Iterator) {
/* 169 */       Iterator<?> iter = (Iterator)obj;
/* 170 */       while (iter.hasNext()) {
/* 171 */         Object o = iter.next();
/* 172 */         if (equals(o, element)) {
/* 173 */           return true;
/*     */         }
/*     */       } 
/* 176 */       return false;
/*     */     } 
/* 178 */     if (obj instanceof Enumeration) {
/* 179 */       Enumeration<?> enumeration = (Enumeration)obj;
/* 180 */       while (enumeration.hasMoreElements()) {
/* 181 */         Object o = enumeration.nextElement();
/* 182 */         if (equals(o, element)) {
/* 183 */           return true;
/*     */         }
/*     */       } 
/* 186 */       return false;
/*     */     } 
/* 188 */     if (obj.getClass().isArray()) {
/* 189 */       int len = Array.getLength(obj);
/* 190 */       for (int i = 0; i < len; i++) {
/* 191 */         Object o = Array.get(obj, i);
/* 192 */         if (equals(o, element)) {
/* 193 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/* 197 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNotEmpty(Object o) {
/* 207 */     return !isEmpty(o);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(Object o) {
/* 218 */     if (o == null) {
/* 219 */       return true;
/*     */     }
/* 221 */     if (o instanceof String) {
/* 222 */       if (o.toString().trim().equals("")) {
/* 223 */         return true;
/*     */       }
/* 225 */     } else if (o instanceof List) {
/* 226 */       if (((List)o).size() == 0) {
/* 227 */         return true;
/*     */       }
/* 229 */     } else if (o instanceof Map) {
/* 230 */       if (((Map)o).size() == 0) {
/* 231 */         return true;
/*     */       }
/* 233 */     } else if (o instanceof Set) {
/* 234 */       if (((Set)o).size() == 0) {
/* 235 */         return true;
/*     */       }
/* 237 */     } else if (o instanceof Object[]) {
/* 238 */       if (((Object[])o).length == 0) {
/* 239 */         return true;
/*     */       }
/* 241 */     } else if (o instanceof int[]) {
/* 242 */       if (((int[])o).length == 0) {
/* 243 */         return true;
/*     */       }
/* 245 */     } else if (o instanceof long[] && (
/* 246 */       (long[])o).length == 0) {
/* 247 */       return true;
/*     */     } 
/*     */     
/* 250 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isOneEmpty(Object... os) {
/*     */     byte b;
/*     */     int i;
/*     */     Object[] arrayOfObject;
/* 260 */     for (i = (arrayOfObject = os).length, b = 0; b < i; ) { Object o = arrayOfObject[b];
/* 261 */       if (isEmpty(o))
/* 262 */         return true; 
/*     */       b++; }
/*     */     
/* 265 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isAllEmpty(Object... os) {
/*     */     byte b;
/*     */     int i;
/*     */     Object[] arrayOfObject;
/* 275 */     for (i = (arrayOfObject = os).length, b = 0; b < i; ) { Object o = arrayOfObject[b];
/* 276 */       if (!isEmpty(o))
/* 277 */         return false; 
/*     */       b++; }
/*     */     
/* 280 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNum(Object obj) {
/*     */     try {
/* 291 */       Integer.parseInt(obj.toString());
/* 292 */     } catch (Exception e) {
/* 293 */       return false;
/*     */     } 
/* 295 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object getValue(Object str, Object defaultValue) {
/* 305 */     if (isEmpty(str)) {
/* 306 */       return defaultValue;
/*     */     }
/* 308 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String format(String template, Object... values) {
/* 319 */     return StrKit.format(template, values);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String format(String template, Map<?, ?> map) {
/* 330 */     return StrKit.format(template, map);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String toStr(Object str) {
/* 340 */     return toStr(str, "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String toStr(Object str, String defaultValue) {
/* 351 */     if (str == null) {
/* 352 */       return defaultValue;
/*     */     }
/* 354 */     return str.toString().trim();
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
/*     */   public static Map<String, Object> caseInsensitiveMap(Map<String, Object> map) {
/* 414 */     Map<String, Object> tempMap = new HashMap<>();
/* 415 */     for (String key : map.keySet()) {
/* 416 */       tempMap.put(key.toLowerCase(), map.get(key));
/*     */     }
/* 418 */     return tempMap;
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
/*     */   public static <K, V> V getFirstOrNull(Map<K, V> map) {
/* 430 */     V obj = null;
/* 431 */     for (Map.Entry<K, V> entry : map.entrySet()) {
/* 432 */       obj = entry.getValue();
/* 433 */       if (obj != null) {
/*     */         break;
/*     */       }
/*     */     } 
/* 437 */     return obj;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StringBuilder builder(String... strs) {
/* 446 */     StringBuilder sb = new StringBuilder(); byte b; int i; String[] arrayOfString;
/* 447 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/* 448 */       sb.append(str); b++; }
/*     */     
/* 450 */     return sb;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void builder(StringBuilder sb, String... strs) {
/*     */     byte b;
/*     */     int i;
/*     */     String[] arrayOfString;
/* 459 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/* 460 */       sb.append(str);
/*     */       b++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String removeSuffix(String str, String suffix) {
/* 472 */     if (isEmpty(str) || isEmpty(suffix)) {
/* 473 */       return str;
/*     */     }
/*     */     
/* 476 */     if (str.endsWith(suffix)) {
/* 477 */       return str.substring(0, str.length() - suffix.length());
/*     */     }
/* 479 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String currentTime() {
/* 489 */     return DateUtil.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String firstLetterToUpper(String val) {
/* 499 */     return StrKit.firstCharToUpperCase(val);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String firstLetterToLower(String val) {
/* 509 */     return StrKit.firstCharToLowerCase(val);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean isWinOs() {
/* 519 */     String os = System.getProperty("os.name");
/* 520 */     if (os.toLowerCase().startsWith("win")) {
/* 521 */       return Boolean.valueOf(true);
/*     */     }
/* 523 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getTempPath() {
/* 534 */     return System.getProperty("java.io.tmpdir");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Integer toInt(Object val) {
/* 544 */     if (val instanceof Double) {
/* 545 */       BigDecimal bigDecimal = new BigDecimal(((Double)val).doubleValue());
/* 546 */       return Integer.valueOf(bigDecimal.intValue());
/*     */     } 
/* 548 */     return Integer.valueOf(val.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getWebRootPath(String filePath) {
/*     */     try {
/* 558 */       String path = ToolUtil.class.getClassLoader().getResource("").toURI().getPath();
/* 559 */       path = path.replace("/WEB-INF/classes/", "");
/* 560 */       path = path.replace("/target/classes/", "");
/* 561 */       path = path.replace("file:/", "");
/* 562 */       if (isEmpty(filePath)) {
/* 563 */         return path;
/*     */       }
/* 565 */       return String.valueOf(path) + "/" + filePath;
/*     */     }
/* 567 */     catch (URISyntaxException e) {
/* 568 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getFileSuffix(String fileWholeName) {
/* 576 */     if (isEmpty(fileWholeName)) {
/* 577 */       return "none";
/*     */     }
/* 579 */     int lastIndexOf = fileWholeName.lastIndexOf(".");
/* 580 */     return fileWholeName.substring(lastIndexOf + 1);
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\ToolUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */