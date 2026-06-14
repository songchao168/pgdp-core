/*    */ package com.pgdp.core.support;
/*    */ 
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DateTime
/*    */   extends Date
/*    */ {
/*    */   private static final long serialVersionUID = -5395712593979185936L;
/*    */   
/*    */   public static DateTime parse(Date date) {
/* 19 */     return new DateTime(date);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DateTime() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DateTime(Date date) {
/* 34 */     this(date.getTime());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DateTime(long timeMillis) {
/* 42 */     super(timeMillis);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 47 */     return DateTimeKit.formatDateTime(this);
/*    */   }
/*    */   
/*    */   public String toString(String format) {
/* 51 */     return DateTimeKit.format(this, format);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toMsStr() {
/* 58 */     return DateTimeKit.format(this, "yyyy-MM-dd HH:mm:ss.SSS");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Date toDate() {
/* 65 */     return new Date(getTime());
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\DateTime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */