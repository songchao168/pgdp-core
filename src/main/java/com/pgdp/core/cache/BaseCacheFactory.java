/*    */ package com.pgdp.core.cache;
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
/*    */ public abstract class BaseCacheFactory
/*    */   implements ICache
/*    */ {
/*    */   public <T> T get(String cacheName, Object key, ILoader iLoader) {
/* 26 */     Object data = get(cacheName, key);
/* 27 */     if (data == null) {
/* 28 */       data = iLoader.load();
/* 29 */       put(cacheName, key, data);
/*    */     } 
/* 31 */     return (T)data;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> T get(String cacheName, Object key, Class<? extends ILoader> iLoaderClass) {
/* 36 */     Object data = get(cacheName, key);
/* 37 */     if (data == null) {
/*    */       try {
/* 39 */         ILoader dataLoader = iLoaderClass.newInstance();
/* 40 */         data = dataLoader.load();
/* 41 */         put(cacheName, key, data);
/* 42 */       } catch (Exception e) {
/* 43 */         throw new RuntimeException(e);
/*    */       } 
/*    */     }
/* 46 */     return (T)data;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\cache\BaseCacheFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */