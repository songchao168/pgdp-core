/*     */ package com.pgdp.core.util;
/*     */ 
/*     */ import java.sql.Timestamp;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.apache.commons.lang3.time.DateFormatUtils;
/*     */ import org.apache.commons.lang3.time.DateUtils;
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
/*     */ public class DateUtil
/*     */ {
/*     */   public static String getYear() {
/*  35 */     return formatDate(new Date(), "yyyy");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getYear(Date date) {
/*  42 */     return formatDate(date, "yyyy");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getDay() {
/*  49 */     return formatDate(new Date(), "yyyy-MM-dd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getDay(Date date) {
/*  56 */     return formatDate(date, "yyyy-MM-dd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getDays() {
/*  63 */     return formatDate(new Date(), "yyyyMMdd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getDays(Date date) {
/*  70 */     return formatDate(date, "yyyyMMdd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getTime() {
/*  77 */     return formatDate(new Date(), "yyyy-MM-dd HH:mm:ss");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMsTime() {
/*  84 */     return formatDate(new Date(), "yyyy-MM-dd HH:mm:ss.SSS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getAllTime() {
/*  91 */     return formatDate(new Date(), "yyyyMMddHHmmss");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getTime(Date date) {
/*  98 */     return formatDate(date, "yyyy-MM-dd HH:mm:ss");
/*     */   }
/*     */   
/*     */   public static String formatDate(Date date, String pattern) {
/* 102 */     String formatDate = null;
/* 103 */     if (StringUtils.isNotBlank(pattern)) {
/* 104 */       formatDate = DateFormatUtils.format(date, pattern);
/*     */     } else {
/* 106 */       formatDate = DateFormatUtils.format(date, "yyyy-MM-dd");
/*     */     } 
/* 108 */     return formatDate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareDate(String s, String e) {
/* 117 */     if (parseDate(s) == null || parseDate(e) == null) {
/* 118 */       return false;
/*     */     }
/* 120 */     return (parseDate(s).getTime() >= parseDate(e).getTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date parseDate(String date) {
/* 127 */     return parse(date, "yyyy-MM-dd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date parseTimeMinutes(String date) {
/* 134 */     return parse(date, "yyyy-MM-dd HH:mm");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date parseTime(String date) {
/* 141 */     return parse(date, "yyyy-MM-dd HH:mm:ss");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date parse(String date, String pattern) {
/*     */     try {
/* 149 */       return DateUtils.parseDate(date, new String[] { pattern });
/* 150 */     } catch (ParseException e) {
/* 151 */       e.printStackTrace();
/* 152 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String format(Date date, String pattern) {
/* 160 */     return DateFormatUtils.format(date, pattern);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Timestamp format(Date date) {
/* 167 */     return new Timestamp(date.getTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isValidDate(String s) {
/* 174 */     return (parse(s, "yyyy-MM-dd HH:mm:ss") != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isValidDate(String s, String pattern) {
/* 181 */     return (parse(s, pattern) != null);
/*     */   }
/*     */   
/*     */   public static int getDiffYear(String startTime, String endTime) {
/* 185 */     DateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
/*     */     try {
/* 187 */       int years = (int)((fmt.parse(endTime).getTime() - fmt.parse(
/* 188 */           startTime).getTime()) / 86400000L / 365L);
/* 189 */       return years;
/* 190 */     } catch (Exception e) {
/*     */       
/* 192 */       return 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long getDaySub(String beginDateStr, String endDateStr) {
/* 200 */     long day = 0L;
/* 201 */     SimpleDateFormat format = new SimpleDateFormat(
/* 202 */         "yyyy-MM-dd");
/* 203 */     Date beginDate = null;
/* 204 */     Date endDate = null;
/*     */     
/*     */     try {
/* 207 */       beginDate = format.parse(beginDateStr);
/* 208 */       endDate = format.parse(endDateStr);
/* 209 */     } catch (ParseException e) {
/* 210 */       e.printStackTrace();
/*     */     } 
/* 212 */     day = (endDate.getTime() - beginDate.getTime()) / 86400000L;
/*     */ 
/*     */     
/* 215 */     return day;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getAfterDayDate(String days) {
/* 222 */     int daysInt = Integer.parseInt(days);
/*     */     
/* 224 */     Calendar canlendar = Calendar.getInstance();
/* 225 */     canlendar.add(5, daysInt);
/* 226 */     Date date = canlendar.getTime();
/*     */     
/* 228 */     SimpleDateFormat sdfd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 229 */     String dateStr = sdfd.format(date);
/*     */     
/* 231 */     return dateStr;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getAfterDayWeek(String days) {
/* 238 */     int daysInt = Integer.parseInt(days);
/*     */     
/* 240 */     Calendar canlendar = Calendar.getInstance();
/* 241 */     canlendar.add(5, daysInt);
/* 242 */     Date date = canlendar.getTime();
/*     */     
/* 244 */     SimpleDateFormat sdf = new SimpleDateFormat("E");
/* 245 */     String dateStr = sdf.format(date);
/*     */     
/* 247 */     return dateStr;
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\cor\\util\DateUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */