/*    */ package com.pgdp.core.base.controller;
/*    */ 
/*    */ import org.springframework.stereotype.Controller;
/*    */ import org.springframework.ui.Model;
/*    */ import org.springframework.web.bind.annotation.RequestMapping;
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
/*    */ @Controller
/*    */ @RequestMapping({"/global"})
/*    */ public class GlobalController
/*    */ {
/*    */   @RequestMapping(path = {"/error"})
/*    */   public String errorPage() {
/* 24 */     return "/404.html";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @RequestMapping(path = {"/sessionError"})
/*    */   public String errorPageInfo(Model model) {
/* 34 */     model.addAttribute("tips", "session超时");
/* 35 */     return "/login.html";
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\base\controller\GlobalController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */