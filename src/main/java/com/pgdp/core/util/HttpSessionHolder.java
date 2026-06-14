/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import jakarta.servlet.http.HttpSession;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HttpSessionHolder
/*    */ {
/* 13 */   private static ThreadLocal<HttpSession> tl = new ThreadLocal<>();
/*    */   
/*    */   public static void put(HttpSession s) {
/* 16 */     tl.set(s);
/*    */   }
/*    */   
/*    */   public static HttpSession get() {
/* 20 */     return tl.get();
/*    */   }
/*    */   
/*    */   public static void remove() {
/* 24 */     tl.remove();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\HttpSessionHolder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */