/*    */ package com.pgdp.core.node;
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
/*    */ public class ZTreeNode
/*    */ {
/*    */   private Long id;
/*    */   private Long pId;
/*    */   private String name;
/*    */   private Boolean open;
/*    */   private Boolean checked;
/*    */   
/*    */   public Long getId() {
/* 23 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Long id) {
/* 27 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Long getpId() {
/* 31 */     return this.pId;
/*    */   }
/*    */   
/*    */   public void setpId(Long pId) {
/* 35 */     this.pId = pId;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 39 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 43 */     this.name = name;
/*    */   }
/*    */   
/*    */   public Boolean getOpen() {
/* 47 */     return this.open;
/*    */   }
/*    */   
/*    */   public void setOpen(Boolean open) {
/* 51 */     this.open = open;
/*    */   }
/*    */   
/*    */   public Boolean getIsOpen() {
/* 55 */     return this.open;
/*    */   }
/*    */   
/*    */   public void setIsOpen(Boolean open) {
/* 59 */     this.open = open;
/*    */   }
/*    */   
/*    */   public Boolean getChecked() {
/* 63 */     return this.checked;
/*    */   }
/*    */   
/*    */   public void setChecked(Boolean checked) {
/* 67 */     this.checked = checked;
/*    */   }
/*    */   
/*    */   public static ZTreeNode createParent() {
/* 71 */     ZTreeNode zTreeNode = new ZTreeNode();
/* 72 */     zTreeNode.setChecked(Boolean.valueOf(true));
/* 73 */     zTreeNode.setId(Long.valueOf(0L));
/* 74 */     zTreeNode.setName("顶级");
/* 75 */     zTreeNode.setOpen(Boolean.valueOf(true));
/* 76 */     zTreeNode.setpId(Long.valueOf(0L));
/* 77 */     return zTreeNode;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\node\ZTreeNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */