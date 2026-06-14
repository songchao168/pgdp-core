/*      */ package com.pgdp.core.util;
/*      */ 
/*      */ import com.pgdp.core.support.BasicType;
/*      */ import com.pgdp.core.support.CollectionKit;
/*      */ import com.pgdp.core.support.DateTimeKit;
/*      */ import com.pgdp.core.support.HexKit;
/*      */ import com.pgdp.core.support.StrKit;
/*      */ import com.pgdp.core.support.exception.ToolBoxException;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.BigInteger;
/*      */ import java.nio.charset.Charset;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.Date;
/*      */ import java.util.Set;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Convert
/*      */ {
/*      */   public static Object parse(Class<?> clazz, Object value) {
/*      */     try {
/*   37 */       if (clazz.isAssignableFrom(String.class)) {
/*      */         
/*   39 */         if (StrKit.isBlank(String.valueOf(value))) {
/*   40 */           return " ";
/*      */         }
/*   42 */         return String.valueOf(value);
/*      */       } 
/*   44 */       return clazz.cast(value);
/*   45 */     } catch (ClassCastException e) {
/*   46 */       String valueStr = String.valueOf(value);
/*      */       
/*   48 */       Object result = parseBasic(clazz, valueStr);
/*   49 */       if (result != null) {
/*   50 */         return result;
/*      */       }
/*      */       
/*   53 */       if (Date.class.isAssignableFrom(clazz))
/*      */       {
/*      */         
/*   56 */         return DateTimeKit.parse(valueStr).toDate(); } 
/*   57 */       if (clazz == BigInteger.class)
/*      */       {
/*   59 */         return new BigInteger(valueStr); } 
/*   60 */       if (clazz == BigDecimal.class)
/*      */       {
/*   62 */         return new BigDecimal(valueStr); } 
/*   63 */       if (clazz == byte[].class)
/*      */       {
/*   65 */         return valueStr.getBytes();
/*      */       }
/*      */       
/*   68 */       return StrKit.isBlank(valueStr) ? null : value;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object parseBasic(Class<?> clazz, String valueStr) {
/*   81 */     if (clazz == null || valueStr == null) {
/*   82 */       return null;
/*      */     }
/*      */     
/*   85 */     if (StrKit.isBlank(valueStr)) return null;
/*      */     
/*   87 */     BasicType basicType = null;
/*      */     try {
/*   89 */       basicType = BasicType.valueOf(clazz.getSimpleName().toUpperCase());
/*   90 */     } catch (Exception e) {
/*      */       
/*   92 */       return null;
/*      */     } 
/*      */     
/*   95 */     switch (basicType) {
/*      */       case BYTE:
/*   97 */         if (clazz == byte.class) {
/*   98 */           return Byte.valueOf(Byte.parseByte(valueStr));
/*      */         }
/*  100 */         return Byte.valueOf(valueStr);
/*      */       case SHORT:
/*  102 */         if (clazz == short.class) {
/*  103 */           return Short.valueOf(Short.parseShort(valueStr));
/*      */         }
/*  105 */         return Short.valueOf(valueStr);
/*      */       case INT:
/*  107 */         return Integer.valueOf(Integer.parseInt(valueStr));
/*      */       case INTEGER:
/*  109 */         return Integer.valueOf(valueStr);
/*      */       case LONG:
/*  111 */         if (clazz == long.class) {
/*  112 */           return Long.valueOf((new BigDecimal(valueStr)).longValue());
/*      */         }
/*  114 */         return Long.valueOf(valueStr);
/*      */       case DOUBLE:
/*  116 */         if (clazz == double.class) {
/*  117 */           return Double.valueOf((new BigDecimal(valueStr)).doubleValue());
/*      */         }
/*      */       case FLOAT:
/*  120 */         if (clazz == float.class) {
/*  121 */           return Float.valueOf(Float.parseFloat(valueStr));
/*      */         }
/*  123 */         return Float.valueOf(valueStr);
/*      */       case BOOLEAN:
/*  125 */         if (clazz == boolean.class) {
/*  126 */           return Boolean.valueOf(Boolean.parseBoolean(valueStr));
/*      */         }
/*  128 */         return Boolean.valueOf(valueStr);
/*      */       case CHAR:
/*  130 */         return Character.valueOf(valueStr.charAt(0));
/*      */       case CHARACTER:
/*  132 */         return Character.valueOf(valueStr.charAt(0));
/*      */     } 
/*  134 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toStr(Object value, String defaultValue) {
/*  148 */     if (value == null) {
/*  149 */       return defaultValue;
/*      */     }
/*  151 */     if (value instanceof String)
/*  152 */       return (String)value; 
/*  153 */     if (CollectionKit.isArray(value)) {
/*  154 */       return CollectionKit.toString(value);
/*      */     }
/*  156 */     return value.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toStr(Object value) {
/*  168 */     return toStr(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Character toChar(Object value, Character defaultValue) {
/*  181 */     if (value == null) {
/*  182 */       return defaultValue;
/*      */     }
/*  184 */     if (value instanceof Character) {
/*  185 */       return (Character)value;
/*      */     }
/*      */     
/*  188 */     String valueStr = toStr(value, null);
/*  189 */     return Character.valueOf(StrKit.isEmpty(valueStr) ? defaultValue.charValue() : valueStr.charAt(0));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Character toChar(Object value) {
/*  201 */     return toChar(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Byte toByte(Object value, Byte defaultValue) {
/*  214 */     if (value == null) {
/*  215 */       return defaultValue;
/*      */     }
/*  217 */     if (value instanceof Byte) {
/*  218 */       return (Byte)value;
/*      */     }
/*  220 */     if (value instanceof Number) {
/*  221 */       return Byte.valueOf(((Number)value).byteValue());
/*      */     }
/*  223 */     String valueStr = toStr(value, null);
/*  224 */     if (StrKit.isBlank(valueStr)) {
/*  225 */       return defaultValue;
/*      */     }
/*      */     try {
/*  228 */       return Byte.valueOf(Byte.parseByte(valueStr));
/*  229 */     } catch (Exception e) {
/*  230 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Byte toByte(Object value) {
/*  243 */     return toByte(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Short toShort(Object value, Short defaultValue) {
/*  256 */     if (value == null) {
/*  257 */       return defaultValue;
/*      */     }
/*  259 */     if (value instanceof Short) {
/*  260 */       return (Short)value;
/*      */     }
/*  262 */     if (value instanceof Number) {
/*  263 */       return Short.valueOf(((Number)value).shortValue());
/*      */     }
/*  265 */     String valueStr = toStr(value, null);
/*  266 */     if (StrKit.isBlank(valueStr)) {
/*  267 */       return defaultValue;
/*      */     }
/*      */     try {
/*  270 */       return Short.valueOf(Short.parseShort(valueStr.trim()));
/*  271 */     } catch (Exception e) {
/*  272 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Short toShort(Object value) {
/*  285 */     return toShort(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Number toNumber(Object value, Number defaultValue) {
/*  298 */     if (value == null) {
/*  299 */       return defaultValue;
/*      */     }
/*  301 */     if (value instanceof Number) {
/*  302 */       return (Number)value;
/*      */     }
/*  304 */     String valueStr = toStr(value, null);
/*  305 */     if (StrKit.isBlank(valueStr)) {
/*  306 */       return defaultValue;
/*      */     }
/*      */     try {
/*  309 */       return NumberFormat.getInstance().parse(valueStr);
/*  310 */     } catch (Exception e) {
/*  311 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Number toNumber(Object value) {
/*  324 */     return toNumber(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Integer toInt(Object value, Integer defaultValue) {
/*  337 */     if (value == null) {
/*  338 */       return defaultValue;
/*      */     }
/*  340 */     if (value instanceof Integer) {
/*  341 */       return (Integer)value;
/*      */     }
/*  343 */     if (value instanceof Number) {
/*  344 */       return Integer.valueOf(((Number)value).intValue());
/*      */     }
/*  346 */     String valueStr = toStr(value, null);
/*  347 */     if (StrKit.isBlank(valueStr)) {
/*  348 */       return defaultValue;
/*      */     }
/*      */     try {
/*  351 */       return Integer.valueOf(Integer.parseInt(valueStr.trim()));
/*  352 */     } catch (Exception e) {
/*  353 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Integer toInt(Object value) {
/*  366 */     return toInt(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Integer[] toIntArray(boolean isIgnoreConvertError, Object... values) {
/*  377 */     if (CollectionKit.isEmpty(values)) {
/*  378 */       return new Integer[0];
/*      */     }
/*  380 */     Integer[] ints = new Integer[values.length];
/*  381 */     for (int i = 0; i < values.length; i++) {
/*  382 */       Integer v = toInt(values[i], null);
/*  383 */       if (v == null && !isIgnoreConvertError) {
/*  384 */         throw new ToolBoxException(StrKit.format("Convert [{}] to Integer error!", new Object[] { values[i] }));
/*      */       }
/*  386 */       ints[i] = v;
/*      */     } 
/*  388 */     return ints;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Integer[] toIntArray(String str) {
/*  399 */     return toIntArray(",", str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Integer[] toIntArray(String split, String str) {
/*  410 */     if (StrKit.isEmpty(str)) {
/*  411 */       return new Integer[0];
/*      */     }
/*  413 */     String[] arr = str.split(split);
/*  414 */     Integer[] ints = new Integer[arr.length];
/*  415 */     for (int i = 0; i < arr.length; i++) {
/*  416 */       Integer v = toInt(arr[i], Integer.valueOf(0));
/*  417 */       ints[i] = v;
/*      */     } 
/*  419 */     return ints;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] toStrArray(String str) {
/*  429 */     return toStrArray("", str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] toStrArray(String split, String str) {
/*  440 */     return str.split(split);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Long toLong(Object value, Long defaultValue) {
/*  453 */     if (value == null) {
/*  454 */       return defaultValue;
/*      */     }
/*  456 */     if (value instanceof Long) {
/*  457 */       return (Long)value;
/*      */     }
/*  459 */     if (value instanceof Number) {
/*  460 */       return Long.valueOf(((Number)value).longValue());
/*      */     }
/*  462 */     String valueStr = toStr(value, null);
/*  463 */     if (StrKit.isBlank(valueStr)) {
/*  464 */       return defaultValue;
/*      */     }
/*      */     
/*      */     try {
/*  468 */       return Long.valueOf((new BigDecimal(valueStr.trim())).longValue());
/*  469 */     } catch (Exception e) {
/*  470 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Long toLong(Object value) {
/*  483 */     return toLong(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Long[] toLongArray(boolean isIgnoreConvertError, Object... values) {
/*  494 */     if (CollectionKit.isEmpty(values)) {
/*  495 */       return new Long[0];
/*      */     }
/*  497 */     Long[] longs = new Long[values.length];
/*  498 */     for (int i = 0; i < values.length; i++) {
/*  499 */       Long v = toLong(values[i], null);
/*  500 */       if (v == null && !isIgnoreConvertError) {
/*  501 */         throw new ToolBoxException(StrKit.format("Convert [{}] to Long error!", new Object[] { values[i] }));
/*      */       }
/*  503 */       longs[i] = v;
/*      */     } 
/*  505 */     return longs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Double toDouble(Object value, Double defaultValue) {
/*  518 */     if (value == null) {
/*  519 */       return defaultValue;
/*      */     }
/*  521 */     if (value instanceof Double) {
/*  522 */       return (Double)value;
/*      */     }
/*  524 */     if (value instanceof Number) {
/*  525 */       return Double.valueOf(((Number)value).doubleValue());
/*      */     }
/*  527 */     String valueStr = toStr(value, null);
/*  528 */     if (StrKit.isBlank(valueStr)) {
/*  529 */       return defaultValue;
/*      */     }
/*      */     
/*      */     try {
/*  533 */       return Double.valueOf((new BigDecimal(valueStr.trim())).doubleValue());
/*  534 */     } catch (Exception e) {
/*  535 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Double toDouble(Object value) {
/*  548 */     return toDouble(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Double[] toDoubleArray(boolean isIgnoreConvertError, Object... values) {
/*  559 */     if (CollectionKit.isEmpty(values)) {
/*  560 */       return new Double[0];
/*      */     }
/*  562 */     Double[] doubles = new Double[values.length];
/*  563 */     for (int i = 0; i < values.length; i++) {
/*  564 */       Double v = toDouble(values[i], null);
/*  565 */       if (v == null && !isIgnoreConvertError) {
/*  566 */         throw new ToolBoxException(StrKit.format("Convert [{}] to Double error!", new Object[] { values[i] }));
/*      */       }
/*  568 */       doubles[i] = v;
/*      */     } 
/*  570 */     return doubles;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Float toFloat(Object value, Float defaultValue) {
/*  583 */     if (value == null) {
/*  584 */       return defaultValue;
/*      */     }
/*  586 */     if (value instanceof Float) {
/*  587 */       return (Float)value;
/*      */     }
/*  589 */     if (value instanceof Number) {
/*  590 */       return Float.valueOf(((Number)value).floatValue());
/*      */     }
/*  592 */     String valueStr = toStr(value, null);
/*  593 */     if (StrKit.isBlank(valueStr)) {
/*  594 */       return defaultValue;
/*      */     }
/*      */     try {
/*  597 */       return Float.valueOf(Float.parseFloat(valueStr.trim()));
/*  598 */     } catch (Exception e) {
/*  599 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Float toFloat(Object value) {
/*  612 */     return toFloat(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> Float[] toFloatArray(boolean isIgnoreConvertError, Object... values) {
/*  623 */     if (CollectionKit.isEmpty(values)) {
/*  624 */       return new Float[0];
/*      */     }
/*  626 */     Float[] floats = new Float[values.length];
/*  627 */     for (int i = 0; i < values.length; i++) {
/*  628 */       Float v = toFloat(values[i], null);
/*  629 */       if (v == null && !isIgnoreConvertError) {
/*  630 */         throw new ToolBoxException(StrKit.format("Convert [{}] to Float error!", new Object[] { values[i] }));
/*      */       }
/*  632 */       floats[i] = v;
/*      */     } 
/*  634 */     return floats;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean toBool(Object value, Boolean defaultValue) {
/*  647 */     if (value == null) {
/*  648 */       return defaultValue;
/*      */     }
/*  650 */     if (value instanceof Boolean) {
/*  651 */       return (Boolean)value;
/*      */     }
/*  653 */     String valueStr = toStr(value, null);
/*  654 */     if (StrKit.isBlank(valueStr)) {
/*  655 */       return defaultValue;
/*      */     }
/*  657 */     valueStr = valueStr.trim().toLowerCase(); String str1;
/*  658 */     switch ((str1 = valueStr).hashCode()) { case 48: if (!str1.equals("0")) {
/*      */           break;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  672 */         return Boolean.valueOf(false);case 49: if (!str1.equals("1")) break;  return Boolean.valueOf(true);case 3521: if (!str1.equals("no")) break;  return Boolean.valueOf(false);case 3548: if (!str1.equals("ok")) break;  return Boolean.valueOf(true);case 119527: if (!str1.equals("yes")) break;  return Boolean.valueOf(true);case 3569038: if (!str1.equals("true"))
/*      */           break;  return Boolean.valueOf(true);case 97196323: if (!str1.equals("false"))
/*  674 */           break;  return Boolean.valueOf(false); }  return defaultValue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean toBool(Object value) {
/*  687 */     return toBool(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean[] toBooleanArray(boolean isIgnoreConvertError, Object... values) {
/*  698 */     if (CollectionKit.isEmpty(values)) {
/*  699 */       return new Boolean[0];
/*      */     }
/*  701 */     Boolean[] bools = new Boolean[values.length];
/*  702 */     for (int i = 0; i < values.length; i++) {
/*  703 */       Boolean v = toBool(values[i], null);
/*  704 */       if (v == null && !isIgnoreConvertError) {
/*  705 */         throw new ToolBoxException(StrKit.format("Convert [{}] to Boolean error!", new Object[] { values[i] }));
/*      */       }
/*  707 */       bools[i] = v;
/*      */     } 
/*  709 */     return bools;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <E extends Enum<E>> E toEnum(Class<E> clazz, Object value, E defaultValue) {
/*  722 */     if (value == null) {
/*  723 */       return defaultValue;
/*      */     }
/*  725 */     if (clazz.isAssignableFrom(value.getClass()))
/*      */     {
/*  727 */       return (E)value;
/*      */     }
/*      */     
/*  730 */     String valueStr = toStr(value, null);
/*  731 */     if (StrKit.isBlank(valueStr)) {
/*  732 */       return defaultValue;
/*      */     }
/*      */     try {
/*  735 */       return Enum.valueOf(clazz, valueStr);
/*  736 */     } catch (Exception e) {
/*  737 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <E extends Enum<E>> E toEnum(Class<E> clazz, Object value) {
/*  750 */     return toEnum(clazz, value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static BigInteger toBigInteger(Object value, BigInteger defaultValue) {
/*  763 */     if (value == null) {
/*  764 */       return defaultValue;
/*      */     }
/*  766 */     if (value instanceof BigInteger) {
/*  767 */       return (BigInteger)value;
/*      */     }
/*  769 */     if (value instanceof Long) {
/*  770 */       return BigInteger.valueOf(((Long)value).longValue());
/*      */     }
/*  772 */     String valueStr = toStr(value, null);
/*  773 */     if (StrKit.isBlank(valueStr)) {
/*  774 */       return defaultValue;
/*      */     }
/*      */     try {
/*  777 */       return new BigInteger(valueStr);
/*  778 */     } catch (Exception e) {
/*  779 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static BigInteger toBigInteger(Object value) {
/*  792 */     return toBigInteger(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static BigDecimal toBigDecimal(Object value, BigDecimal defaultValue) {
/*  805 */     if (value == null) {
/*  806 */       return defaultValue;
/*      */     }
/*  808 */     if (value instanceof BigDecimal) {
/*  809 */       return (BigDecimal)value;
/*      */     }
/*  811 */     if (value instanceof Long) {
/*  812 */       return new BigDecimal(((Long)value).longValue());
/*      */     }
/*  814 */     if (value instanceof Double) {
/*  815 */       return new BigDecimal(((Double)value).doubleValue());
/*      */     }
/*  817 */     if (value instanceof Integer) {
/*  818 */       return new BigDecimal(((Integer)value).intValue());
/*      */     }
/*  820 */     String valueStr = toStr(value, null);
/*  821 */     if (StrKit.isBlank(valueStr)) {
/*  822 */       return defaultValue;
/*      */     }
/*      */     try {
/*  825 */       return new BigDecimal(valueStr);
/*  826 */     } catch (Exception e) {
/*  827 */       return defaultValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static BigDecimal toBigDecimal(Object value) {
/*  840 */     return toBigDecimal(value, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toSBC(String input) {
/*  851 */     return toSBC(input, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toSBC(String input, Set<Character> notConvertSet) {
/*  862 */     char[] c = input.toCharArray();
/*  863 */     for (int i = 0; i < c.length; i++) {
/*  864 */       if (notConvertSet == null || !notConvertSet.contains(Character.valueOf(c[i])))
/*      */       {
/*      */ 
/*      */ 
/*      */         
/*  869 */         if (c[i] == ' ') {
/*  870 */           c[i] = '　';
/*  871 */         } else if (c[i] < '') {
/*  872 */           c[i] = (char)(c[i] + 65248);
/*      */         } 
/*      */       }
/*      */     } 
/*  876 */     return new String(c);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toDBC(String input) {
/*  886 */     return toDBC(input, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toDBC(String text, Set<Character> notConvertSet) {
/*  897 */     char[] c = text.toCharArray();
/*  898 */     for (int i = 0; i < c.length; i++) {
/*  899 */       if (notConvertSet == null || !notConvertSet.contains(Character.valueOf(c[i])))
/*      */       {
/*      */ 
/*      */ 
/*      */         
/*  904 */         if (c[i] == '　') {
/*  905 */           c[i] = ' ';
/*  906 */         } else if (c[i] > '＀' && c[i] < '｟') {
/*  907 */           c[i] = (char)(c[i] - 65248);
/*      */         }  } 
/*      */     } 
/*  910 */     String returnString = new String(c);
/*      */     
/*  912 */     return returnString;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toHex(String str) {
/*  923 */     return HexKit.encodeHexStr(str.getBytes());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toHex(byte[] bytes) {
/*  933 */     return HexKit.encodeHexStr(bytes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] hexToBytes(String src) {
/*  943 */     return HexKit.decodeHex(src.toCharArray());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String hexStrToStr(String hexStr, Charset charset) {
/*  954 */     return HexKit.decodeHexStr(hexStr, charset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String strToUnicode(String strText) throws Exception {
/*  966 */     StringBuilder str = new StringBuilder();
/*      */ 
/*      */     
/*  969 */     for (int i = 0; i < strText.length(); i++) {
/*  970 */       char c = strText.charAt(i);
/*  971 */       int intAsc = c;
/*  972 */       String strHex = Integer.toHexString(intAsc);
/*  973 */       if (intAsc > 128) {
/*  974 */         str.append("\\u" + strHex);
/*      */       } else {
/*  976 */         str.append("\\u00" + strHex);
/*      */       } 
/*  978 */     }  return str.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String unicodeToStr(String hex) {
/*  988 */     int t = hex.length() / 6;
/*  989 */     StringBuilder str = new StringBuilder();
/*  990 */     for (int i = 0; i < t; i++) {
/*  991 */       String s = hex.substring(i * 6, (i + 1) * 6);
/*      */       
/*  993 */       String s1 = String.valueOf(s.substring(2, 4)) + "00";
/*      */       
/*  995 */       String s2 = s.substring(4);
/*      */       
/*  997 */       int n = Integer.valueOf(s1, 16).intValue() + Integer.valueOf(s2, 16).intValue();
/*      */       
/*  999 */       char[] chars = Character.toChars(n);
/* 1000 */       str.append(new String(chars));
/*      */     } 
/* 1002 */     return str.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String convertCharset(String str, String sourceCharset, String destCharset) {
/* 1015 */     if (StrKit.hasBlank(new String[] { str, sourceCharset, destCharset })) {
/* 1016 */       return str;
/*      */     }
/*      */     
/*      */     try {
/* 1020 */       return new String(str.getBytes(sourceCharset), destCharset);
/* 1021 */     } catch (UnsupportedEncodingException e) {
/* 1022 */       return str;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String digitUppercase(double n) {
/* 1033 */     String[] fraction = { "角", "分" };
/* 1034 */     String[] digit = { "零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖" };
/* 1035 */     String[][] unit = { { "元", "万", "亿" }, { "", "拾", "佰", "仟" } };
/*      */     
/* 1037 */     String head = (n < 0.0D) ? "负" : "";
/* 1038 */     n = Math.abs(n);
/*      */     
/* 1040 */     String s = "";
/* 1041 */     for (int i = 0; i < fraction.length; i++) {
/* 1042 */       s = String.valueOf(s) + (String.valueOf(digit[(int)(Math.floor(n * 10.0D * Math.pow(10.0D, i)) % 10.0D)]) + fraction[i]).replaceAll("(零.)+", "");
/*      */     }
/* 1044 */     if (s.length() < 1) {
/* 1045 */       s = "整";
/*      */     }
/* 1047 */     int integerPart = (int)Math.floor(n);
/*      */     
/* 1049 */     for (int j = 0; j < (unit[0]).length && integerPart > 0; j++) {
/* 1050 */       String p = "";
/* 1051 */       for (int k = 0; k < (unit[1]).length && n > 0.0D; k++) {
/* 1052 */         p = String.valueOf(digit[integerPart % 10]) + unit[1][k] + p;
/* 1053 */         integerPart /= 10;
/*      */       } 
/* 1055 */       s = String.valueOf(p.replaceAll("(零.)*零$", "").replaceAll("^$", "零")) + unit[0][j] + s;
/*      */     } 
/* 1057 */     return String.valueOf(head) + s.replaceAll("(零.)*零元", "元").replaceFirst("(零.)+", "").replaceAll("(零.)+", "零").replaceAll("^整$", "零元整");
/*      */   }
/*      */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\Convert.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */