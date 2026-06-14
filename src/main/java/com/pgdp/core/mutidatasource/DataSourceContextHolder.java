/*    */ package com.pgdp.core.mutidatasource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DataSourceContextHolder
/*    */ {
/* 11 */   private static final ThreadLocal<String> contextHolder = new ThreadLocal<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setDataSourceType(String dataSourceType) {
/* 19 */     contextHolder.set(dataSourceType);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getDataSourceType() {
/* 26 */     return contextHolder.get();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void clearDataSourceType() {
/* 33 */     contextHolder.remove();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\mutidatasource\DataSourceContextHolder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */