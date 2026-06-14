/*    */ package com.pgdp.core.config;
/*    */ 
/*    */ import com.pgdp.core.base.controller.GunsErrorView;
/*    */ import com.pgdp.core.exception.GunsException;
/*    */ import com.pgdp.core.exception.GunsExceptionEnum;
/*    */ import com.pgdp.core.util.DateUtil;
/*    */ import jakarta.annotation.PostConstruct;
/*    */ import java.util.Date;
/*    */ import java.util.regex.Pattern;
/*    */ import org.springframework.beans.factory.annotation.Autowired;
/*    */ import org.springframework.context.annotation.Bean;
/*    */ import org.springframework.context.annotation.Configuration;
/*    */ import org.springframework.core.convert.converter.Converter;
/*    */ import org.springframework.core.convert.support.GenericConversionService;
/*    */ import org.springframework.web.bind.support.ConfigurableWebBindingInitializer;
/*    */ import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
/*    */ import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Configuration
/*    */ public class DefaultWebConfig
/*    */   extends WebMvcConfigurationSupport
/*    */ {
/*    */   @Autowired
/*    */   private RequestMappingHandlerAdapter handlerAdapter;
/*    */   
/*    */   @Bean({"error"})
/*    */   public GunsErrorView error() {
/* 30 */     return new GunsErrorView();
/*    */   }
/*    */   
/*    */   @PostConstruct
/*    */   public void addConversionConfig() {
/* 35 */     ConfigurableWebBindingInitializer initializer = (ConfigurableWebBindingInitializer)this.handlerAdapter.getWebBindingInitializer();
/* 36 */     GenericConversionService genericConversionService = (GenericConversionService)initializer.getConversionService();
/* 37 */     genericConversionService.addConverter(new StringToDateConverter());
/*    */   }
/*    */ 
/*    */   
/*    */   public class StringToDateConverter
/*    */     implements Converter<String, Date>
/*    */   {
/*    */     public Date convert(String dateString) {
/* 45 */       String patternDate = "\\d{4}-\\d{1,2}-\\d{1,2}";
/* 46 */       String patternTimeMinutes = "\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}";
/* 47 */       String patternTimeSeconds = "\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}";
/*    */       
/* 49 */       boolean dateFlag = Pattern.matches(patternDate, dateString);
/* 50 */       boolean timeMinutesFlag = Pattern.matches(patternTimeMinutes, dateString);
/* 51 */       boolean timeSecondsFlag = Pattern.matches(patternTimeSeconds, dateString);
/*    */       
/* 53 */       if (dateFlag)
/* 54 */         return DateUtil.parseDate(dateString); 
/* 55 */       if (timeMinutesFlag)
/* 56 */         return DateUtil.parseTimeMinutes(dateString); 
/* 57 */       if (timeSecondsFlag) {
/* 58 */         return DateUtil.parseTime(dateString);
/*    */       }
/* 60 */       throw new GunsException(GunsExceptionEnum.INVLIDE_DATE_STRING);
/*    */     }
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\config\DefaultWebConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */