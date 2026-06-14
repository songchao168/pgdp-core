/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import java.util.ArrayList;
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
/*    */ public class SqlUtil
/*    */ {
/*    */   public static String parse(List<?> list) {
/* 19 */     String str = "";
/* 20 */     if (list != null && list.size() > 0) {
/* 21 */       str = String.valueOf(str) + "?";
/* 22 */       for (int i = 1; i < list.size(); i++) {
/* 23 */         str = String.valueOf(str) + ",?";
/*    */       }
/*    */     } 
/* 26 */     return str;
/*    */   }
/*    */   
/*    */   public static void main(String[] args) {
/* 30 */     ArrayList<Object> arrayList = new ArrayList();
/* 31 */     arrayList.add(Integer.valueOf(2));
/* 32 */     arrayList.add(Integer.valueOf(2));
/* 33 */     System.out.println(parse(arrayList));
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\SqlUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */