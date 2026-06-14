/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import com.pgdp.core.support.exception.ToolBoxException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Modifier;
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
/*     */ public class ClassKit
/*     */ {
/*     */   public static boolean isNormalClass(Class<?> clazz) {
/*  31 */     return (clazz != null && !clazz.isInterface() && !isAbstract(clazz) && !clazz.isEnum() && !clazz.isArray() && !clazz.isAnnotation() && 
/*  32 */       !clazz.isSynthetic() && !clazz.isPrimitive());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isAbstract(Class<?> clazz) {
/*  42 */     return Modifier.isAbstract(clazz.getModifiers());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T newInstance(String clazz) {
/*  53 */     if (clazz == null)
/*  54 */       return null; 
/*     */     try {
/*  56 */       return (T)Class.forName(clazz).newInstance();
/*  57 */     } catch (Exception e) {
/*  58 */       throw new ToolBoxException(StrKit.format("Instance class [{}] error!", new Object[] { clazz }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T newInstance(Class<T> clazz) {
/*  69 */     if (clazz == null)
/*  70 */       return null; 
/*     */     try {
/*  72 */       return clazz.newInstance();
/*  73 */     } catch (Exception e) {
/*  74 */       throw new ToolBoxException(StrKit.format("Instance class [{}] error!", new Object[] { clazz }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T newInstance(Class<T> clazz, Object... params) {
/*  85 */     if (clazz == null)
/*  86 */       return null; 
/*  87 */     if (CollectionKit.isEmpty(params)) {
/*  88 */       return newInstance(clazz);
/*     */     }
/*     */     try {
/*  91 */       return clazz.getDeclaredConstructor(getClasses(params)).newInstance(params);
/*  92 */     } catch (Exception e) {
/*  93 */       throw new ToolBoxException(StrKit.format("Instance class [{}] error!", new Object[] { clazz }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Class<?>[] getClasses(Object... objects) {
/* 103 */     Class[] classes = new Class[objects.length];
/* 104 */     for (int i = 0; i < objects.length; i++) {
/* 105 */       classes[i] = objects[i].getClass();
/*     */     }
/* 107 */     return classes;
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
/*     */   public static boolean isAssignable(Class<?> targetType, Class<?> sourceType) {
/* 122 */     if (targetType == null || sourceType == null) {
/* 123 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 127 */     if (targetType.isAssignableFrom(sourceType)) {
/* 128 */       return true;
/*     */     }
/*     */ 
/*     */     
/* 132 */     if (targetType.isPrimitive()) {
/*     */       
/* 134 */       Class<?> resolvedPrimitive = BasicType.wrapperPrimitiveMap.get(sourceType);
/* 135 */       if (resolvedPrimitive != null && targetType.equals(resolvedPrimitive)) {
/* 136 */         return true;
/*     */       }
/*     */     } else {
/*     */       
/* 140 */       Class<?> resolvedWrapper = BasicType.primitiveWrapperMap.get(sourceType);
/* 141 */       if (resolvedWrapper != null && targetType.isAssignableFrom(resolvedWrapper)) {
/* 142 */         return true;
/*     */       }
/*     */     } 
/* 145 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Method setAccessible(Method method) {
/* 155 */     if (method != null && isNotPublic(method)) {
/* 156 */       method.setAccessible(true);
/*     */     }
/* 158 */     return method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNotPublic(Class<?> clazz) {
/* 168 */     return !isPublic(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNotPublic(Method method) {
/* 178 */     return !isPublic(method);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPublic(Class<?> clazz) {
/* 188 */     if (clazz == null) {
/* 189 */       throw new NullPointerException("Class to provided is null.");
/*     */     }
/* 191 */     return Modifier.isPublic(clazz.getModifiers());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPublic(Method method) {
/* 201 */     if (method == null) {
/* 202 */       throw new NullPointerException("Method to provided is null.");
/*     */     }
/* 204 */     return isPublic(method.getDeclaringClass());
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\ClassKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */