/*     */ package com.pgdp.core.config.properties;
/*     */ 
/*     */ import com.alibaba.druid.pool.DruidDataSource;
/*     */ import java.sql.SQLException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DruidProperties
/*     */ {
/*  15 */   private String url = "jdbc:mysql://127.0.0.1:3306/pgdp?autoReconnect=true&useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=CONVERT_TO_NULL";
/*     */
/*  17 */   private String username = "";
/*     */
/*  19 */   private String password = "";
/*     */   
/*  21 */   private String driverClassName = "com.mysql.cj.jdbc.Driver";
/*     */   
/*  23 */   private Integer initialSize = Integer.valueOf(2);
/*     */   
/*  25 */   private Integer minIdle = Integer.valueOf(1);
/*     */   
/*  27 */   private Integer maxActive = Integer.valueOf(20);
/*     */   
/*  29 */   private Integer maxWait = Integer.valueOf(60000);
/*     */   
/*  31 */   private Integer timeBetweenEvictionRunsMillis = Integer.valueOf(60000);
/*     */   
/*  33 */   private Integer minEvictableIdleTimeMillis = Integer.valueOf(300000);
/*     */   
/*  35 */   private String validationQuery = "SELECT 'x'";
/*     */   
/*  37 */   private Boolean testWhileIdle = Boolean.valueOf(true);
/*     */   
/*  39 */   private Boolean testOnBorrow = Boolean.valueOf(false);
/*     */   
/*  41 */   private Boolean testOnReturn = Boolean.valueOf(false);
/*     */   
/*  43 */   private Boolean poolPreparedStatements = Boolean.valueOf(true);
/*     */   
/*  45 */   private Integer maxPoolPreparedStatementPerConnectionSize = Integer.valueOf(20);
/*     */   
/*  47 */   private String filters = "stat";
/*     */ 
/*     */   
/*     */   public void config(DruidDataSource dataSource) {
/*  51 */     dataSource.setUrl(this.url);
/*  52 */     dataSource.setUsername(this.username);
/*  53 */     dataSource.setPassword(this.password);
/*     */     
/*  55 */     dataSource.setDriverClassName(this.driverClassName);
/*  56 */     dataSource.setInitialSize(this.initialSize.intValue());
/*  57 */     dataSource.setMinIdle(this.minIdle.intValue());
/*  58 */     dataSource.setMaxActive(this.maxActive.intValue());
/*  59 */     dataSource.setMaxWait(this.maxWait.intValue());
/*     */ 
/*     */     
/*  62 */     dataSource.setTimeBetweenEvictionRunsMillis(this.timeBetweenEvictionRunsMillis.intValue());
/*     */ 
/*     */     
/*  65 */     dataSource.setMinEvictableIdleTimeMillis(this.minEvictableIdleTimeMillis.intValue());
/*  66 */     dataSource.setValidationQuery(this.validationQuery);
/*  67 */     dataSource.setTestWhileIdle(this.testWhileIdle.booleanValue());
/*  68 */     dataSource.setTestOnBorrow(this.testOnBorrow.booleanValue());
/*  69 */     dataSource.setTestOnReturn(this.testOnReturn.booleanValue());
/*     */ 
/*     */     
/*  72 */     dataSource.setPoolPreparedStatements(this.poolPreparedStatements.booleanValue());
/*  73 */     dataSource.setMaxPoolPreparedStatementPerConnectionSize(this.maxPoolPreparedStatementPerConnectionSize.intValue());
/*     */     
/*     */     try {
/*  76 */       dataSource.setFilters(this.filters);
/*  77 */     } catch (SQLException e) {
/*  78 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getUrl() {
/*  83 */     return this.url;
/*     */   }
/*     */   
/*     */   public void setUrl(String url) {
/*  87 */     this.url = url;
/*     */   }
/*     */   
/*     */   public String getUsername() {
/*  91 */     return this.username;
/*     */   }
/*     */   
/*     */   public void setUsername(String username) {
/*  95 */     this.username = username;
/*     */   }
/*     */   
/*     */   public String getPassword() {
/*  99 */     return this.password;
/*     */   }
/*     */   
/*     */   public void setPassword(String password) {
/* 103 */     this.password = password;
/*     */   }
/*     */   
/*     */   public String getDriverClassName() {
/* 107 */     return this.driverClassName;
/*     */   }
/*     */   
/*     */   public void setDriverClassName(String driverClassName) {
/* 111 */     this.driverClassName = driverClassName;
/*     */   }
/*     */   
/*     */   public Integer getInitialSize() {
/* 115 */     return this.initialSize;
/*     */   }
/*     */   
/*     */   public void setInitialSize(Integer initialSize) {
/* 119 */     this.initialSize = initialSize;
/*     */   }
/*     */   
/*     */   public Integer getMinIdle() {
/* 123 */     return this.minIdle;
/*     */   }
/*     */   
/*     */   public void setMinIdle(Integer minIdle) {
/* 127 */     this.minIdle = minIdle;
/*     */   }
/*     */   
/*     */   public Integer getMaxActive() {
/* 131 */     return this.maxActive;
/*     */   }
/*     */   
/*     */   public void setMaxActive(Integer maxActive) {
/* 135 */     this.maxActive = maxActive;
/*     */   }
/*     */   
/*     */   public Integer getMaxWait() {
/* 139 */     return this.maxWait;
/*     */   }
/*     */   
/*     */   public void setMaxWait(Integer maxWait) {
/* 143 */     this.maxWait = maxWait;
/*     */   }
/*     */   
/*     */   public Integer getTimeBetweenEvictionRunsMillis() {
/* 147 */     return this.timeBetweenEvictionRunsMillis;
/*     */   }
/*     */   
/*     */   public void setTimeBetweenEvictionRunsMillis(Integer timeBetweenEvictionRunsMillis) {
/* 151 */     this.timeBetweenEvictionRunsMillis = timeBetweenEvictionRunsMillis;
/*     */   }
/*     */   
/*     */   public Integer getMinEvictableIdleTimeMillis() {
/* 155 */     return this.minEvictableIdleTimeMillis;
/*     */   }
/*     */   
/*     */   public void setMinEvictableIdleTimeMillis(Integer minEvictableIdleTimeMillis) {
/* 159 */     this.minEvictableIdleTimeMillis = minEvictableIdleTimeMillis;
/*     */   }
/*     */   
/*     */   public String getValidationQuery() {
/* 163 */     return this.validationQuery;
/*     */   }
/*     */   
/*     */   public void setValidationQuery(String validationQuery) {
/* 167 */     this.validationQuery = validationQuery;
/*     */   }
/*     */   
/*     */   public Boolean getTestWhileIdle() {
/* 171 */     return this.testWhileIdle;
/*     */   }
/*     */   
/*     */   public void setTestWhileIdle(Boolean testWhileIdle) {
/* 175 */     this.testWhileIdle = testWhileIdle;
/*     */   }
/*     */   
/*     */   public Boolean getTestOnBorrow() {
/* 179 */     return this.testOnBorrow;
/*     */   }
/*     */   
/*     */   public void setTestOnBorrow(Boolean testOnBorrow) {
/* 183 */     this.testOnBorrow = testOnBorrow;
/*     */   }
/*     */   
/*     */   public Boolean getTestOnReturn() {
/* 187 */     return this.testOnReturn;
/*     */   }
/*     */   
/*     */   public void setTestOnReturn(Boolean testOnReturn) {
/* 191 */     this.testOnReturn = testOnReturn;
/*     */   }
/*     */   
/*     */   public Boolean getPoolPreparedStatements() {
/* 195 */     return this.poolPreparedStatements;
/*     */   }
/*     */   
/*     */   public void setPoolPreparedStatements(Boolean poolPreparedStatements) {
/* 199 */     this.poolPreparedStatements = poolPreparedStatements;
/*     */   }
/*     */   
/*     */   public Integer getMaxPoolPreparedStatementPerConnectionSize() {
/* 203 */     return this.maxPoolPreparedStatementPerConnectionSize;
/*     */   }
/*     */   
/*     */   public void setMaxPoolPreparedStatementPerConnectionSize(Integer maxPoolPreparedStatementPerConnectionSize) {
/* 207 */     this.maxPoolPreparedStatementPerConnectionSize = maxPoolPreparedStatementPerConnectionSize;
/*     */   }
/*     */   
/*     */   public String getFilters() {
/* 211 */     return this.filters;
/*     */   }
/*     */   
/*     */   public void setFilters(String filters) {
/* 215 */     this.filters = filters;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\config\properties\DruidProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */