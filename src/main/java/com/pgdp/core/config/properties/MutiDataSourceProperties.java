/*    */ package com.pgdp.core.config.properties;
/*    */ 
/*    */ import com.alibaba.druid.pool.DruidDataSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MutiDataSourceProperties
/*    */ {
/* 13 */   private String url = "jdbc:mysql://127.0.0.1:3306/biz?autoReconnect=true&useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull";
/*    */   
/* 15 */   private String username = "";
/*    */   
/* 17 */   private String password = "";
/*    */   
/* 19 */   private String driverClassName = "com.mysql.cj.jdbc.Driver";
/*    */   
/* 21 */   private String validationQuery = "SELECT 'x'";
/*    */   
/* 23 */   private String[] dataSourceNames = new String[] { "dataSourceGuns", "dataSourceBiz" };
/*    */   
/*    */   public void config(DruidDataSource dataSource) {
/* 26 */     dataSource.setUrl(this.url);
/* 27 */     dataSource.setUsername(this.username);
/* 28 */     dataSource.setPassword(this.password);
/* 29 */     dataSource.setDriverClassName(this.driverClassName);
/* 30 */     dataSource.setValidationQuery(this.validationQuery);
/*    */   }
/*    */   
/*    */   public String getUrl() {
/* 34 */     return this.url;
/*    */   }
/*    */   
/*    */   public void setUrl(String url) {
/* 38 */     this.url = url;
/*    */   }
/*    */   
/*    */   public String getUsername() {
/* 42 */     return this.username;
/*    */   }
/*    */   
/*    */   public void setUsername(String username) {
/* 46 */     this.username = username;
/*    */   }
/*    */   
/*    */   public String getPassword() {
/* 50 */     return this.password;
/*    */   }
/*    */   
/*    */   public void setPassword(String password) {
/* 54 */     this.password = password;
/*    */   }
/*    */   
/*    */   public String getDriverClassName() {
/* 58 */     return this.driverClassName;
/*    */   }
/*    */   
/*    */   public void setDriverClassName(String driverClassName) {
/* 62 */     this.driverClassName = driverClassName;
/*    */   }
/*    */   
/*    */   public String getValidationQuery() {
/* 66 */     return this.validationQuery;
/*    */   }
/*    */   
/*    */   public void setValidationQuery(String validationQuery) {
/* 70 */     this.validationQuery = validationQuery;
/*    */   }
/*    */   
/*    */   public String[] getDataSourceNames() {
/* 74 */     return this.dataSourceNames;
/*    */   }
/*    */   
/*    */   public void setDataSourceNames(String[] dataSourceNames) {
/* 78 */     this.dataSourceNames = dataSourceNames;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\config\properties\MutiDataSourceProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */