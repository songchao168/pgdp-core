/*    */ package com.pgdp.core.support.exception;
/*    */ 
/*    */ import com.pgdp.core.support.StrKit;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ToolBoxException
/*    */   extends RuntimeException
/*    */ {
/*    */   private static final long serialVersionUID = 8247610319171014183L;
/*    */   
/*    */   public ToolBoxException(Throwable e) {
/* 28 */     super(e.getMessage(), e);
/*    */   }
/*    */   
/*    */   public ToolBoxException(String message) {
/* 32 */     super(message);
/*    */   }
/*    */   
/*    */   public ToolBoxException(String messageTemplate, Object... params) {
/* 36 */     super(StrKit.format(messageTemplate, params));
/*    */   }
/*    */   
/*    */   public ToolBoxException(String message, Throwable throwable) {
/* 40 */     super(message, throwable);
/*    */   }
/*    */   
/*    */   public ToolBoxException(Throwable throwable, String messageTemplate, Object... params) {
/* 44 */     super(StrKit.format(messageTemplate, params), throwable);
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\exception\ToolBoxException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */