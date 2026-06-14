/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import com.baomidou.mybatisplus.core.toolkit.IdWorker;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IdGenerator
/*    */ {
/*    */   public static String getId() {
/* 14 */     return String.valueOf(IdWorker.getId());
/*    */   }
/*    */   
/*    */   public static long getIdLong() {
/* 18 */     return IdWorker.getId();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\IdGenerator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */