/*    */ package com.pgdp.core.util;
/*    */ 
/*    */ import com.pgdp.core.exception.GunsException;
/*    */ import com.pgdp.core.exception.GunsExceptionEnum;
/*    */ import java.io.File;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.channels.FileChannel;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ 
/*    */ 
/*    */ public class FileUtil
/*    */ {
/* 16 */   private static Logger log = LoggerFactory.getLogger(FileUtil.class);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static byte[] toByteArray(String filename) {
/* 23 */     File f = new File(filename);
/* 24 */     if (!f.exists()) {
/* 25 */       log.error("文件未找到！" + filename);
/* 26 */       throw new GunsException(GunsExceptionEnum.FILE_NOT_FOUND);
/*    */     } 
/* 28 */     FileChannel channel = null;
/* 29 */     FileInputStream fs = null;
/*    */     try {
/* 31 */       fs = new FileInputStream(f);
/* 32 */       channel = fs.getChannel();
/* 33 */       ByteBuffer byteBuffer = ByteBuffer.allocate((int)channel.size()); do {  }
/* 34 */       while (channel.read(byteBuffer) > 0);
/*    */ 
/*    */ 
/*    */       
/* 38 */       return byteBuffer.array();
/* 39 */     } catch (IOException e) {
/* 40 */       throw new GunsException(GunsExceptionEnum.FILE_READING_ERROR);
/*    */     } finally {
/*    */       try {
/* 43 */         channel.close();
/* 44 */       } catch (IOException e) {
/* 45 */         throw new GunsException(GunsExceptionEnum.FILE_READING_ERROR);
/*    */       } 
/*    */       try {
/* 48 */         fs.close();
/* 49 */       } catch (IOException e) {
/* 50 */         throw new GunsException(GunsExceptionEnum.FILE_READING_ERROR);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean deleteDir(File dir) {
/* 62 */     if (dir.isDirectory()) {
/* 63 */       String[] children = dir.list();
/* 64 */       for (int i = 0; i < children.length; i++) {
/* 65 */         boolean success = deleteDir(new File(dir, children[i]));
/* 66 */         if (!success) {
/* 67 */           return false;
/*    */         }
/*    */       } 
/*    */     } 
/* 71 */     return dir.delete();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\FileUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */