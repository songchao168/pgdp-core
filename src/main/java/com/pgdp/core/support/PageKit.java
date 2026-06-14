/*    */ package com.pgdp.core.support;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PageKit
/*    */ {
/*    */   public static int[] transToStartEnd(int pageNo, int countPerPage) {
/* 26 */     if (pageNo < 1) {
/* 27 */       pageNo = 1;
/*    */     }
/*    */     
/* 30 */     if (countPerPage < 1) {
/* 31 */       countPerPage = 0;
/*    */     }
/*    */ 
/*    */     
/* 35 */     int start = (pageNo - 1) * countPerPage;
/* 36 */     int end = start + countPerPage;
/*    */     
/* 38 */     return new int[] { start, end };
/*    */   }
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
/*    */   public static int totalPage(int totalCount, int numPerPage) {
/* 51 */     if (numPerPage == 0) {
/* 52 */       return 0;
/*    */     }
/* 54 */     return (totalCount % numPerPage == 0) ? (totalCount / numPerPage) : (
/* 55 */       totalCount / numPerPage + 1);
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\PageKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */