/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import com.pgdp.core.support.exception.ToolBoxException;
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.Deque;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.Stack;
/*     */ import java.util.TreeSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CollectionKit
/*     */ {
/*     */   public static <T> String join(Iterable<T> collection, String conjunction) {
/*  31 */     StringBuilder sb = new StringBuilder();
/*  32 */     boolean isFirst = true;
/*  33 */     for (T item : collection) {
/*  34 */       if (isFirst) {
/*  35 */         isFirst = false;
/*     */       } else {
/*  37 */         sb.append(conjunction);
/*     */       } 
/*  39 */       sb.append(item);
/*     */     } 
/*  41 */     return sb.toString();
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
/*     */   public static <T> String join(Object[] array, String conjunction) {
/*  53 */     StringBuilder sb = new StringBuilder();
/*  54 */     boolean isFirst = true; byte b; int i; Object[] arrayOfObject;
/*  55 */     for (i = (arrayOfObject = array).length, b = 0; b < i; ) { T item = (T)arrayOfObject[b];
/*  56 */       if (isFirst) {
/*  57 */         isFirst = false;
/*     */       } else {
/*  59 */         sb.append(conjunction);
/*     */       } 
/*  61 */       sb.append(item); b++; }
/*     */     
/*  63 */     return sb.toString();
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
/*     */   @SafeVarargs
/*     */   public static <T> List<T> sortPageAll(int pageNo, int numPerPage, Comparator<T> comparator, Collection... colls) {
/*  76 */     List<T> result = new ArrayList<>(); byte b; int i; Collection[] arrayOfCollection;
/*  77 */     for (i = (arrayOfCollection = colls).length, b = 0; b < i; ) { Collection<T> coll = arrayOfCollection[b];
/*  78 */       result.addAll(coll);
/*     */       b++; }
/*     */     
/*  81 */     Collections.sort(result, comparator);
/*     */ 
/*     */     
/*  84 */     if (pageNo <= 1 && result.size() <= numPerPage) {
/*  85 */       return result;
/*     */     }
/*     */     
/*  88 */     int[] startEnd = PageKit.transToStartEnd(pageNo, numPerPage);
/*  89 */     return result.subList(startEnd[0], startEnd[1]);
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
/*     */   public static List<Map.Entry<Long, Long>> sortEntrySetToList(Set<Map.Entry<Long, Long>> set) {
/* 123 */     List<Map.Entry<Long, Long>> list = new LinkedList<>(set);
/* 124 */     Collections.sort(list, new Comparator<Map.Entry<Long, Long>>()
/*     */         {
/*     */           public int compare(Map.Entry<Long, Long> o1, Map.Entry<Long, Long> o2)
/*     */           {
/* 128 */             if (((Long)o1.getValue()).longValue() > ((Long)o2.getValue()).longValue()) {
/* 129 */               return 1;
/*     */             }
/* 131 */             if (((Long)o1.getValue()).longValue() < ((Long)o2.getValue()).longValue()) {
/* 132 */               return -1;
/*     */             }
/* 134 */             return 0;
/*     */           }
/*     */         });
/* 137 */     return list;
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
/*     */   public static <T> List<T> popPart(Stack<T> surplusAlaDatas, int partSize) {
/* 149 */     if (surplusAlaDatas == null || surplusAlaDatas.size() <= 0) {
/* 150 */       return null;
/*     */     }
/*     */     
/* 153 */     List<T> currentAlaDatas = new ArrayList<>();
/* 154 */     int size = surplusAlaDatas.size();
/*     */     
/* 156 */     if (size > partSize) {
/* 157 */       for (int i = 0; i < partSize; i++) {
/* 158 */         currentAlaDatas.add(surplusAlaDatas.pop());
/*     */       }
/*     */     } else {
/* 161 */       for (int i = 0; i < size; i++) {
/* 162 */         currentAlaDatas.add(surplusAlaDatas.pop());
/*     */       }
/*     */     } 
/* 165 */     return currentAlaDatas;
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
/*     */   public static <T> List<T> popPart(Deque<T> surplusAlaDatas, int partSize) {
/* 177 */     if (surplusAlaDatas == null || surplusAlaDatas.size() <= 0) {
/* 178 */       return null;
/*     */     }
/*     */     
/* 181 */     List<T> currentAlaDatas = new ArrayList<>();
/* 182 */     int size = surplusAlaDatas.size();
/*     */     
/* 184 */     if (size > partSize) {
/* 185 */       for (int i = 0; i < partSize; i++) {
/* 186 */         currentAlaDatas.add(surplusAlaDatas.pop());
/*     */       }
/*     */     } else {
/* 189 */       for (int i = 0; i < size; i++) {
/* 190 */         currentAlaDatas.add(surplusAlaDatas.pop());
/*     */       }
/*     */     } 
/* 193 */     return currentAlaDatas;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T, K> HashMap<T, K> newHashMap() {
/* 202 */     return new HashMap<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T, K> HashMap<T, K> newHashMap(int size) {
/* 211 */     return new HashMap<>((int)(size / 0.75D));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> HashSet<T> newHashSet() {
/* 220 */     return new HashSet<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <T> HashSet<T> newHashSet(Object... ts) {
/* 230 */     HashSet<T> set = new HashSet<>(); byte b; int i; Object[] arrayOfObject;
/* 231 */     for (i = (arrayOfObject = ts).length, b = 0; b < i; ) { T t = (T)arrayOfObject[b];
/* 232 */       set.add(t); b++; }
/*     */     
/* 234 */     return set;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> ArrayList<T> newArrayList() {
/* 243 */     return new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <T> ArrayList<T> newArrayList(Object... values) {
/* 253 */     return new ArrayList<>(Arrays.asList((T[])values));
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
/*     */   public static <T> T[] append(Object[] buffer, T newElement) {
/* 265 */     Object[] t = resize(buffer, buffer.length + 1, newElement.getClass());
/* 266 */     t[buffer.length] = newElement;
/* 267 */     return (T[])t;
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
/*     */   public static <T> T[] resize(Object[] buffer, int newSize, Class<?> componentType) {
/* 279 */     Object[] newArray = newArray(componentType, newSize);
/* 280 */     System.arraycopy(buffer, 0, newArray, 0, (buffer.length >= newSize) ? newSize : buffer.length);
/* 281 */     return (T[])newArray;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T[] newArray(Class<?> componentType, int newSize) {
/* 292 */     return (T[])Array.newInstance(componentType, newSize);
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
/*     */   public static <T> T[] resize(Object[] buffer, int newSize) {
/* 304 */     return resize((T[])buffer, newSize, buffer.getClass().getComponentType());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <T> T[] addAll(Object[]... arrays) {
/* 316 */     if (arrays.length == 1) {
/* 317 */       return (T[])arrays[0];
/*     */     }
/*     */     
/* 320 */     int length = 0; byte b; int i; Object[][] arrayOfObject1;
/* 321 */     for (i = (arrayOfObject1 = arrays).length, b = 0; b < i; ) { Object[] array = arrayOfObject1[b];
/* 322 */       if (array != null)
/*     */       {
/*     */         
/* 325 */         length += array.length; }  b++; }
/*     */     
/* 327 */     Object[] result = newArray(arrays.getClass().getComponentType().getComponentType(), length);
/*     */     
/* 329 */     length = 0; Object[][] arrayOfObject2;
/* 330 */     for (int j = (arrayOfObject2 = arrays).length; i < j; ) { Object[] array = arrayOfObject2[i];
/* 331 */       if (array != null) {
/*     */ 
/*     */         
/* 334 */         System.arraycopy(array, 0, result, length, array.length);
/* 335 */         length += array.length;
/*     */       }  i++; }
/* 337 */      return (T[])result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T[] clone(Object[] array) {
/* 346 */     if (array == null) {
/* 347 */       return null;
/*     */     }
/* 349 */     return (T[])array.clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int[] range(int excludedEnd) {
/* 359 */     return range(0, excludedEnd, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int[] range(int includedStart, int excludedEnd) {
/* 370 */     return range(includedStart, excludedEnd, 1);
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
/*     */   public static int[] range(int includedStart, int excludedEnd, int step) {
/* 382 */     if (includedStart > excludedEnd) {
/* 383 */       int tmp = includedStart;
/* 384 */       includedStart = excludedEnd;
/* 385 */       excludedEnd = tmp;
/*     */     } 
/*     */     
/* 388 */     if (step <= 0) {
/* 389 */       step = 1;
/*     */     }
/*     */     
/* 392 */     int deviation = excludedEnd - includedStart;
/* 393 */     int length = deviation / step;
/* 394 */     if (deviation % step != 0) {
/* 395 */       length++;
/*     */     }
/* 397 */     int[] range = new int[length];
/* 398 */     for (int i = 0; i < length; i++) {
/* 399 */       range[i] = includedStart;
/* 400 */       includedStart += step;
/*     */     } 
/* 402 */     return range;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> List<T> sub(List<T> list, int start, int end) {
/* 413 */     if (list == null || list.isEmpty()) {
/* 414 */       return null;
/*     */     }
/*     */     
/* 417 */     if (start < 0) {
/* 418 */       start = 0;
/*     */     }
/* 420 */     if (end < 0) {
/* 421 */       end = 0;
/*     */     }
/*     */     
/* 424 */     if (start > end) {
/* 425 */       int tmp = start;
/* 426 */       start = end;
/* 427 */       end = tmp;
/*     */     } 
/*     */     
/* 430 */     int size = list.size();
/* 431 */     if (end > size) {
/* 432 */       if (start >= size) {
/* 433 */         return null;
/*     */       }
/* 435 */       end = size;
/*     */     } 
/*     */     
/* 438 */     return list.subList(start, end);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> List<T> sub(Collection<T> list, int start, int end) {
/* 449 */     if (list == null || list.isEmpty()) {
/* 450 */       return null;
/*     */     }
/*     */     
/* 453 */     return sub(new ArrayList<>(list), start, end);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> boolean isEmpty(Object[] array) {
/* 462 */     return !(array != null && array.length != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> boolean isNotEmpty(Object[] array) {
/* 471 */     return !isEmpty(array);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(Collection<?> collection) {
/* 480 */     return !(collection != null && !collection.isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNotEmpty(Collection<?> collection) {
/* 489 */     return !isEmpty(collection);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(Map<?, ?> map) {
/* 498 */     return !(map != null && !map.isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> boolean isNotEmpty(Map<?, ?> map) {
/* 507 */     return !isEmpty(map);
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
/*     */   public static <T, K> Map<T, K> zip(Object[] keys, Object[] values) {
/* 522 */     if (isEmpty(keys) || isEmpty(values)) {
/* 523 */       return null;
/*     */     }
/*     */     
/* 526 */     int size = Math.min(keys.length, values.length);
/* 527 */     Map<T, K> map = new HashMap<>((int)(size / 0.75D));
/* 528 */     for (int i = 0; i < size; i++) {
/* 529 */       map.put((T)keys[i], (K)values[i]);
/*     */     }
/*     */     
/* 532 */     return map;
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
/*     */   public static Map<String, String> zip(String keys, String values, String delimiter) {
/* 548 */     return zip(StrKit.split(keys, delimiter), StrKit.split(values, delimiter));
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
/*     */   public static <T, K> Map<T, K> zip(Collection<T> keys, Collection<K> values) {
/* 563 */     if (isEmpty(keys) || isEmpty(values)) {
/* 564 */       return null;
/*     */     }
/*     */     
/* 567 */     List<T> keyList = new ArrayList<>(keys);
/* 568 */     List<K> valueList = new ArrayList<>(values);
/*     */     
/* 570 */     int size = Math.min(keys.size(), values.size());
/* 571 */     Map<T, K> map = new HashMap<>((int)(size / 0.75D));
/* 572 */     for (int i = 0; i < size; i++) {
/* 573 */       map.put(keyList.get(i), valueList.get(i));
/*     */     }
/*     */     
/* 576 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> boolean contains(Object[] array, T value) {
/* 586 */     Class<?> componetType = array.getClass().getComponentType();
/* 587 */     boolean isPrimitive = false;
/* 588 */     if (componetType != null)
/* 589 */       isPrimitive = componetType.isPrimitive();  byte b; int i;
/*     */     Object[] arrayOfObject;
/* 591 */     for (i = (arrayOfObject = array).length, b = 0; b < i; ) { T t = (T)arrayOfObject[b];
/* 592 */       if (t == value)
/* 593 */         return true; 
/* 594 */       if (!isPrimitive && value != null && value.equals(t))
/* 595 */         return true; 
/*     */       b++; }
/*     */     
/* 598 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T, K> HashMap<T, K> toMap(Collection<Map.Entry<T, K>> entryCollection) {
/* 607 */     HashMap<T, K> map = new HashMap<>();
/* 608 */     for (Map.Entry<T, K> entry : entryCollection) {
/* 609 */       map.put(entry.getKey(), entry.getValue());
/*     */     }
/* 611 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> TreeSet<T> toTreeSet(Collection<T> collection, Comparator<T> comparator) {
/* 621 */     TreeSet<T> treeSet = new TreeSet<>(comparator);
/* 622 */     for (T t : collection) {
/* 623 */       treeSet.add(t);
/*     */     }
/* 625 */     return treeSet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> List<T> sort(Collection<T> collection, Comparator<T> comparator) {
/* 635 */     List<T> list = new ArrayList<>(collection);
/* 636 */     Collections.sort(list, comparator);
/* 637 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Integer[] wrap(int... values) {
/* 647 */     int length = values.length;
/* 648 */     Integer[] array = new Integer[length];
/* 649 */     for (int i = 0; i < length; i++) {
/* 650 */       array[i] = Integer.valueOf(values[i]);
/*     */     }
/* 652 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long[] wrap(long... values) {
/* 661 */     int length = values.length;
/* 662 */     Long[] array = new Long[length];
/* 663 */     for (int i = 0; i < length; i++) {
/* 664 */       array[i] = Long.valueOf(values[i]);
/*     */     }
/* 666 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Character[] wrap(char... values) {
/* 675 */     int length = values.length;
/* 676 */     Character[] array = new Character[length];
/* 677 */     for (int i = 0; i < length; i++) {
/* 678 */       array[i] = Character.valueOf(values[i]);
/*     */     }
/* 680 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Byte[] wrap(byte... values) {
/* 689 */     int length = values.length;
/* 690 */     Byte[] array = new Byte[length];
/* 691 */     for (int i = 0; i < length; i++) {
/* 692 */       array[i] = Byte.valueOf(values[i]);
/*     */     }
/* 694 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Short[] wrap(short... values) {
/* 703 */     int length = values.length;
/* 704 */     Short[] array = new Short[length];
/* 705 */     for (int i = 0; i < length; i++) {
/* 706 */       array[i] = Short.valueOf(values[i]);
/*     */     }
/* 708 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Float[] wrap(float... values) {
/* 717 */     int length = values.length;
/* 718 */     Float[] array = new Float[length];
/* 719 */     for (int i = 0; i < length; i++) {
/* 720 */       array[i] = Float.valueOf(values[i]);
/*     */     }
/* 722 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Double[] wrap(double... values) {
/* 731 */     int length = values.length;
/* 732 */     Double[] array = new Double[length];
/* 733 */     for (int i = 0; i < length; i++) {
/* 734 */       array[i] = Double.valueOf(values[i]);
/*     */     }
/* 736 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean[] wrap(boolean... values) {
/* 745 */     int length = values.length;
/* 746 */     Boolean[] array = new Boolean[length];
/* 747 */     for (int i = 0; i < length; i++) {
/* 748 */       array[i] = Boolean.valueOf(values[i]);
/*     */     }
/* 750 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isArray(Object obj) {
/* 759 */     return obj.getClass().isArray();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String toString(Object obj) {
/* 769 */     if (obj == null) {
/* 770 */       return null;
/*     */     }
/* 772 */     if (isArray(obj)) {
/*     */       try {
/* 774 */         return Arrays.deepToString((Object[])obj);
/* 775 */       } catch (Exception e) {
/* 776 */         String className = obj.getClass().getComponentType().getName(); String str1;
/* 777 */         switch ((str1 = className).hashCode()) { case -1325958191: if (!str1.equals("double")) {
/*     */               break;
/*     */             }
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
/* 793 */             return Arrays.toString((double[])obj);case 104431: if (!str1.equals("int")) break;  return Arrays.toString((int[])obj);case 3039496: if (!str1.equals("byte")) break;  return Arrays.toString((byte[])obj);case 3052374: if (!str1.equals("char")) break;  return Arrays.toString((char[])obj);case 3327612: if (!str1.equals("long")) break;  return Arrays.toString((long[])obj);case 64711720: if (!str1.equals("boolean")) break;  return Arrays.toString((boolean[])obj);case 97526364: if (!str1.equals("float"))
/*     */               break;  return Arrays.toString((float[])obj);case 109413500: if (!str1.equals("short"))
/* 795 */               break;  return Arrays.toString((short[])obj); }  throw new ToolBoxException(e);
/*     */       } 
/*     */     }
/*     */     
/* 799 */     return obj.toString();
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\CollectionKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */