/*    */ package com.pgdp.core.constant;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum IsMenu
/*    */ {
/* 11 */   YES(1, "是"),
/* 12 */   NO(0, "不是");
/*    */   
/*    */   int code;
/*    */   String message;
/*    */   
/*    */   IsMenu(int code, String message) {
/* 18 */     this.code = code;
/* 19 */     this.message = message;
/*    */   }

/*    */   public static IsMenu valueOf(int code) {
/*    */     for (IsMenu menu : values()) {
/*    */       if (menu.code == code) {
/*    */         return menu;
/*    */       }
/*    */     }
/*    */     return null;
/*    */   }
/*    */   
/*    */   public int getCode() {
/* 23 */     return this.code;
/*    */   }
/*    */   
/*    */   public void setCode(int code) {
/* 27 */     this.code = code;
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 31 */     return this.message;
/*    */   }
/*    */   
/*    */   public void setMessage(String message) {
/* 35 */     this.message = message;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\constant\IsMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */