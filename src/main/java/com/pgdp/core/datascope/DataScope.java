/*    */ package com.pgdp.core.datascope;
/*    */ 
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
/*    */ public class DataScope
/*    */ {
/* 16 */   private String scopeName = "deptid";
/*    */ 
/*    */   
/*    */   private List<Integer> deptIds;
/*    */ 
/*    */ 
/*    */   
/*    */   public DataScope() {}
/*    */ 
/*    */   
/*    */   public DataScope(List<Integer> deptIds) {
/* 27 */     this.deptIds = deptIds;
/*    */   }
/*    */   
/*    */   public DataScope(String scopeName, List<Integer> deptIds) {
/* 31 */     this.scopeName = scopeName;
/* 32 */     this.deptIds = deptIds;
/*    */   }
/*    */   
/*    */   public List<Integer> getDeptIds() {
/* 36 */     return this.deptIds;
/*    */   }
/*    */   
/*    */   public void setDeptIds(List<Integer> deptIds) {
/* 40 */     this.deptIds = deptIds;
/*    */   }
/*    */   
/*    */   public String getScopeName() {
/* 44 */     return this.scopeName;
/*    */   }
/*    */   
/*    */   public void setScopeName(String scopeName) {
/* 48 */     this.scopeName = scopeName;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\datascope\DataScope.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */