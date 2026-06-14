/*    */ package com.pgdp.core.datascope;
/*    */ 
/*    */ import com.baomidou.mybatisplus.core.toolkit.PluginUtils;
/*    */ import com.pgdp.core.support.CollectionKit;
/*    */ import java.sql.Connection;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Properties;
/*    */ import org.apache.ibatis.executor.statement.StatementHandler;
/*    */ import org.apache.ibatis.mapping.BoundSql;
/*    */ import org.apache.ibatis.mapping.MappedStatement;
/*    */ import org.apache.ibatis.mapping.SqlCommandType;
/*    */ import org.apache.ibatis.plugin.Interceptor;
/*    */ import org.apache.ibatis.plugin.Intercepts;
/*    */ import org.apache.ibatis.plugin.Invocation;
/*    */ import org.apache.ibatis.plugin.Plugin;
/*    */ import org.apache.ibatis.plugin.Signature;
/*    */ import org.apache.ibatis.reflection.MetaObject;
/*    */ import org.apache.ibatis.reflection.SystemMetaObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Intercepts({@Signature(type = StatementHandler.class, method = "prepare", args = {Connection.class, Integer.class})})
/*    */ public class DataScopeInterceptor
/*    */   implements Interceptor
/*    */ {
/*    */   public Object intercept(Invocation invocation) throws Throwable {
/* 31 */     StatementHandler statementHandler = (StatementHandler)PluginUtils.realTarget(invocation.getTarget());
/* 32 */     MetaObject metaStatementHandler = SystemMetaObject.forObject(statementHandler);
/* 33 */     MappedStatement mappedStatement = (MappedStatement)metaStatementHandler.getValue("delegate.mappedStatement");
/*    */     
/* 35 */     if (!SqlCommandType.SELECT.equals(mappedStatement.getSqlCommandType())) {
/* 36 */       return invocation.proceed();
/*    */     }
/*    */     
/* 39 */     BoundSql boundSql = (BoundSql)metaStatementHandler.getValue("delegate.boundSql");
/* 40 */     String originalSql = boundSql.getSql();
/* 41 */     Object parameterObject = boundSql.getParameterObject();
/*    */ 
/*    */     
/* 44 */     DataScope dataScope = findDataScopeObject(parameterObject);
/*    */     
/* 46 */     if (dataScope == null) {
/* 47 */       return invocation.proceed();
/*    */     }
/* 49 */     String scopeName = dataScope.getScopeName();
/* 50 */     List<Integer> deptIds = dataScope.getDeptIds();
/* 51 */     String join = CollectionKit.join(deptIds, ",");
/* 52 */     originalSql = "select * from (" + originalSql + ") temp_data_scope where temp_data_scope." + scopeName + " in (" + join + ")";
/* 53 */     metaStatementHandler.setValue("delegate.boundSql.sql", originalSql);
/* 54 */     return invocation.proceed();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DataScope findDataScopeObject(Object parameterObj) {
/* 62 */     if (parameterObj instanceof DataScope)
/* 63 */       return (DataScope)parameterObj; 
/* 64 */     if (parameterObj instanceof Map) {
/* 65 */       for (Object val : ((Map)parameterObj).values()) {
/* 66 */         if (val instanceof DataScope) {
/* 67 */           return (DataScope)val;
/*    */         }
/*    */       } 
/*    */     }
/* 71 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object plugin(Object target) {
/* 76 */     return Plugin.wrap(target, this);
/*    */   }
/*    */   
/*    */   public void setProperties(Properties properties) {}
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\datascope\DataScopeInterceptor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */