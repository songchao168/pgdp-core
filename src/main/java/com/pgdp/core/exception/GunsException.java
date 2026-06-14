/*    */ package com.pgdp.core.exception;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GunsException
/*    */   extends RuntimeException
/*    */ {
/*    */   private Integer code;
/*    */   private String message;
/*    */   
/*    */   public GunsException(ServiceExceptionEnum serviceExceptionEnum) {
/* 16 */     this.code = serviceExceptionEnum.getCode();
/* 17 */     this.message = serviceExceptionEnum.getMessage();
/*    */   }
/*    */   
/*    */   public GunsException(Integer code, String message) {
/* 21 */     this.code = code;
/* 22 */     this.message = message;
/*    */   }
/*    */   
/*    */   public GunsException(String message) {
/* 26 */     this(Integer.valueOf(-1), message);
/*    */   }
/*    */   
/*    */   public Integer getCode() {
/* 30 */     return this.code;
/*    */   }
/*    */   
/*    */   public void setCode(Integer code) {
/* 34 */     this.code = code;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 39 */     return this.message;
/*    */   }
/*    */   
/*    */   public void setMessage(String message) {
/* 43 */     this.message = message;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\exception\GunsException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */