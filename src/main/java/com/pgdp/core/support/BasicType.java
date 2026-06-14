/*    */ package com.pgdp.core.support;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum BasicType
/*    */ {
/* 12 */   BYTE, SHORT, INT, INTEGER, LONG, DOUBLE, FLOAT, BOOLEAN, CHAR, CHARACTER, STRING;
/*    */   public static final Map<Class<?>, Class<?>> wrapperPrimitiveMap;
/*    */   public static final Map<Class<?>, Class<?>> primitiveWrapperMap;
/*    */   
/*    */   static {
/* 17 */     wrapperPrimitiveMap = new HashMap<>(8);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 22 */     primitiveWrapperMap = new HashMap<>(8);
/*    */ 
/*    */     
/* 25 */     wrapperPrimitiveMap.put(Boolean.class, boolean.class);
/* 26 */     wrapperPrimitiveMap.put(Byte.class, byte.class);
/* 27 */     wrapperPrimitiveMap.put(Character.class, char.class);
/* 28 */     wrapperPrimitiveMap.put(Double.class, double.class);
/* 29 */     wrapperPrimitiveMap.put(Float.class, float.class);
/* 30 */     wrapperPrimitiveMap.put(Integer.class, int.class);
/* 31 */     wrapperPrimitiveMap.put(Long.class, long.class);
/* 32 */     wrapperPrimitiveMap.put(Short.class, short.class);
/*    */     
/* 34 */     for (Map.Entry<Class<?>, Class<?>> entry : wrapperPrimitiveMap.entrySet())
/* 35 */       primitiveWrapperMap.put(entry.getValue(), entry.getKey()); 
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\BasicType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */