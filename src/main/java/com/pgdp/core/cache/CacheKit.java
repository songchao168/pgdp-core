/*    */ package com.pgdp.core.cache;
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
/*    */ public class CacheKit
/*    */ {
/* 26 */   private static ICache defaultCacheFactory = new EhcacheFactory();
/*    */   
/*    */   public static void put(String cacheName, Object key, Object value) {
/* 29 */     defaultCacheFactory.put(cacheName, key, value);
/*    */   }
/*    */   
/*    */   public static <T> T get(String cacheName, Object key) {
/* 33 */     return defaultCacheFactory.get(cacheName, key);
/*    */   }
/*    */ 
/*    */   
/*    */   public static List getKeys(String cacheName) {
/* 38 */     return defaultCacheFactory.getKeys(cacheName);
/*    */   }
/*    */   
/*    */   public static void remove(String cacheName, Object key) {
/* 42 */     defaultCacheFactory.remove(cacheName, key);
/*    */   }
/*    */   
/*    */   public static void removeAll(String cacheName) {
/* 46 */     defaultCacheFactory.removeAll(cacheName);
/*    */   }
/*    */   
/*    */   public static <T> T get(String cacheName, Object key, ILoader iLoader) {
/* 50 */     return defaultCacheFactory.get(cacheName, key, iLoader);
/*    */   }
/*    */   
/*    */   public static <T> T get(String cacheName, Object key, Class<? extends ILoader> iLoaderClass) {
/* 54 */     return defaultCacheFactory.get(cacheName, key, iLoaderClass);
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\cache\CacheKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */