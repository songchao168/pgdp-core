/*    */ package com.pgdp.core.xss;
/*    */ 
/*    */ import jakarta.servlet.http.HttpServletRequest;
/*    */ import jakarta.servlet.http.HttpServletRequestWrapper;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XssHttpServletRequestWrapper
/*    */   extends HttpServletRequestWrapper
/*    */ {
/*    */   public XssHttpServletRequestWrapper(HttpServletRequest servletRequest) {
/* 12 */     super(servletRequest);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String[] getParameterValues(String parameter) {
/* 18 */     String[] values = super.getParameterValues(parameter);
/*    */     
/* 20 */     if (values == null)
/*    */     {
/* 22 */       return null;
/*    */     }
/*    */ 
/*    */     
/* 26 */     int count = values.length;
/*    */     
/* 28 */     String[] encodedValues = new String[count];
/*    */     
/* 30 */     for (int i = 0; i < count; i++)
/*    */     {
/* 32 */       encodedValues[i] = cleanXSS(values[i]);
/*    */     }
/*    */ 
/*    */     
/* 36 */     return encodedValues;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getParameter(String parameter) {
/* 42 */     String value = super.getParameter(parameter);
/*    */     
/* 44 */     if (value == null)
/*    */     {
/* 46 */       return null;
/*    */     }
/*    */ 
/*    */     
/* 50 */     return cleanXSS(value);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getHeader(String name) {
/* 56 */     String value = super.getHeader(name);
/*    */     
/* 58 */     if (value == null)
/*    */     {
/* 60 */       return null;
/*    */     }
/* 62 */     return cleanXSS(value);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private String cleanXSS(String value) {
/* 70 */     value = value.replaceAll("<", "& lt;").replaceAll(">", "& gt;");
/*    */     
/* 72 */     value = value.replaceAll("\\(", "& #40;").replaceAll("\\)", "& #41;");
/*    */     
/* 74 */     value = value.replaceAll("'", "& #39;");
/*    */     
/* 76 */     value = value.replaceAll("eval\\((.*)\\)", "");
/*    */     
/* 78 */     value = value.replaceAll("[\\\"\\'][\\s]*javascript:(.*)[\\\"\\']", "\"\"");
/*    */     
/* 80 */     value = value.replaceAll("script", "");
/*    */     
/* 82 */     return value;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\xss\XssHttpServletRequestWrapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */