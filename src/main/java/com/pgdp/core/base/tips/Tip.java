/*    */ package com.pgdp.core.base.tips;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Tip
/*    */ {
/*    */   protected int code;
/*    */   protected String message;
/*    */   
/*    */   public int getCode() {
/* 15 */     return this.code;
/*    */   }
/*    */   
/*    */   public void setCode(int code) {
/* 19 */     this.code = code;
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 23 */     return this.message;
/*    */   }
/*    */   
/*    */   public void setMessage(String message) {
/* 27 */     this.message = message;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\base\tips\Tip.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */