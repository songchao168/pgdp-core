/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import jakarta.servlet.http.HttpServletRequest;
/*     */ import jakarta.servlet.http.HttpServletResponse;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.PrintWriter;
/*     */ import java.net.URL;
/*     */ import java.net.URLConnection;
/*     */ import java.net.URLEncoder;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.springframework.web.context.request.RequestContextHolder;
/*     */ import org.springframework.web.context.request.ServletRequestAttributes;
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
/*     */ public class HttpKit
/*     */ {
/*     */   public static String getIp() {
/*  38 */     return getRequest().getRemoteHost();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<String, String> getRequestParameters() {
/*  45 */     HashMap<String, String> values = new HashMap<>();
/*  46 */     HttpServletRequest request = getRequest();
/*  47 */     Enumeration<String> enums = request.getParameterNames();
/*  48 */     while (enums.hasMoreElements()) {
/*  49 */       String paramName = enums.nextElement();
/*  50 */       String paramValue = request.getParameter(paramName);
/*  51 */       values.put(paramName, paramValue);
/*     */     } 
/*  53 */     return values;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HttpServletResponse getResponse() {
/*  60 */     HttpServletResponse response = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getResponse();
/*  61 */     return response;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HttpServletRequest getRequest() {
/*  69 */     HttpServletRequest request = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
/*  70 */     return (HttpServletRequest)new WafRequestWrapper(request);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String sendGet(String url, Map<String, String> param) {
/*  81 */     String result = "";
/*  82 */     BufferedReader in = null;
/*     */     try {
/*  84 */       StringBuffer query = new StringBuffer();
/*     */       
/*  86 */       for (Map.Entry<String, String> kv : param.entrySet()) {
/*  87 */         query.append(String.valueOf(URLEncoder.encode(kv.getKey(), "UTF-8")) + "=");
/*  88 */         query.append(String.valueOf(URLEncoder.encode(kv.getValue(), "UTF-8")) + "&");
/*     */       } 
/*  90 */       if (query.lastIndexOf("&") > 0) {
/*  91 */         query.deleteCharAt(query.length() - 1);
/*     */       }
/*     */       
/*  94 */       String urlNameString = String.valueOf(url) + "?" + query.toString();
/*  95 */       URL realUrl = new URL(urlNameString);
/*     */       
/*  97 */       URLConnection connection = realUrl.openConnection();
/*     */       
/*  99 */       connection.setRequestProperty("accept", "*/*");
/* 100 */       connection.setRequestProperty("connection", "Keep-Alive");
/* 101 */       connection.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
/*     */       
/* 103 */       connection.connect();
/*     */       
/* 105 */       Map<String, List<String>> map = connection.getHeaderFields();
/*     */       
/* 107 */       for (String key : map.keySet()) {
/* 108 */         System.out.println(String.valueOf(key) + "--->" + map.get(key));
/*     */       }
/*     */       
/* 111 */       in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
/*     */       String line;
/* 113 */       while ((line = in.readLine()) != null) {
/* 114 */         result = String.valueOf(result) + line;
/*     */       }
/* 116 */     } catch (Exception e) {
/* 117 */       System.out.println("发送GET请求出现异常！" + e);
/* 118 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/* 123 */         if (in != null) {
/* 124 */           in.close();
/*     */         }
/* 126 */       } catch (Exception e2) {
/* 127 */         e2.printStackTrace();
/*     */       } 
/*     */     } 
/* 130 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String sendPost(String url, Map<String, String> param) {
/* 141 */     PrintWriter out = null;
/* 142 */     BufferedReader in = null;
/* 143 */     String result = "";
/*     */     try {
/* 145 */       String para = "";
/* 146 */       for (String key : param.keySet()) {
/* 147 */         para = String.valueOf(para) + key + "=" + (String)param.get(key) + "&";
/*     */       }
/* 149 */       if (para.lastIndexOf("&") > 0) {
/* 150 */         para = para.substring(0, para.length() - 1);
/*     */       }
/* 152 */       String urlNameString = String.valueOf(url) + "?" + para;
/* 153 */       URL realUrl = new URL(urlNameString);
/*     */       
/* 155 */       URLConnection conn = realUrl.openConnection();
/*     */       
/* 157 */       conn.setRequestProperty("accept", "*/*");
/* 158 */       conn.setRequestProperty("connection", "Keep-Alive");
/* 159 */       conn.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
/*     */       
/* 161 */       conn.setDoOutput(true);
/* 162 */       conn.setDoInput(true);
/*     */       
/* 164 */       out = new PrintWriter(conn.getOutputStream());
/*     */       
/* 166 */       out.print(param);
/*     */       
/* 168 */       out.flush();
/*     */       
/* 170 */       in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
/*     */       String line;
/* 172 */       while ((line = in.readLine()) != null) {
/* 173 */         result = String.valueOf(result) + line;
/*     */       }
/* 175 */     } catch (Exception e) {
/* 176 */       System.out.println("发送 POST 请求出现异常！" + e);
/* 177 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/* 182 */         if (out != null) {
/* 183 */           out.close();
/*     */         }
/* 185 */         if (in != null) {
/* 186 */           in.close();
/*     */         }
/* 188 */       } catch (IOException ex) {
/* 189 */         ex.printStackTrace();
/*     */       } 
/*     */     } 
/* 192 */     return result;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\HttpKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */