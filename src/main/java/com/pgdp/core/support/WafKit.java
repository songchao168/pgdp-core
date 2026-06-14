/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import java.util.regex.Pattern;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WafKit
/*     */ {
/*     */   public static String stripXSS(String value) {
/*  35 */     String rlt = null;
/*     */     
/*  37 */     if (value != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  43 */       rlt = value.replaceAll("", "");
/*     */ 
/*     */       
/*  46 */       Pattern scriptPattern = Pattern.compile("<script>(.*?)</script>", 2);
/*  47 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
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
/*  59 */       scriptPattern = Pattern.compile("</script>", 2);
/*  60 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  63 */       scriptPattern = Pattern.compile("<script(.*?)>", 42);
/*     */       
/*  65 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  68 */       scriptPattern = Pattern.compile("eval\\((.*?)\\)", 42);
/*     */       
/*  70 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  73 */       scriptPattern = Pattern.compile("expression\\((.*?)\\)", 42);
/*     */       
/*  75 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  78 */       scriptPattern = Pattern.compile("javascript:", 2);
/*  79 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  82 */       scriptPattern = Pattern.compile("vbscript:", 2);
/*  83 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */ 
/*     */       
/*  86 */       scriptPattern = Pattern.compile("onload(.*?)=", 42);
/*     */       
/*  88 */       rlt = scriptPattern.matcher(rlt).replaceAll("");
/*     */     } 
/*     */     
/*  91 */     return rlt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String stripSqlInjection(String value) {
/* 101 */     return (value == null) ? null : value.replaceAll("('.+--)|(--)|(%7C)", "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String stripSqlXSS(String value) {
/* 111 */     return stripXSS(stripSqlInjection(value));
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\WafKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */