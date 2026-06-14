/*     */ package com.pgdp.core.qr;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class QrImage
/*     */ {
/*     */   private String qrContent;
/*     */   private int qrWidth;
/*     */   private int qrHeight;
/*     */   private String qrIconFilePath;
/*     */   private int qrIconWidth;
/*     */   private int topWrodHeight;
/*     */   private int wordSize;
/*     */   private String wordContent;
/*     */   private String fileOutputPath;
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private String qrContent;
/*     */     private int qrWidth;
/*     */     private int qrHeight;
/*     */     private String qrIconFilePath;
/*     */     private int topWrodHeight;
/*     */     private int wordSize;
/*     */     private String wordContent;
/*     */     private String fileOutputPath;
/*     */     private int qrIconWidth;
/*     */     
/*     */     public Builder setQrContent(String qrContent) {
/*  71 */       this.qrContent = qrContent;
/*  72 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setQrWidth(int qrWidth) {
/*  76 */       this.qrWidth = qrWidth;
/*  77 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setQrHeight(int qrHeight) {
/*  81 */       this.qrHeight = qrHeight;
/*  82 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setQrIconFilePath(String qrIconFilePath) {
/*  86 */       this.qrIconFilePath = qrIconFilePath;
/*  87 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setTopWrodHeight(int topWrodHeight) {
/*  91 */       this.topWrodHeight = topWrodHeight;
/*  92 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setWordSize(int wordSize) {
/*  96 */       this.wordSize = wordSize;
/*  97 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setWordContent(String wordContent) {
/* 101 */       this.wordContent = wordContent;
/* 102 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setFileOutputPath(String fileOutputPath) {
/* 106 */       this.fileOutputPath = fileOutputPath;
/* 107 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setQrIconWidth(int qrIconWidth) {
/* 111 */       this.qrIconWidth = qrIconWidth;
/* 112 */       return this;
/*     */     }
/*     */     
/*     */     public QrImage build() {
/* 116 */       return new QrImage(this.qrContent, this.qrWidth, this.qrHeight, this.qrIconFilePath, this.qrIconWidth, 
/* 117 */           this.topWrodHeight, this.wordSize, this.wordContent, this.fileOutputPath);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public QrImage(String qrContent, int qrWidth, int qrHeight, String qrIconFilePath, int qrIconWidth, int topWrodHeight, int wordSize, String wordContent, String fileOutputPath) {
/* 124 */     this.qrContent = qrContent;
/* 125 */     this.qrWidth = qrWidth;
/* 126 */     this.qrHeight = qrHeight;
/* 127 */     this.qrIconFilePath = qrIconFilePath;
/* 128 */     this.qrIconWidth = qrIconWidth;
/* 129 */     this.topWrodHeight = topWrodHeight;
/* 130 */     this.wordSize = wordSize;
/* 131 */     this.wordContent = wordContent;
/* 132 */     this.fileOutputPath = fileOutputPath;
/*     */   }
/*     */   
/*     */   public String getQrContent() {
/* 136 */     return this.qrContent;
/*     */   }
/*     */   
/*     */   public int getQrWidth() {
/* 140 */     return this.qrWidth;
/*     */   }
/*     */   
/*     */   public int getQrHeight() {
/* 144 */     return this.qrHeight;
/*     */   }
/*     */   
/*     */   public String getQrIconFilePath() {
/* 148 */     return this.qrIconFilePath;
/*     */   }
/*     */   
/*     */   public int getTopWrodHeight() {
/* 152 */     return this.topWrodHeight;
/*     */   }
/*     */   
/*     */   public int getWordSize() {
/* 156 */     return this.wordSize;
/*     */   }
/*     */   
/*     */   public String getWordContent() {
/* 160 */     return this.wordContent;
/*     */   }
/*     */   
/*     */   public String getFileOutputPath() {
/* 164 */     return this.fileOutputPath;
/*     */   }
/*     */   
/*     */   public int getQrIconWidth() {
/* 168 */     return this.qrIconWidth;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\qr\QrImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */