/*     */ package com.pgdp.core.node;
/*     */ 
/*     */ import com.pgdp.core.constant.IsMenu;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class MenuNode
/*     */   implements Comparable
/*     */ {
/*     */   private Long id;
/*     */   private Long parentId;
/*     */   private String name;
/*     */   private Integer levels;
/*     */   private Integer ismenu;
/*     */   private Integer num;
/*     */   private String url;
/*     */   private String icon;
/*     */   private List<MenuNode> children;
/*  63 */   private List<MenuNode> linkedList = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MenuNode(Long id, Long parentId) {
/*  71 */     this.id = id;
/*  72 */     this.parentId = parentId;
/*     */   }
/*     */   
/*     */   public Integer getLevels() {
/*  76 */     return this.levels;
/*     */   }
/*     */   
/*     */   public void setLevels(Integer levels) {
/*  80 */     this.levels = levels;
/*     */   }
/*     */   
/*     */   public String getIcon() {
/*  84 */     return this.icon;
/*     */   }
/*     */   
/*     */   public void setIcon(String icon) {
/*  88 */     this.icon = icon;
/*     */   }
/*     */   
/*     */   public static MenuNode createRoot() {
/*  92 */     return new MenuNode(Long.valueOf(0L), Long.valueOf(-1L));
/*     */   }
/*     */   
/*     */   public Long getId() {
/*  96 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/* 100 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getParentId() {
/* 104 */     return this.parentId;
/*     */   }
/*     */   
/*     */   public void setParentId(Long parentId) {
/* 108 */     this.parentId = parentId;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 112 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 116 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getUrl() {
/* 120 */     return this.url;
/*     */   }
/*     */   
/*     */   public void setUrl(String url) {
/* 124 */     this.url = url;
/*     */   }
/*     */   
/*     */   public List<MenuNode> getChildren() {
/* 128 */     return this.children;
/*     */   }
/*     */   
/*     */   public void setChildren(List<MenuNode> children) {
/* 132 */     this.children = children;
/*     */   }
/*     */   
/*     */   public Integer getNum() {
/* 136 */     return this.num;
/*     */   }
/*     */   
/*     */   public void setNum(Integer num) {
/* 140 */     this.num = num;
/*     */   }
/*     */   
/*     */   public Integer getIsmenu() {
/* 144 */     return this.ismenu;
/*     */   }
/*     */   
/*     */   public void setIsmenu(Integer ismenu) {
/* 148 */     this.ismenu = ismenu;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 153 */     return "MenuNode{id=" + 
/* 154 */       this.id + 
/* 155 */       ", parentId=" + this.parentId + 
/* 156 */       ", name='" + this.name + '\'' + 
/* 157 */       ", levels=" + this.levels + 
/* 158 */       ", num=" + this.num + 
/* 159 */       ", url='" + this.url + '\'' + 
/* 160 */       ", icon='" + this.icon + '\'' + 
/* 161 */       ", children=" + this.children + 
/* 162 */       ", linkedList=" + this.linkedList + 
/* 163 */       '}';
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(Object o) {
/* 174 */     MenuNode menuNode = (MenuNode)o;
/* 175 */     Integer num = menuNode.getNum();
/* 176 */     Integer levels = menuNode.getLevels();
/* 177 */     if (num == null) {
/* 178 */       num = Integer.valueOf(0);
/*     */     }
/* 180 */     if (levels == null) {
/* 181 */       levels = Integer.valueOf(0);
/*     */     }
/* 183 */     if (this.levels.compareTo(levels) == 0) {
/* 184 */       return this.num.compareTo(num);
/*     */     }
/* 186 */     return this.levels.compareTo(levels);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<MenuNode> buildTitle(List<MenuNode> nodes) {
/* 195 */     if (nodes.size() <= 0) {
/* 196 */       return nodes;
/*     */     }
/*     */     
/* 199 */     nodes.removeIf(node -> (node.getIsmenu().intValue() != IsMenu.YES.getCode()));
/*     */     
/* 201 */     Collections.sort(nodes);
/* 202 */     return mergeList(nodes, ((MenuNode)nodes.get(nodes.size() - 1)).getLevels().intValue(), null);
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
/*     */   private static List<MenuNode> mergeList(List<MenuNode> menuList, int rank, Map<Long, List<MenuNode>> listMap) {
/* 216 */     Map<Long, List<MenuNode>> currentMap = new HashMap<>();
/*     */     
/*     */     int n;
/* 219 */     for (n = menuList.size() - 1; n >= 0 && ((MenuNode)menuList.get(n)).getLevels().intValue() == rank; n--) {
/*     */       
/* 221 */       if (listMap != null && listMap.get(((MenuNode)menuList.get(n)).getId()) != null) {
/* 222 */         ((MenuNode)menuList.get(n)).setChildren(listMap.get(((MenuNode)menuList.get(n)).getId()));
/*     */       }
/* 224 */       if (((MenuNode)menuList.get(n)).getParentId() != null && ((MenuNode)menuList.get(n)).getParentId().longValue() != 0L) {
/*     */         
/* 226 */         currentMap.computeIfAbsent(((MenuNode)menuList.get(n)).getParentId(), k -> new LinkedList());
/*     */         
/* 228 */         ((List<MenuNode>)currentMap.get(((MenuNode)menuList.get(n)).getParentId())).add(0, menuList.get(n));
/*     */       } 
/*     */     } 
/* 231 */     if (n < 0) {
/* 232 */       return menuList;
/*     */     }
/* 234 */     return mergeList(menuList.subList(0, n + 1), ((MenuNode)menuList.get(n)).getLevels().intValue(), currentMap);
/*     */   }
/*     */   
/*     */   public MenuNode() {}
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\node\MenuNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */