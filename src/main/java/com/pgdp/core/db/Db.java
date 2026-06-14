/*     */ package com.pgdp.core.db;
/*     */ 
/*     */ import com.baomidou.mybatisplus.core.mapper.BaseMapper;
/*     */ import com.pgdp.core.util.SpringContextHolder;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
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
/*     */ public class Db<T>
/*     */ {
/*     */   private Class<T> clazz;
/*     */   private BaseMapper<?> baseMapper;
/*     */   
/*     */   private Db(Class<T> clazz) {
/*  41 */     this.clazz = clazz;
/*  42 */     this.baseMapper = (BaseMapper)SpringContextHolder.getBean(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Db<T> create(Class<T> clazz) {
/*  53 */     return new Db<>(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BaseMapper<?> getMapper() {
/*  64 */     return this.baseMapper;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T getMapper(Class<T> clazz) {
/*  75 */     return (T)SpringContextHolder.getBean(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <E> E selectOneByCon(String condition, Object value) {
/*  84 */     List<?> results = selectOneByConList(condition, value);
/*  85 */     if (results != null && results.size() > 0) {
/*  86 */       return (E)results.get(0);
/*     */     }
/*  88 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <E> List<E> selectOneByConList(String condition, Object value) {
/*  98 */     HashMap<String, Object> conditionMap = new HashMap<>();
/*  99 */     conditionMap.put(condition, value);
/*     */     
/* 101 */     List<E> results = (List<E>) this.baseMapper.selectByMap(conditionMap);
/* 102 */     if (results == null || results.size() == 0) {
/* 103 */       return null;
/*     */     }
/* 105 */     return results;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\db\Db.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */