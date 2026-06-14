/*    */ package com.pgdp.core.config;
/*    */ 
/*    */ import com.pgdp.core.config.properties.DruidProperties;
/*    */ import org.springframework.boot.context.properties.ConfigurationProperties;
/*    */ import org.springframework.context.annotation.Bean;
/*    */ import org.springframework.context.annotation.Configuration;
/*    */ import org.springframework.context.annotation.PropertySource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Configuration
/*    */ @PropertySource({"classpath:/default-config.properties"})
/*    */ public class DefaultProperties
/*    */ {
/*    */   @Bean
/*    */   @ConfigurationProperties(prefix = "spring.datasource")
/*    */   public DruidProperties druidProperties() {
/* 22 */     return new DruidProperties();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\config\DefaultProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */