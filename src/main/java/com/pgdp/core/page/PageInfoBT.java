/*    */ package com.pgdp.core.page;
/*    */ 
/*    */ import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/*    */ import java.util.List;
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
/*    */ public class PageInfoBT<T>
/*    */ {
/*    */   private List<T> rows;
/*    */   private long total;
/*    */   
/*    */   public PageInfoBT(Page<T> page) {
/* 22 */     this.rows = page.getRecords();
/* 23 */     this.total = page.getTotal();
/*    */   }
/*    */   
/*    */   public List<T> getRows() {
/* 27 */     return this.rows;
/*    */   }
/*    */   
/*    */   public void setRows(List<T> rows) {
/* 31 */     this.rows = rows;
/*    */   }
/*    */   
/*    */   public long getTotal() {
/* 35 */     return this.total;
/*    */   }
/*    */   
/*    */   public void setTotal(long total) {
/* 39 */     this.total = total;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\page\PageInfoBT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */