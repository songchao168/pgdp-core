/*    */ package com.pgdp.core.base.warpper;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseControllerWarpper
/*    */ {
/* 14 */   public Object obj = null;
/*    */   
/*    */   public BaseControllerWarpper(Object obj) {
/* 17 */     this.obj = obj;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object warp() {
/* 22 */     if (this.obj instanceof List) {
/* 23 */       List<Map<String, Object>> list = (List<Map<String, Object>>)this.obj;
/* 24 */       for (Map<String, Object> map : list) {
/* 25 */         warpTheMap(map);
/*    */       }
/* 27 */       return list;
/* 28 */     }  if (this.obj instanceof Map) {
/* 29 */       Map<String, Object> map = (Map<String, Object>)this.obj;
/* 30 */       warpTheMap(map);
/* 31 */       return map;
/*    */     } 
/* 33 */     return this.obj;
/*    */   }
/*    */   
/*    */   protected abstract void warpTheMap(Map<String, Object> paramMap);
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\base\warpper\BaseControllerWarpper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */