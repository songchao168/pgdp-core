/*    */ package com.pgdp.core.config;
/*    */ 
/*    */ import com.pgdp.core.mutidatasource.aop.MultiSourceExAop;
/*    */ import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
/*    */ import org.springframework.context.annotation.Bean;
/*    */ import org.springframework.context.annotation.Configuration;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Configuration
/*    */ @ConditionalOnProperty(prefix = "guns", name = {"muti-datasource-open"}, havingValue = "true")
/*    */ public class DefaultMultiConfig
/*    */ {
/*    */   @Bean
/*    */   public MultiSourceExAop multiSourceExAop() {
/* 20 */     return new MultiSourceExAop();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\config\DefaultMultiConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */