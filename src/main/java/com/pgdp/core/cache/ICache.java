package com.pgdp.core.cache;

import java.util.List;

public interface ICache {
  void put(String paramString, Object paramObject1, Object paramObject2);
  
  <T> T get(String paramString, Object paramObject);
  
  List getKeys(String paramString);
  
  void remove(String paramString, Object paramObject);
  
  void removeAll(String paramString);
  
  <T> T get(String paramString, Object paramObject, ILoader paramILoader);
  
  <T> T get(String paramString, Object paramObject, Class<? extends ILoader> paramClass);
}


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\cache\ICache.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */