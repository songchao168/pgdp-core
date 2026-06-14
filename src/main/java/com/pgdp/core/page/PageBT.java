/*    */ package com.pgdp.core.page;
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
/*    */ public class PageBT
/*    */ {
/*    */   private int limit;
/*    */   private int offset;
/*    */   private String order;
/*    */   
/*    */   public PageBT() {}
/*    */   
/*    */   public PageBT(int limit, int offset) {
/* 24 */     this.limit = limit;
/* 25 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public int getLimit() {
/* 29 */     return this.limit;
/*    */   }
/*    */   
/*    */   public void setLimit(int limit) {
/* 33 */     this.limit = limit;
/*    */   }
/*    */   
/*    */   public int getOffset() {
/* 37 */     return this.offset;
/*    */   }
/*    */   
/*    */   public void setOffset(int offset) {
/* 41 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public String getOrder() {
/* 45 */     return this.order;
/*    */   }
/*    */   
/*    */   public void setOrder(String order) {
/* 49 */     this.order = order;
/*    */   }
/*    */   
/*    */   public int getPageSize() {
/* 53 */     return this.limit;
/*    */   }
/*    */   
/*    */   public int getPageNumber() {
/* 57 */     return this.offset / this.limit + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 62 */     return "PageBT [limit=" + this.limit + ", offset=" + this.offset + ", order=" + this.order + "]";
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\page\PageBT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */