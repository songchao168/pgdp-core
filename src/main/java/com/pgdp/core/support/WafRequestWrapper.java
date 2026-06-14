/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import jakarta.servlet.http.Cookie;
/*     */ import jakarta.servlet.http.HttpServletRequest;
/*     */ import jakarta.servlet.http.HttpServletRequestWrapper;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WafRequestWrapper
/*     */   extends HttpServletRequestWrapper
/*     */ {
/*     */   private boolean filterXSS = true;
/*     */   private boolean filterSQL = true;
/*     */   
/*     */   public WafRequestWrapper(HttpServletRequest request, boolean filterXSS, boolean filterSQL) {
/*  38 */     super(request);
/*  39 */     this.filterXSS = filterXSS;
/*  40 */     this.filterSQL = filterSQL;
/*     */   }
/*     */ 
/*     */   
/*     */   public WafRequestWrapper(HttpServletRequest request) {
/*  45 */     this(request, true, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getParameterValues(String parameter) {
/*  57 */     String[] values = super.getParameterValues(parameter);
/*  58 */     if (values == null) {
/*  59 */       return null;
/*     */     }
/*     */     
/*  62 */     int count = values.length;
/*  63 */     String[] encodedValues = new String[count];
/*  64 */     for (int i = 0; i < count; i++) {
/*  65 */       encodedValues[i] = filterParamString(values[i]);
/*     */     }
/*     */     
/*  68 */     return encodedValues;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getParameterMap() {
/*  74 */     Map<String, String[]> primary = super.getParameterMap();
/*  75 */     Map<String, String[]> result = (Map)new HashMap<>(primary.size());
/*  76 */     for (Map.Entry<String, String[]> entry : primary.entrySet()) {
/*  77 */       result.put(entry.getKey(), filterEntryString(entry.getValue()));
/*     */     }
/*  79 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   protected String[] filterEntryString(String[] rawValue) {
/*  84 */     for (int i = 0; i < rawValue.length; i++) {
/*  85 */       rawValue[i] = filterParamString(rawValue[i]);
/*     */     }
/*  87 */     return rawValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameter(String parameter) {
/*  98 */     return filterParamString(super.getParameter(parameter));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHeader(String name) {
/* 110 */     return filterParamString(super.getHeader(name));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cookie[] getCookies() {
/* 120 */     Cookie[] existingCookies = super.getCookies();
/* 121 */     if (existingCookies != null) {
/* 122 */       for (int i = 0; i < existingCookies.length; i++) {
/* 123 */         Cookie cookie = existingCookies[i];
/* 124 */         cookie.setValue(filterParamString(cookie.getValue()));
/*     */       } 
/*     */     }
/* 127 */     return existingCookies;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String filterParamString(String rawValue) {
/* 137 */     if (rawValue == null) {
/* 138 */       return null;
/*     */     }
/* 140 */     String tmpStr = rawValue;
/* 141 */     if (this.filterXSS) {
/* 142 */       tmpStr = WafKit.stripXSS(rawValue);
/*     */     }
/* 144 */     if (this.filterSQL) {
/* 145 */       tmpStr = WafKit.stripSqlInjection(tmpStr);
/*     */     }
/* 147 */     return tmpStr;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\WafRequestWrapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */