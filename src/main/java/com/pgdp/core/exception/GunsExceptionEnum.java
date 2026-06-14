/*    */ package com.pgdp.core.exception;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum GunsExceptionEnum
/*    */   implements ServiceExceptionEnum
/*    */ {
/* 11 */   INVLIDE_DATE_STRING(
/*    */ 
/*    */     
/* 14 */     400, "输入日期格式不对"),
/*    */   
/* 16 */   WRITE_ERROR(
/*    */ 
/*    */     
/* 19 */     500, "渲染界面错误"),
/*    */   
/* 21 */   FILE_READING_ERROR(
/*    */ 
/*    */     
/* 24 */     400, "FILE_READING_ERROR!"),
/* 25 */   FILE_NOT_FOUND(400, "FILE_NOT_FOUND!"),
/*    */   
/* 27 */   REQUEST_NULL(
/*    */ 
/*    */     
/* 30 */     400, "请求有错误"),
/* 31 */   SERVER_ERROR(500, "服务器异常");
/*    */   
/*    */   GunsExceptionEnum(int code, String message) {
/* 34 */     this.code = Integer.valueOf(code);
/* 35 */     this.message = message;
/*    */   }
/*    */ 
/*    */   
/*    */   private Integer code;
/*    */   
/*    */   private String message;
/*    */   
/*    */   public Integer getCode() {
/* 44 */     return this.code;
/*    */   }
/*    */   
/*    */   public void setCode(Integer code) {
/* 48 */     this.code = code;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 53 */     return this.message;
/*    */   }
/*    */   
/*    */   public void setMessage(String message) {
/* 57 */     this.message = message;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\exception\GunsExceptionEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */