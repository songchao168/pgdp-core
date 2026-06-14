/*      */ package com.pgdp.core.support;
/*      */ 
/*      */ import java.io.StringReader;
/*      */ import java.io.StringWriter;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.charset.Charset;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import java.util.Map;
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
/*      */ public class StrKit
/*      */ {
/*      */   public static final String SPACE = " ";
/*      */   public static final String DOT = ".";
/*      */   public static final String SLASH = "/";
/*      */   public static final String BACKSLASH = "\\";
/*      */   public static final String EMPTY = "";
/*      */   public static final String CRLF = "\r\n";
/*      */   public static final String NEWLINE = "\n";
/*      */   public static final String UNDERLINE = "_";
/*      */   public static final String COMMA = ",";
/*      */   public static final String HTML_NBSP = "&nbsp;";
/*      */   public static final String HTML_AMP = "&amp";
/*      */   public static final String HTML_QUOTE = "&quot;";
/*      */   public static final String HTML_LT = "&lt;";
/*      */   public static final String HTML_GT = "&gt;";
/*      */   public static final String EMPTY_JSON = "{}";
/*      */   
/*      */   public static String firstCharToLowerCase(String str) {
/*   45 */     char firstChar = str.charAt(0);
/*   46 */     if (firstChar >= 'A' && firstChar <= 'Z') {
/*   47 */       char[] arr = str.toCharArray();
/*   48 */       arr[0] = (char)(arr[0] + 32);
/*   49 */       return new String(arr);
/*      */     } 
/*   51 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String firstCharToUpperCase(String str) {
/*   58 */     char firstChar = str.charAt(0);
/*   59 */     if (firstChar >= 'a' && firstChar <= 'z') {
/*   60 */       char[] arr = str.toCharArray();
/*   61 */       arr[0] = (char)(arr[0] - 32);
/*   62 */       return new String(arr);
/*      */     } 
/*   64 */     return str;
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
/*      */   public static boolean isBlank(String str) {
/*      */     int length;
/*   79 */     if (str == null || (length = str.length()) == 0) {
/*   80 */       return true;
/*      */     }
/*   82 */     for (int i = 0; i < length; i++) {
/*      */       
/*   84 */       if (!Character.isWhitespace(str.charAt(i))) {
/*   85 */         return false;
/*      */       }
/*      */     } 
/*   88 */     return true;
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
/*      */   public static boolean notBlank(String str) {
/*  101 */     return !isBlank(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean hasBlank(String... strs) {
/*  111 */     if (CollectionKit.isEmpty(strs))
/*  112 */       return true;  byte b; int i;
/*      */     String[] arrayOfString;
/*  114 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/*  115 */       if (isBlank(str))
/*  116 */         return true; 
/*      */       b++; }
/*      */     
/*  119 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAllBlank(String... strs) {
/*  129 */     if (CollectionKit.isEmpty(strs))
/*  130 */       return true;  byte b; int i;
/*      */     String[] arrayOfString;
/*  132 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/*  133 */       if (notBlank(str))
/*  134 */         return false; 
/*      */       b++; }
/*      */     
/*  137 */     return true;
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
/*      */   public static boolean isEmpty(String str) {
/*  149 */     return !(str != null && str.length() != 0);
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
/*      */   public static boolean isNotEmpty(String str) {
/*  161 */     return !isEmpty(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String nullToEmpty(String str) {
/*  171 */     return nullToDefault(str, "");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String nullToDefault(String str, String defaultStr) {
/*  190 */     return (str == null) ? defaultStr : str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String emptyToNull(String str) {
/*  200 */     return isEmpty(str) ? null : str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean hasEmpty(String... strs) {
/*  210 */     if (CollectionKit.isEmpty(strs))
/*  211 */       return true;  byte b;
/*      */     int i;
/*      */     String[] arrayOfString;
/*  214 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/*  215 */       if (isEmpty(str))
/*  216 */         return true; 
/*      */       b++; }
/*      */     
/*  219 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAllEmpty(String... strs) {
/*  229 */     if (CollectionKit.isEmpty(strs))
/*  230 */       return true;  byte b;
/*      */     int i;
/*      */     String[] arrayOfString;
/*  233 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/*  234 */       if (isNotEmpty(str))
/*  235 */         return false; 
/*      */       b++; }
/*      */     
/*  238 */     return true;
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
/*      */   public static String trim(String str) {
/*  263 */     return (str == null) ? null : trim(str, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void trim(String[] strs) {
/*  272 */     if (strs == null) {
/*      */       return;
/*      */     }
/*      */     
/*  276 */     for (int i = 0; i < strs.length; i++) {
/*  277 */       String str = strs[i];
/*  278 */       if (str != null) {
/*  279 */         strs[i] = str.trim();
/*      */       }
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
/*      */   public static String trimStart(String str) {
/*  306 */     return trim(str, -1);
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
/*      */   public static String trimEnd(String str) {
/*  331 */     return trim(str, 1);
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
/*      */   public static String trim(String str, int mode) {
/*  343 */     if (str == null) {
/*  344 */       return null;
/*      */     }
/*      */     
/*  347 */     int length = str.length();
/*  348 */     int start = 0;
/*  349 */     int end = length;
/*      */ 
/*      */     
/*  352 */     if (mode <= 0) {
/*  353 */       while (start < end && Character.isWhitespace(str.charAt(start))) {
/*  354 */         start++;
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*  359 */     if (mode >= 0) {
/*  360 */       while (start < end && Character.isWhitespace(str.charAt(end - 1))) {
/*  361 */         end--;
/*      */       }
/*      */     }
/*      */     
/*  365 */     if (start > 0 || end < length) {
/*  366 */       return str.substring(start, end);
/*      */     }
/*      */     
/*  369 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean startWith(String str, String prefix, boolean isIgnoreCase) {
/*  380 */     if (isIgnoreCase) {
/*  381 */       return str.toLowerCase().startsWith(prefix.toLowerCase());
/*      */     }
/*  383 */     return str.startsWith(prefix);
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
/*      */   public static boolean endWith(String str, String suffix, boolean isIgnoreCase) {
/*  395 */     if (isIgnoreCase) {
/*  396 */       return str.toLowerCase().endsWith(suffix.toLowerCase());
/*      */     }
/*  398 */     return str.endsWith(suffix);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean containsIgnoreCase(String str, String testStr) {
/*  409 */     if (str == null)
/*      */     {
/*  411 */       return (testStr == null);
/*      */     }
/*  413 */     return str.toLowerCase().contains(testStr.toLowerCase());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getGeneralField(String getOrSetMethodName) {
/*  424 */     if (getOrSetMethodName.startsWith("get") || getOrSetMethodName.startsWith("set")) {
/*  425 */       return cutPreAndLowerFirst(getOrSetMethodName, 3);
/*      */     }
/*  427 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String genSetter(String fieldName) {
/*  438 */     return upperFirstAndAddPre(fieldName, "set");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String genGetter(String fieldName) {
/*  448 */     return upperFirstAndAddPre(fieldName, "get");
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
/*      */   public static String cutPreAndLowerFirst(String str, int preLength) {
/*  460 */     if (str == null) {
/*  461 */       return null;
/*      */     }
/*  463 */     if (str.length() > preLength) {
/*  464 */       char first = Character.toLowerCase(str.charAt(preLength));
/*  465 */       if (str.length() > preLength + 1) {
/*  466 */         return String.valueOf(first) + str.substring(preLength + 1);
/*      */       }
/*  468 */       return String.valueOf(first);
/*      */     } 
/*  470 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String upperFirstAndAddPre(String str, String preString) {
/*  481 */     if (str == null || preString == null) {
/*  482 */       return null;
/*      */     }
/*  484 */     return String.valueOf(preString) + upperFirst(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String upperFirst(String str) {
/*  495 */     return String.valueOf(Character.toUpperCase(str.charAt(0))) + str.substring(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String lowerFirst(String str) {
/*  506 */     if (isBlank(str)) {
/*  507 */       return str;
/*      */     }
/*  509 */     return String.valueOf(Character.toLowerCase(str.charAt(0))) + str.substring(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String removePrefix(String str, String prefix) {
/*  520 */     if (isEmpty(str) || isEmpty(prefix)) {
/*  521 */       return str;
/*      */     }
/*      */     
/*  524 */     if (str.startsWith(prefix)) {
/*  525 */       return str.substring(prefix.length());
/*      */     }
/*  527 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String removePrefixIgnoreCase(String str, String prefix) {
/*  538 */     if (isEmpty(str) || isEmpty(prefix)) {
/*  539 */       return str;
/*      */     }
/*      */     
/*  542 */     if (str.toLowerCase().startsWith(prefix.toLowerCase())) {
/*  543 */       return str.substring(prefix.length());
/*      */     }
/*  545 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String removeSuffix(String str, String suffix) {
/*  556 */     if (isEmpty(str) || isEmpty(suffix)) {
/*  557 */       return str;
/*      */     }
/*      */     
/*  560 */     if (str.endsWith(suffix)) {
/*  561 */       return str.substring(0, str.length() - suffix.length());
/*      */     }
/*  563 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] getBytes(String str, Charset charset) {
/*  573 */     if (str == null) {
/*  574 */       return null;
/*      */     }
/*  576 */     return (charset == null) ? str.getBytes() : str.getBytes(charset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String removeSuffixIgnoreCase(String str, String suffix) {
/*  587 */     if (isEmpty(str) || isEmpty(suffix)) {
/*  588 */       return str;
/*      */     }
/*      */     
/*  591 */     if (str.toLowerCase().endsWith(suffix.toLowerCase())) {
/*  592 */       return str.substring(0, str.length() - suffix.length());
/*      */     }
/*  594 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String addPrefixIfNot(String str, String prefix) {
/*  604 */     if (isEmpty(str) || isEmpty(prefix)) {
/*  605 */       return str;
/*      */     }
/*  607 */     if (!str.startsWith(prefix)) {
/*  608 */       str = String.valueOf(prefix) + str;
/*      */     }
/*  610 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String addSuffixIfNot(String str, String suffix) {
/*  620 */     if (isEmpty(str) || isEmpty(suffix)) {
/*  621 */       return str;
/*      */     }
/*  623 */     if (!str.endsWith(suffix)) {
/*  624 */       str = String.valueOf(str) + suffix;
/*      */     }
/*  626 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String cleanBlank(String str) {
/*  636 */     if (str == null) {
/*  637 */       return null;
/*      */     }
/*      */     
/*  640 */     return str.replaceAll("\\s*", "");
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
/*      */   public static List<String> split(String str, char separator) {
/*  653 */     return split(str, separator, 0);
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
/*      */   public static List<String> split(String str, char separator, int limit) {
/*  665 */     if (str == null) {
/*  666 */       return null;
/*      */     }
/*  668 */     List<String> list = new ArrayList<>((limit == 0) ? 16 : limit);
/*  669 */     if (limit == 1) {
/*  670 */       list.add(str);
/*  671 */       return list;
/*      */     } 
/*      */     
/*  674 */     boolean isNotEnd = true;
/*  675 */     int strLen = str.length();
/*  676 */     StringBuilder sb = new StringBuilder(strLen);
/*  677 */     for (int i = 0; i < strLen; i++) {
/*  678 */       char c = str.charAt(i);
/*  679 */       if (isNotEnd && c == separator) {
/*  680 */         list.add(sb.toString());
/*      */         
/*  682 */         sb.delete(0, sb.length());
/*      */ 
/*      */         
/*  685 */         if (limit != 0 && list.size() == limit - 1) {
/*  686 */           isNotEnd = false;
/*      */         }
/*      */       } else {
/*  689 */         sb.append(c);
/*      */       } 
/*      */     } 
/*  692 */     list.add(sb.toString());
/*  693 */     return list;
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
/*      */   public static String[] split(String str, String delimiter) {
/*  705 */     if (str == null) {
/*  706 */       return null;
/*      */     }
/*  708 */     if (str.trim().length() == 0) {
/*  709 */       return new String[] { str };
/*      */     }
/*      */     
/*  712 */     int dellen = delimiter.length();
/*  713 */     int maxparts = str.length() / dellen + 2;
/*  714 */     int[] positions = new int[maxparts];
/*      */     
/*  716 */     int j = 0;
/*  717 */     int count = 0;
/*  718 */     positions[0] = -dellen; int i;
/*  719 */     while ((i = str.indexOf(delimiter, j)) != -1) {
/*  720 */       count++;
/*  721 */       positions[count] = i;
/*  722 */       j = i + dellen;
/*      */     } 
/*  724 */     count++;
/*  725 */     positions[count] = str.length();
/*      */     
/*  727 */     String[] result = new String[count];
/*      */     
/*  729 */     for (i = 0; i < count; i++) {
/*  730 */       result[i] = str.substring(positions[i] + dellen, positions[i + 1]);
/*      */     }
/*  732 */     return result;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String sub(String string, int fromIndex, int toIndex) {
/*  751 */     int len = string.length();
/*  752 */     if (fromIndex < 0) {
/*  753 */       fromIndex = len + fromIndex;
/*  754 */       if (fromIndex < 0) {
/*  755 */         fromIndex = 0;
/*      */       }
/*  757 */     } else if (fromIndex >= len) {
/*  758 */       fromIndex = len - 1;
/*      */     } 
/*  760 */     if (toIndex < 0) {
/*  761 */       toIndex = len + toIndex;
/*  762 */       if (toIndex < 0) {
/*  763 */         toIndex = len;
/*      */       }
/*  765 */     } else if (toIndex > len) {
/*  766 */       toIndex = len;
/*      */     } 
/*  768 */     if (toIndex < fromIndex) {
/*  769 */       int tmp = fromIndex;
/*  770 */       fromIndex = toIndex;
/*  771 */       toIndex = tmp;
/*      */     } 
/*  773 */     if (fromIndex == toIndex) {
/*  774 */       return "";
/*      */     }
/*  776 */     char[] strArray = string.toCharArray();
/*  777 */     char[] newStrArray = Arrays.copyOfRange(strArray, fromIndex, toIndex);
/*  778 */     return new String(newStrArray);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String subPre(String string, int toIndex) {
/*  789 */     return sub(string, 0, toIndex);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String subSuf(String string, int fromIndex) {
/*  800 */     if (isEmpty(string)) {
/*  801 */       return null;
/*      */     }
/*  803 */     return sub(string, fromIndex, string.length());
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
/*      */   public static boolean isSurround(String str, String prefix, String suffix) {
/*  815 */     if (isBlank(str)) {
/*  816 */       return false;
/*      */     }
/*  818 */     if (str.length() < prefix.length() + suffix.length()) {
/*  819 */       return false;
/*      */     }
/*      */     
/*  822 */     return (str.startsWith(prefix) && str.endsWith(suffix));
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
/*      */   public static boolean isSurround(String str, char prefix, char suffix) {
/*  834 */     if (isBlank(str)) {
/*  835 */       return false;
/*      */     }
/*  837 */     if (str.length() < 2) {
/*  838 */       return false;
/*      */     }
/*      */     
/*  841 */     return (str.charAt(0) == prefix && str.charAt(str.length() - 1) == suffix);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String repeat(char c, int count) {
/*  852 */     char[] result = new char[count];
/*  853 */     for (int i = 0; i < count; i++) {
/*  854 */       result[i] = c;
/*      */     }
/*  856 */     return new String(result);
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
/*      */   public static String repeat(String str, int count) {
/*  869 */     int len = str.length();
/*  870 */     long longSize = len * count;
/*  871 */     int size = (int)longSize;
/*  872 */     if (size != longSize) {
/*  873 */       throw new ArrayIndexOutOfBoundsException("Required String length is too large: " + longSize);
/*      */     }
/*      */     
/*  876 */     char[] array = new char[size];
/*  877 */     str.getChars(0, len, array, 0);
/*      */     int n;
/*  879 */     for (n = len; n < size - n; n <<= 1) {
/*  880 */       System.arraycopy(array, 0, array, n, n);
/*      */     }
/*  882 */     System.arraycopy(array, 0, array, n, size - n);
/*  883 */     return new String(array);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean equals(String str1, String str2) {
/*  903 */     if (str1 == null) {
/*  904 */       return (str2 == null);
/*      */     }
/*      */     
/*  907 */     return str1.equals(str2);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean equalsIgnoreCase(String str1, String str2) {
/*  927 */     if (str1 == null) {
/*  928 */       return (str2 == null);
/*      */     }
/*      */     
/*  931 */     return str1.equalsIgnoreCase(str2);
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
/*      */   public static String format(String template, Object... values) {
/*  943 */     if (CollectionKit.isEmpty(values) || isBlank(template)) {
/*  944 */       return template;
/*      */     }
/*      */     
/*  947 */     StringBuilder sb = new StringBuilder();
/*  948 */     int length = template.length();
/*      */     
/*  950 */     int valueIndex = 0;
/*      */     
/*  952 */     for (int i = 0; i < length; i++) {
/*  953 */       if (valueIndex >= values.length) {
/*  954 */         sb.append(sub(template, i, length));
/*      */         
/*      */         break;
/*      */       } 
/*  958 */       char currentChar = template.charAt(i);
/*  959 */       if (currentChar == '{') {
/*  960 */         char nextChar = template.charAt(++i);
/*  961 */         if (nextChar == '}') {
/*  962 */           sb.append(values[valueIndex++]);
/*      */         } else {
/*  964 */           sb.append('{').append(nextChar);
/*      */         } 
/*      */       } else {
/*  967 */         sb.append(currentChar);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  972 */     return sb.toString();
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
/*      */   public static String format(String template, Map<?, ?> map) {
/*  985 */     if (map == null || map.isEmpty()) {
/*  986 */       return template;
/*      */     }
/*      */     
/*  989 */     for (Map.Entry<?, ?> entry : map.entrySet()) {
/*  990 */       template = template.replace("{" + entry.getKey() + "}", entry.getValue().toString());
/*      */     }
/*  992 */     return template;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] bytes(String str, String charset) {
/* 1003 */     return bytes(str, isBlank(charset) ? Charset.defaultCharset() : Charset.forName(charset));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] bytes(String str, Charset charset) {
/* 1014 */     if (str == null) {
/* 1015 */       return null;
/*      */     }
/*      */     
/* 1018 */     if (charset == null) {
/* 1019 */       return str.getBytes();
/*      */     }
/* 1021 */     return str.getBytes(charset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String str(byte[] bytes, String charset) {
/* 1032 */     return str(bytes, isBlank(charset) ? Charset.defaultCharset() : Charset.forName(charset));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String str(byte[] data, Charset charset) {
/* 1043 */     if (data == null) {
/* 1044 */       return null;
/*      */     }
/*      */     
/* 1047 */     if (charset == null) {
/* 1048 */       return new String(data);
/*      */     }
/* 1050 */     return new String(data, charset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String str(ByteBuffer data, String charset) {
/* 1060 */     if (data == null) {
/* 1061 */       return null;
/*      */     }
/*      */     
/* 1064 */     return str(data, Charset.forName(charset));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String str(ByteBuffer data, Charset charset) {
/* 1074 */     if (charset == null) {
/* 1075 */       charset = Charset.defaultCharset();
/*      */     }
/* 1077 */     return charset.decode(data).toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer byteBuffer(String str, String charset) {
/* 1087 */     return ByteBuffer.wrap(bytes(str, charset));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String join(String conjunction, Object... objs) {
/* 1098 */     StringBuilder sb = new StringBuilder();
/* 1099 */     boolean isFirst = true; byte b; int i; Object[] arrayOfObject;
/* 1100 */     for (i = (arrayOfObject = objs).length, b = 0; b < i; ) { Object item = arrayOfObject[b];
/* 1101 */       if (isFirst) {
/* 1102 */         isFirst = false;
/*      */       } else {
/* 1104 */         sb.append(conjunction);
/*      */       } 
/* 1106 */       sb.append(item); b++; }
/*      */     
/* 1108 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toUnderlineCase(String camelCaseStr) {
/* 1119 */     if (camelCaseStr == null) {
/* 1120 */       return null;
/*      */     }
/*      */     
/* 1123 */     int length = camelCaseStr.length();
/* 1124 */     StringBuilder sb = new StringBuilder();
/*      */     
/* 1126 */     boolean isPreUpperCase = false;
/* 1127 */     for (int i = 0; i < length; i++) {
/* 1128 */       char c = camelCaseStr.charAt(i);
/* 1129 */       boolean isNextUpperCase = true;
/* 1130 */       if (i < length - 1) {
/* 1131 */         isNextUpperCase = Character.isUpperCase(camelCaseStr.charAt(i + 1));
/*      */       }
/* 1133 */       if (Character.isUpperCase(c)) {
/* 1134 */         if ((!isPreUpperCase || !isNextUpperCase) && 
/* 1135 */           i > 0) sb.append("_");
/*      */         
/* 1137 */         isPreUpperCase = true;
/*      */       } else {
/* 1139 */         isPreUpperCase = false;
/*      */       } 
/* 1141 */       sb.append(Character.toLowerCase(c));
/*      */     } 
/* 1143 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toCamelCase(String name) {
/* 1154 */     if (name == null) {
/* 1155 */       return null;
/*      */     }
/* 1157 */     if (name.contains("_")) {
/* 1158 */       name = name.toLowerCase();
/*      */       
/* 1160 */       StringBuilder sb = new StringBuilder(name.length());
/* 1161 */       boolean upperCase = false;
/* 1162 */       for (int i = 0; i < name.length(); i++) {
/* 1163 */         char c = name.charAt(i);
/*      */         
/* 1165 */         if (c == '_') {
/* 1166 */           upperCase = true;
/* 1167 */         } else if (upperCase) {
/* 1168 */           sb.append(Character.toUpperCase(c));
/* 1169 */           upperCase = false;
/*      */         } else {
/* 1171 */           sb.append(c);
/*      */         } 
/*      */       } 
/* 1174 */       return sb.toString();
/*      */     } 
/* 1176 */     return name;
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
/*      */   public static String wrap(String str, String prefix, String suffix) {
/* 1188 */     return format("{}{}{}", new Object[] { prefix, str, suffix });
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
/*      */   public static boolean isWrap(String str, String prefix, String suffix) {
/* 1200 */     return (str.startsWith(prefix) && str.endsWith(suffix));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isWrap(String str, String wrapper) {
/* 1211 */     return isWrap(str, wrapper, wrapper);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isWrap(String str, char wrapper) {
/* 1222 */     return isWrap(str, wrapper, wrapper);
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
/*      */   public static boolean isWrap(String str, char prefixChar, char suffixChar) {
/* 1234 */     return (str.charAt(0) == prefixChar && str.charAt(str.length() - 1) == suffixChar);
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
/*      */   public static String padPre(String str, int minLength, char padChar) {
/* 1246 */     if (str.length() >= minLength) {
/* 1247 */       return str;
/*      */     }
/* 1249 */     StringBuilder sb = new StringBuilder(minLength);
/* 1250 */     for (int i = str.length(); i < minLength; i++) {
/* 1251 */       sb.append(padChar);
/*      */     }
/* 1253 */     sb.append(str);
/* 1254 */     return sb.toString();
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
/*      */   public static String padEnd(String str, int minLength, char padChar) {
/* 1266 */     if (str.length() >= minLength) {
/* 1267 */       return str;
/*      */     }
/* 1269 */     StringBuilder sb = new StringBuilder(minLength);
/* 1270 */     sb.append(str);
/* 1271 */     for (int i = str.length(); i < minLength; i++) {
/* 1272 */       sb.append(padChar);
/*      */     }
/* 1274 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static StringBuilder builder() {
/* 1283 */     return new StringBuilder();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static StringBuilder builder(int capacity) {
/* 1292 */     return new StringBuilder(capacity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static StringBuilder builder(String... strs) {
/* 1301 */     StringBuilder sb = new StringBuilder(); byte b; int i; String[] arrayOfString;
/* 1302 */     for (i = (arrayOfString = strs).length, b = 0; b < i; ) { String str = arrayOfString[b];
/* 1303 */       sb.append(str); b++; }
/*      */     
/* 1305 */     return sb;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static StringReader getReader(String str) {
/* 1315 */     return new StringReader(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static StringWriter getWriter() {
/* 1324 */     return new StringWriter();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] encode(String str, String charset) {
/* 1335 */     if (str == null) {
/* 1336 */       return null;
/*      */     }
/*      */     
/* 1339 */     if (isBlank(charset)) {
/* 1340 */       return str.getBytes();
/*      */     }
/*      */     try {
/* 1343 */       return str.getBytes(charset);
/* 1344 */     } catch (UnsupportedEncodingException e) {
/* 1345 */       throw new RuntimeException(format("Charset [{}] unsupported!", new Object[] { charset }));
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
/*      */   public static String decode(byte[] data, String charset) {
/* 1357 */     if (data == null) {
/* 1358 */       return null;
/*      */     }
/*      */     
/* 1361 */     if (isBlank(charset)) {
/* 1362 */       return new String(data);
/*      */     }
/*      */     try {
/* 1365 */       return new String(data, charset);
/* 1366 */     } catch (UnsupportedEncodingException e) {
/* 1367 */       throw new RuntimeException(format("Charset [{}] unsupported!", new Object[] { charset }));
/*      */     } 
/*      */   }
/*      */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\StrKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */