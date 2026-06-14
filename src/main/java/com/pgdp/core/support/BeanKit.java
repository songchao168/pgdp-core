/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import com.pgdp.core.support.exception.ToolBoxException;
/*     */ import com.pgdp.core.util.Convert;
/*     */ import jakarta.servlet.ServletRequest;
/*     */ import java.beans.IntrospectionException;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.beans.PropertyEditor;
/*     */ import java.beans.PropertyEditorManager;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BeanKit
/*     */ {
/*     */   public static boolean isBean(Class<?> clazz) {
/*  27 */     if (ClassKit.isNormalClass(clazz)) {
/*  28 */       Method[] methods = clazz.getMethods(); byte b; int i; Method[] arrayOfMethod1;
/*  29 */       for (i = (arrayOfMethod1 = methods).length, b = 0; b < i; ) { Method method = arrayOfMethod1[b];
/*  30 */         if ((method.getParameterTypes()).length == 1 && method.getName().startsWith("set"))
/*     */         {
/*  32 */           return true; } 
/*     */         b++; }
/*     */     
/*     */     } 
/*  36 */     return false;
/*     */   }
/*     */   
/*     */   public static PropertyEditor findEditor(Class<?> type) {
/*  40 */     return PropertyEditorManager.findEditor(type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PropertyDescriptor[] getPropertyDescriptors(Class<?> clazz) throws IntrospectionException {
/*  51 */     return Introspector.getBeanInfo(clazz).getPropertyDescriptors();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<String, PropertyDescriptor> getFieldNamePropertyDescriptorMap(Class<?> clazz) throws IntrospectionException {
/*  62 */     PropertyDescriptor[] propertyDescriptors = getPropertyDescriptors(clazz);
/*  63 */     Map<String, PropertyDescriptor> map = new HashMap<>(); byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/*  64 */     for (i = (arrayOfPropertyDescriptor1 = propertyDescriptors).length, b = 0; b < i; ) { PropertyDescriptor propertyDescriptor = arrayOfPropertyDescriptor1[b];
/*  65 */       map.put(propertyDescriptor.getName(), propertyDescriptor); b++; }
/*     */     
/*  67 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PropertyDescriptor getPropertyDescriptor(Class<?> clazz, String fieldName) throws IntrospectionException {
/*  79 */     PropertyDescriptor[] propertyDescriptors = getPropertyDescriptors(clazz); byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/*  80 */     for (i = (arrayOfPropertyDescriptor1 = propertyDescriptors).length, b = 0; b < i; ) { PropertyDescriptor propertyDescriptor = arrayOfPropertyDescriptor1[b];
/*  81 */       if (ObjectKit.equals(fieldName, propertyDescriptor.getName()))
/*  82 */         return propertyDescriptor; 
/*     */       b++; }
/*     */     
/*  85 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T mapToBean(Map<?, ?> map, Class<T> beanClass) {
/*  96 */     return fillBeanWithMap(map, ClassKit.newInstance(beanClass));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T mapToBeanIgnoreCase(Map<?, ?> map, Class<T> beanClass) {
/* 108 */     return fillBeanWithMapIgnoreCase(map, ClassKit.newInstance(beanClass));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T fillBeanWithMap(final Map<?, ?> map, T bean) {
/* 119 */     return fillBean(bean, new ValueProvider()
/*     */         {
/*     */           public Object value(String name) {
/* 122 */             return map.get(name);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T fillBeanWithMap(Map<?, ?> map, T bean, boolean isToCamelCase) {
/* 136 */     if (isToCamelCase) {
/* 137 */       Map<Object, Object> map2 = new HashMap<>();
/* 138 */       for (Map.Entry<?, ?> entry : map.entrySet()) {
/* 139 */         Object key = entry.getKey();
/* 140 */         if (key != null && key instanceof String) {
/* 141 */           String keyStr = (String)key;
/* 142 */           map2.put(StrKit.toCamelCase(keyStr), entry.getValue()); continue;
/*     */         } 
/* 144 */         map2.put(key, entry.getValue());
/*     */       } 
/*     */       
/* 147 */       return fillBeanWithMap(map2, bean);
/*     */     } 
/*     */     
/* 150 */     return fillBeanWithMap(map, bean);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T fillBeanWithMapIgnoreCase(Map<?, ?> map, T bean) {
/* 161 */     final Map<Object, Object> map2 = new HashMap<>();
/* 162 */     for (Map.Entry<?, ?> entry : map.entrySet()) {
/* 163 */       Object key = entry.getKey();
/* 164 */       if (key instanceof String) {
/* 165 */         String keyStr = (String)key;
/* 166 */         map2.put(keyStr.toLowerCase(), entry.getValue()); continue;
/*     */       } 
/* 168 */       map2.put(key, entry.getValue());
/*     */     } 
/*     */ 
/*     */     
/* 172 */     return fillBean(bean, new ValueProvider()
/*     */         {
/*     */           public Object value(String name) {
/* 175 */             return map2.get(name.toLowerCase());
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T requestParamToBean(ServletRequest request, Class<T> beanClass) {
/* 188 */     return fillBeanWithRequestParam(request, ClassKit.newInstance(beanClass));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T fillBeanWithRequestParam(final ServletRequest request, T bean) {
/* 199 */     final String beanName = StrKit.lowerFirst(bean.getClass().getSimpleName());
/* 200 */     return fillBean(bean, new ValueProvider()
/*     */         {
/*     */           public Object value(String name) {
/* 203 */             String value = request.getParameter(name);
/* 204 */             if (StrKit.isEmpty(value)) {
/*     */               
/* 206 */               value = request.getParameter(String.valueOf(beanName) + "." + name);
/* 207 */               if (StrKit.isEmpty(value))
/*     */               {
/* 209 */                 value = null;
/*     */               }
/*     */             } 
/* 212 */             return value;
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T toBean(Class<T> beanClass, ValueProvider valueProvider) {
/* 226 */     return fillBean(ClassKit.newInstance(beanClass), valueProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T fillBean(T bean, ValueProvider valueProvider) {
/* 238 */     if (valueProvider == null) {
/* 239 */       return bean;
/*     */     }
/*     */     
/* 242 */     Class<?> beanClass = bean.getClass();
/*     */     try {
/* 244 */       PropertyDescriptor[] propertyDescriptors = getPropertyDescriptors(beanClass); byte b;
/*     */       int i;
/*     */       PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 247 */       for (i = (arrayOfPropertyDescriptor1 = propertyDescriptors).length, b = 0; b < i; ) { PropertyDescriptor property = arrayOfPropertyDescriptor1[b];
/* 248 */         String propertyName = property.getName();
/* 249 */         Object value = valueProvider.value(propertyName);
/* 250 */         if (value != null)
/*     */           
/*     */           try {
/*     */             
/* 254 */             property.getWriteMethod().invoke(bean, new Object[] { Convert.parse(property.getPropertyType(), value) });
/* 255 */           } catch (Exception e) {
/* 256 */             e.printStackTrace();
/*     */           }   b++; }
/*     */     
/* 259 */     } catch (Exception e) {
/* 260 */       throw new ToolBoxException(e);
/*     */     } 
/* 262 */     return bean;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Map<String, Object> beanToMap(T bean) {
/* 272 */     return beanToMap(bean, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> List<Map<String, Object>> listToMapList(List<T> bean) {
/* 282 */     ArrayList<Map<String, Object>> maps = new ArrayList<>();
/* 283 */     for (T t : bean) {
/* 284 */       maps.add(beanToMap(bean, false));
/*     */     }
/* 286 */     return maps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Map<String, Object> beanToMap(T bean, boolean isToUnderlineCase) {
/* 298 */     if (bean == null) {
/* 299 */       return null;
/*     */     }
/* 301 */     Map<String, Object> map = new HashMap<>();
/*     */     try {
/* 303 */       PropertyDescriptor[] propertyDescriptors = getPropertyDescriptors(bean.getClass()); byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 304 */       for (i = (arrayOfPropertyDescriptor1 = propertyDescriptors).length, b = 0; b < i; ) { PropertyDescriptor property = arrayOfPropertyDescriptor1[b];
/* 305 */         String key = property.getName();
/*     */         
/* 307 */         if (!key.equals("class")) {
/*     */           
/* 309 */           Method getter = property.getReadMethod();
/* 310 */           Object value = getter.invoke(bean, new Object[0]);
/* 311 */           if (value != null)
/* 312 */             map.put(isToUnderlineCase ? StrKit.toUnderlineCase(key) : key, value); 
/*     */         } 
/*     */         b++; }
/*     */     
/* 316 */     } catch (Exception e) {
/* 317 */       throw new ToolBoxException(e);
/*     */     } 
/* 319 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyProperties(Object source, Object target) {
/* 329 */     copyProperties(source, target, CopyOptions.create());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyProperties(Object source, Object target, String... ignoreProperties) {
/* 341 */     copyProperties(source, target, CopyOptions.create().setIgnoreProperties(ignoreProperties));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyProperties(Object source, Object target, CopyOptions copyOptions) {
/*     */     Map<String, PropertyDescriptor> sourcePdMap;
/* 353 */     if (copyOptions == null) {
/* 354 */       copyOptions = new CopyOptions();
/*     */     }
/*     */     
/* 357 */     Class<?> actualEditable = target.getClass();
/* 358 */     if (copyOptions.editable != null) {
/*     */       
/* 360 */       if (!copyOptions.editable.isInstance(target)) {
/* 361 */         throw new IllegalArgumentException(StrKit.format("Target class [{}] not assignable to Editable class [{}]", new Object[] { target.getClass().getName(), copyOptions.editable.getName() }));
/*     */       }
/* 363 */       actualEditable = copyOptions.editable;
/*     */     } 
/* 365 */     PropertyDescriptor[] targetPds = null;
/*     */     
/*     */     try {
/* 368 */       sourcePdMap = getFieldNamePropertyDescriptorMap(source.getClass());
/* 369 */       targetPds = getPropertyDescriptors(actualEditable);
/* 370 */     } catch (IntrospectionException e) {
/* 371 */       throw new ToolBoxException(e);
/*     */     } 
/*     */     
/* 374 */     HashSet<String> ignoreSet = (copyOptions.ignoreProperties != null) ? CollectionKit.<String>newHashSet(copyOptions.ignoreProperties) : null; byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 375 */     for (i = (arrayOfPropertyDescriptor1 = targetPds).length, b = 0; b < i; ) { PropertyDescriptor targetPd = arrayOfPropertyDescriptor1[b];
/* 376 */       Method writeMethod = targetPd.getWriteMethod();
/* 377 */       if (writeMethod != null && (ignoreSet == null || !ignoreSet.contains(targetPd.getName()))) {
/* 378 */         PropertyDescriptor sourcePd = sourcePdMap.get(targetPd.getName());
/* 379 */         if (sourcePd != null) {
/* 380 */           Method readMethod = sourcePd.getReadMethod();
/*     */           
/* 382 */           if (readMethod != null && ClassKit.isAssignable(writeMethod.getParameterTypes()[0], readMethod.getReturnType())) {
/*     */             try {
/* 384 */               Object value = ClassKit.setAccessible(readMethod).invoke(source, new Object[0]);
/* 385 */               if (value != null || !copyOptions.isIgnoreNullValue) {
/* 386 */                 ClassKit.setAccessible(writeMethod).invoke(target, new Object[] { value });
/*     */               }
/* 388 */             } catch (Throwable ex) {
/* 389 */               throw new ToolBoxException(ex, "Copy property [{}] to [{}] error: {}", new Object[] { sourcePd.getName(), targetPd.getName(), ex.getMessage() });
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */       b++; }
/*     */   
/*     */   }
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
/*     */   public static class CopyOptions
/*     */   {
/*     */     private Class<?> editable;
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
/*     */     private boolean isIgnoreNullValue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private String[] ignoreProperties;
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
/*     */     public static CopyOptions create() {
/* 443 */       return new CopyOptions();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static CopyOptions create(Class<?> editable, boolean isIgnoreNullValue, String... ignoreProperties) {
/* 455 */       return new CopyOptions(editable, isIgnoreNullValue, ignoreProperties);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CopyOptions() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CopyOptions(Class<?> editable, boolean isIgnoreNullValue, String... ignoreProperties) {
/* 472 */       this.editable = editable;
/* 473 */       this.isIgnoreNullValue = isIgnoreNullValue;
/* 474 */       this.ignoreProperties = ignoreProperties;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CopyOptions setEditable(Class<?> editable) {
/* 484 */       this.editable = editable;
/* 485 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CopyOptions setIgnoreNullValue(boolean isIgnoreNullVall) {
/* 495 */       this.isIgnoreNullValue = isIgnoreNullVall;
/* 496 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CopyOptions setIgnoreProperties(String... ignoreProperties) {
/* 506 */       this.ignoreProperties = ignoreProperties;
/* 507 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface ValueProvider {
/*     */     Object value(String param1String);
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\BeanKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */