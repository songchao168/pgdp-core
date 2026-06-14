/*    */ package com.pgdp.core.aop;
/*    */ 
/*    */ import com.pgdp.core.base.tips.ErrorTip;
/*    */ import com.pgdp.core.exception.GunsException;
/*    */ import com.pgdp.core.exception.GunsExceptionEnum;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ import org.springframework.http.HttpStatus;
/*    */ import org.springframework.web.bind.annotation.ExceptionHandler;
/*    */ import org.springframework.web.bind.annotation.ResponseBody;
/*    */ import org.springframework.web.bind.annotation.ResponseStatus;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BaseControllerExceptionHandler
/*    */ {
/* 21 */   private Logger log = LoggerFactory.getLogger(getClass());
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @ExceptionHandler({GunsException.class})
/*    */   @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
/*    */   @ResponseBody
/*    */   public ErrorTip notFount(GunsException e) {
/* 30 */     this.log.error("业务异常:", (Throwable)e);
/* 31 */     return new ErrorTip(e.getCode().intValue(), e.getMessage());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @ExceptionHandler({RuntimeException.class})
/*    */   @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
/*    */   @ResponseBody
/*    */   public ErrorTip notFount(RuntimeException e) {
/* 41 */     this.log.error("运行时异常:", e);
/* 42 */     return new ErrorTip(GunsExceptionEnum.SERVER_ERROR.getCode().intValue(), GunsExceptionEnum.SERVER_ERROR.getMessage());
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\aop\BaseControllerExceptionHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */