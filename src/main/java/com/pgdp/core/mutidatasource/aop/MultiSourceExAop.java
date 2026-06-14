/*    */ package com.pgdp.core.mutidatasource.aop;
/*    */ 
/*    */ import com.pgdp.core.config.properties.MutiDataSourceProperties;
/*    */ import com.pgdp.core.mutidatasource.DataSourceContextHolder;
/*    */ import com.pgdp.core.mutidatasource.annotion.DataSource;
/*    */ import java.lang.reflect.Method;
/*    */ import org.aspectj.lang.ProceedingJoinPoint;
/*    */ import org.aspectj.lang.Signature;
/*    */ import org.aspectj.lang.annotation.Around;
/*    */ import org.aspectj.lang.annotation.Aspect;
/*    */ import org.aspectj.lang.annotation.Pointcut;
/*    */ import org.aspectj.lang.reflect.MethodSignature;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ import org.springframework.beans.factory.annotation.Autowired;
/*    */ import org.springframework.core.Ordered;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Aspect
/*    */ public class MultiSourceExAop
/*    */   implements Ordered
/*    */ {
/* 30 */   private Logger log = LoggerFactory.getLogger(getClass());
/*    */ 
/*    */   
/*    */   @Autowired
/*    */   MutiDataSourceProperties mutiDataSourceProperties;
/*    */ 
/*    */   
/*    */   @Pointcut("@annotation(com.pgdp.core.mutidatasource.annotion.DataSource)")
/*    */   private void cut() {}
/*    */ 
/*    */   
/*    */   @Around("cut()")
/*    */   public Object around(ProceedingJoinPoint point) throws Throwable {
/* 43 */     Signature signature = point.getSignature();
/* 44 */     MethodSignature methodSignature = null;
/* 45 */     if (!(signature instanceof MethodSignature)) {
/* 46 */       throw new IllegalArgumentException("该注解只能用于方法");
/*    */     }
/* 48 */     methodSignature = (MethodSignature)signature;
/*    */     
/* 50 */     Object target = point.getTarget();
/* 51 */     Method currentMethod = target.getClass().getMethod(methodSignature.getName(), methodSignature.getParameterTypes());
/*    */     
/* 53 */     DataSource datasource = currentMethod.<DataSource>getAnnotation(DataSource.class);
/* 54 */     if (datasource != null) {
/* 55 */       DataSourceContextHolder.setDataSourceType(datasource.name());
/* 56 */       this.log.debug("设置数据源为：" + datasource.name());
/*    */     } else {
/* 58 */       DataSourceContextHolder.setDataSourceType(this.mutiDataSourceProperties.getDataSourceNames()[0]);
/* 59 */       this.log.debug("设置数据源为：dataSourceCurrent");
/*    */     } 
/*    */     
/*    */     try {
/* 63 */       return point.proceed();
/*    */     } finally {
/* 65 */       this.log.debug("清空数据源信息！");
/* 66 */       DataSourceContextHolder.clearDataSourceType();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getOrder() {
/* 76 */     return 1;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\mutidatasource\aop\MultiSourceExAop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */