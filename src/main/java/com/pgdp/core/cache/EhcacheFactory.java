/*    */ package com.pgdp.core.cache;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.sf.ehcache.Cache;
/*    */ import net.sf.ehcache.CacheManager;
/*    */ import net.sf.ehcache.Element;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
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
/*    */ public class EhcacheFactory
/*    */   extends BaseCacheFactory
/*    */ {
/*    */   private static CacheManager cacheManager;
/* 32 */   private static volatile Object locker = new Object();
/* 33 */   private static final Logger log = LoggerFactory.getLogger(EhcacheFactory.class);
/*    */   
/*    */   private static CacheManager getCacheManager() {
/* 36 */     if (cacheManager == null) {
/* 37 */       synchronized (EhcacheFactory.class) {
/* 38 */         if (cacheManager == null) {
/* 39 */           cacheManager = CacheManager.create();
/*    */         }
/*    */       } 
/*    */     }
/* 43 */     return cacheManager;
/*    */   }
/*    */   
/*    */   static Cache getOrAddCache(String cacheName) {
/* 47 */     CacheManager cacheManager = getCacheManager();
/* 48 */     Cache cache = cacheManager.getCache(cacheName);
/* 49 */     if (cache == null) {
/* 50 */       synchronized (locker) {
/* 51 */         cache = cacheManager.getCache(cacheName);
/* 52 */         if (cache == null) {
/* 53 */           log.warn("无法找到缓存 [" + cacheName + "]的配置, 使用默认配置.");
/* 54 */           cacheManager.addCacheIfAbsent(cacheName);
/* 55 */           cache = cacheManager.getCache(cacheName);
/* 56 */           log.debug("缓存 [" + cacheName + "] 启动.");
/*    */         } 
/*    */       } 
/*    */     }
/* 60 */     return cache;
/*    */   }
/*    */   
/*    */   public void put(String cacheName, Object key, Object value) {
/* 64 */     getOrAddCache(cacheName).put(new Element(key, value));
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> T get(String cacheName, Object key) {
/* 69 */     Element element = getOrAddCache(cacheName).get(key);
/* 70 */     return (element != null) ? (T)element.getObjectValue() : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public List getKeys(String cacheName) {
/* 75 */     return getOrAddCache(cacheName).getKeys();
/*    */   }
/*    */   
/*    */   public void remove(String cacheName, Object key) {
/* 79 */     getOrAddCache(cacheName).remove(key);
/*    */   }
/*    */   
/*    */   public void removeAll(String cacheName) {
/* 83 */     getOrAddCache(cacheName).removeAll();
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\cache\EhcacheFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */