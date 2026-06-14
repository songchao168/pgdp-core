/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import org.springframework.core.io.Resource;
/*    */ import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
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
/*    */ public class ResKit
/*    */ {
/*    */   public static Resource[] getClassPathResources(String pattern) {
/* 22 */     PathMatchingResourcePatternResolver pathMatchingResourcePatternResolver = new PathMatchingResourcePatternResolver();
/*    */     try {
/* 24 */       return pathMatchingResourcePatternResolver.getResources(pattern);
/* 25 */     } catch (IOException e) {
/* 26 */       throw new RuntimeException("加载resource文件时,找不到文件,所找文件为：" + pattern);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getClassPathFile(String file) {
/* 36 */     return Thread.currentThread().getContextClassLoader().getResource(file).getPath();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\ResKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */