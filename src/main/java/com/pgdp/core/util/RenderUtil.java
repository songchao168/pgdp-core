/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import com.alibaba.fastjson2.JSON;
/*    */ import com.pgdp.core.exception.GunsException;
/*    */ import com.pgdp.core.exception.GunsExceptionEnum;
/*    */ import jakarta.servlet.http.HttpServletResponse;
/*    */ import java.io.IOException;
/*    */ import java.io.PrintWriter;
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
/*    */ public class RenderUtil
/*    */ {
/*    */   public static void renderJson(HttpServletResponse response, Object jsonObject) {
/*    */     try {
/* 24 */       response.setContentType("application/json");
/* 25 */       response.setCharacterEncoding("UTF-8");
/* 26 */       PrintWriter writer = response.getWriter();
/* 27 */       writer.write(JSON.toJSONString(jsonObject));
/* 28 */     } catch (IOException e) {
/* 29 */       throw new GunsException(GunsExceptionEnum.WRITE_ERROR);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\RenderUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */