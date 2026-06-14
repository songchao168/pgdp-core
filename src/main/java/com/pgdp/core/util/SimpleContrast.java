/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import java.beans.PropertyDescriptor;
/*    */ import java.lang.reflect.Field;
/*    */ import java.lang.reflect.Method;
/*    */ import java.util.Date;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SimpleContrast
/*    */ {
/*    */   public static final String separator = ";;;";
/*    */   
/*    */   public static String contrastObj(Object pojo1, Object pojo2) {
/* 26 */     String str = "";
/*    */     try {
/* 28 */       Class<?> clazz = pojo1.getClass();
/* 29 */       Field[] fields = pojo1.getClass().getDeclaredFields();
/* 30 */       int i = 1; byte b; int j; Field[] arrayOfField1;
/* 31 */       for (j = (arrayOfField1 = fields).length, b = 0; b < j; ) { Field field = arrayOfField1[b];
/* 32 */         if (!"serialVersionUID".equals(field.getName())) {
/*    */ 
/*    */           
/* 35 */           PropertyDescriptor pd = new PropertyDescriptor(field.getName(), clazz);
/* 36 */           Method getMethod = pd.getReadMethod();
/* 37 */           Object o1 = getMethod.invoke(pojo1, new Object[0]);
/* 38 */           Object o2 = getMethod.invoke(pojo2, new Object[0]);
/* 39 */           if (o1 != null && o2 != null)
/*    */           
/*    */           { 
/* 42 */             if (o1 instanceof Date) {
/* 43 */               o1 = DateUtil.getDay((Date)o1);
/*    */             }
/* 45 */             if (!o1.toString().equals(o2.toString()))
/* 46 */             { if (i != 1) {
/* 47 */                 str = String.valueOf(str) + ";;;";
/*    */               }
/* 49 */               str = String.valueOf(str) + "字段名称" + field.getName() + ",旧值:" + o1 + ",新值:" + o2;
/* 50 */               i++; }  } 
/*    */         }  b++; }
/*    */     
/* 53 */     } catch (Exception e) {
/* 54 */       e.printStackTrace();
/*    */     } 
/* 56 */     return str;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\SimpleContrast.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */