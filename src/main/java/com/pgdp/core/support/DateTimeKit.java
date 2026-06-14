/*     */ package com.pgdp.core.support;
/*     */ 
/*     */ import com.pgdp.core.support.exception.ToolBoxException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Locale;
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
/*     */ public class DateTimeKit
/*     */ {
/*     */   public static final long MS = 1L;
/*     */   public static final long SECOND_MS = 1000L;
/*     */   public static final long MINUTE_MS = 60000L;
/*     */   public static final long HOUR_MS = 3600000L;
/*     */   public static final long DAY_MS = 86400000L;
/*     */   public static final String NORM_DATE_PATTERN = "yyyy-MM-dd";
/*     */   public static final String NORM_TIME_PATTERN = "HH:mm:ss";
/*     */   public static final String NORM_DATETIME_MINUTE_PATTERN = "yyyy-MM-dd HH:mm";
/*     */   public static final String NORM_DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
/*     */   public static final String NORM_DATETIME_MS_PATTERN = "yyyy-MM-dd HH:mm:ss.SSS";
/*     */   public static final String HTTP_DATETIME_PATTERN = "EEE, dd MMM yyyy HH:mm:ss z";
/*     */   
/*  43 */   private static ThreadLocal<SimpleDateFormat> NORM_DATE_FORMAT = new ThreadLocal<SimpleDateFormat>() {
/*     */       protected synchronized SimpleDateFormat initialValue() {
/*  45 */         return new SimpleDateFormat("yyyy-MM-dd");
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  50 */   private static ThreadLocal<SimpleDateFormat> NORM_TIME_FORMAT = new ThreadLocal<SimpleDateFormat>() {
/*     */       protected synchronized SimpleDateFormat initialValue() {
/*  52 */         return new SimpleDateFormat("HH:mm:ss");
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  57 */   private static ThreadLocal<SimpleDateFormat> NORM_DATETIME_FORMAT = new ThreadLocal<SimpleDateFormat>() {
/*     */       protected synchronized SimpleDateFormat initialValue() {
/*  59 */         return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  64 */   private static ThreadLocal<SimpleDateFormat> HTTP_DATETIME_FORMAT = new ThreadLocal<SimpleDateFormat>() {
/*     */       protected synchronized SimpleDateFormat initialValue() {
/*  66 */         return new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String now() {
/*  76 */     return formatDateTime(new DateTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long current(boolean isNano) {
/*  86 */     return isNano ? System.nanoTime() : System.currentTimeMillis();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String today() {
/*  95 */     return formatDate(new DateTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int thisMonth() {
/* 102 */     return month(date());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int thisYear() {
/* 109 */     return year(date());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime date() {
/* 116 */     return new DateTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime date(long date) {
/* 126 */     return new DateTime(date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Calendar toCalendar(Date date) {
/* 136 */     Calendar cal = Calendar.getInstance();
/* 137 */     cal.setTime(date);
/* 138 */     return cal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int month(Date date) {
/* 148 */     return toCalendar(date).get(2) + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int year(Date date) {
/* 158 */     return toCalendar(date).get(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int season(Date date) {
/* 168 */     return toCalendar(date).get(2) / 3 + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String yearAndSeason(Date date) {
/* 179 */     return yearAndSeason(toCalendar(date));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static LinkedHashSet<String> yearAndSeasons(Date startDate, Date endDate) {
/* 190 */     LinkedHashSet<String> seasons = new LinkedHashSet<>();
/* 191 */     if (startDate == null || endDate == null) {
/* 192 */       return seasons;
/*     */     }
/*     */     
/* 195 */     Calendar cal = Calendar.getInstance();
/* 196 */     cal.setTime(startDate);
/*     */     
/*     */     while (true) {
/* 199 */       if (startDate.after(endDate)) {
/* 200 */         startDate = endDate;
/*     */       }
/*     */       
/* 203 */       seasons.add(yearAndSeason(cal));
/*     */       
/* 205 */       if (startDate.equals(endDate)) {
/*     */         break;
/*     */       }
/*     */       
/* 209 */       cal.add(2, 3);
/* 210 */       startDate = cal.getTime();
/*     */     } 
/*     */     
/* 213 */     return seasons;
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
/*     */   public static String format(Date date, String format) {
/* 225 */     return (new SimpleDateFormat(format)).format(date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String formatDateTime(Date date) {
/* 235 */     if (date == null) {
/* 236 */       return null;
/*     */     }
/* 238 */     return ((SimpleDateFormat)NORM_DATETIME_FORMAT.get()).format(date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String formatDate(Date date) {
/* 248 */     if (date == null) {
/* 249 */       return null;
/*     */     }
/* 251 */     return ((SimpleDateFormat)NORM_DATE_FORMAT.get()).format(date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String formatHttpDate(Date date) {
/* 261 */     if (date == null) {
/* 262 */       return null;
/*     */     }
/* 264 */     return ((SimpleDateFormat)HTTP_DATETIME_FORMAT.get()).format(date);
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
/*     */   public static DateTime parse(String dateStr, SimpleDateFormat simpleDateFormat) {
/*     */     try {
/* 279 */       return new DateTime(simpleDateFormat.parse(dateStr));
/* 280 */     } catch (Exception e) {
/* 281 */       throw new ToolBoxException(StrKit.format("Parse [{}] with format [{}] error!", new Object[] { dateStr, simpleDateFormat.toPattern() }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime parse(String dateString, String format) {
/* 293 */     return parse(dateString, new SimpleDateFormat(format));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime parseDateTime(String dateString) {
/* 303 */     return parse(dateString, NORM_DATETIME_FORMAT.get());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime parseDate(String dateString) {
/* 313 */     return parse(dateString, NORM_DATE_FORMAT.get());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime parseTime(String timeString) {
/* 323 */     return parse(timeString, NORM_TIME_FORMAT.get());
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
/*     */   public static DateTime parse(String dateStr) {
/* 337 */     if (dateStr == null) {
/* 338 */       return null;
/*     */     }
/* 340 */     dateStr = dateStr.trim();
/* 341 */     int length = dateStr.length();
/*     */     try {
/* 343 */       if (length == "yyyy-MM-dd HH:mm:ss".length())
/* 344 */         return parseDateTime(dateStr); 
/* 345 */       if (length == "yyyy-MM-dd".length())
/* 346 */         return parseDate(dateStr); 
/* 347 */       if (length == "HH:mm:ss".length())
/* 348 */         return parseTime(dateStr); 
/* 349 */       if (length == "yyyy-MM-dd HH:mm".length())
/* 350 */         return parse(dateStr, "yyyy-MM-dd HH:mm"); 
/* 351 */       if (length >= "yyyy-MM-dd HH:mm:ss.SSS".length() - 2) {
/* 352 */         return parse(dateStr, "yyyy-MM-dd HH:mm:ss.SSS");
/*     */       }
/* 354 */     } catch (Exception e) {
/* 355 */       throw new ToolBoxException(StrKit.format("Parse [{}] with format normal error!", new Object[] { dateStr }));
/*     */     } 
/*     */ 
/*     */     
/* 359 */     throw new ToolBoxException(StrKit.format(" [{}] format is not fit for date pattern!", new Object[] { dateStr }));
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
/*     */   public static DateTime getBeginTimeOfDay(Date date) {
/* 371 */     Calendar calendar = Calendar.getInstance();
/* 372 */     calendar.setTime(date);
/* 373 */     calendar.set(11, 0);
/* 374 */     calendar.set(12, 0);
/* 375 */     calendar.set(13, 0);
/* 376 */     calendar.set(14, 0);
/* 377 */     return new DateTime(calendar.getTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime getEndTimeOfDay(Date date) {
/* 387 */     Calendar calendar = Calendar.getInstance();
/* 388 */     calendar.setTime(date);
/* 389 */     calendar.set(11, 23);
/* 390 */     calendar.set(12, 59);
/* 391 */     calendar.set(13, 59);
/* 392 */     calendar.set(14, 999);
/* 393 */     return new DateTime(calendar.getTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime yesterday() {
/* 402 */     return offsiteDay(new DateTime(), -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime lastWeek() {
/* 411 */     return offsiteWeek(new DateTime(), -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime lastMouth() {
/* 420 */     return offsiteMonth(new DateTime(), -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime offsiteDay(Date date, int offsite) {
/* 431 */     return offsiteDate(date, 6, offsite);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime offsiteWeek(Date date, int offsite) {
/* 442 */     return offsiteDate(date, 3, offsite);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DateTime offsiteMonth(Date date, int offsite) {
/* 453 */     return offsiteDate(date, 2, offsite);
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
/*     */   public static DateTime offsiteDate(Date date, int calendarField, int offsite) {
/* 465 */     Calendar cal = Calendar.getInstance();
/* 466 */     cal.setTime(date);
/* 467 */     cal.add(calendarField, offsite);
/* 468 */     return new DateTime(cal.getTime());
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
/*     */   public static long diff(Date subtrahend, Date minuend, long diffField) {
/* 482 */     long diff = minuend.getTime() - subtrahend.getTime();
/* 483 */     return diff / diffField;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long spendNt(long preTime) {
/* 493 */     return System.nanoTime() - preTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long spendMs(long preTime) {
/* 503 */     return System.currentTimeMillis() - preTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toIntSecond(Date date) {
/* 513 */     return Integer.parseInt(format(date, "yyMMddHHmm"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int weekCount(Date start, Date end) {
/* 524 */     Calendar startCalendar = Calendar.getInstance();
/* 525 */     startCalendar.setTime(start);
/* 526 */     Calendar endCalendar = Calendar.getInstance();
/* 527 */     endCalendar.setTime(end);
/*     */     
/* 529 */     int startWeekofYear = startCalendar.get(3);
/* 530 */     int endWeekofYear = endCalendar.get(3);
/*     */     
/* 532 */     int count = endWeekofYear - startWeekofYear + 1;
/*     */     
/* 534 */     if (1 != startCalendar.get(7)) {
/* 535 */       count--;
/*     */     }
/*     */     
/* 538 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Timer timer() {
/* 548 */     return new Timer();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ageOfNow(String birthDay) {
/* 559 */     return ageOfNow(parse(birthDay));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ageOfNow(Date birthDay) {
/* 569 */     return age(birthDay, date());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int age(Date birthDay, Date dateToCompare) {
/* 580 */     Calendar cal = Calendar.getInstance();
/* 581 */     cal.setTime(dateToCompare);
/*     */     
/* 583 */     if (cal.before(birthDay)) {
/* 584 */       throw new IllegalArgumentException(StrKit.format("Birthday is after date {}!", new Object[] { formatDate(dateToCompare) }));
/*     */     }
/*     */     
/* 587 */     int year = cal.get(1);
/* 588 */     int month = cal.get(2);
/* 589 */     int dayOfMonth = cal.get(5);
/*     */     
/* 591 */     cal.setTime(birthDay);
/* 592 */     int age = year - cal.get(1);
/*     */     
/* 594 */     int monthBirth = cal.get(2);
/* 595 */     if (month == monthBirth) {
/* 596 */       int dayOfMonthBirth = cal.get(5);
/* 597 */       if (dayOfMonth < dayOfMonthBirth)
/*     */       {
/* 599 */         age--;
/*     */       }
/* 601 */     } else if (month < monthBirth) {
/*     */       
/* 603 */       age--;
/*     */     } 
/*     */     
/* 606 */     return age;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Timer
/*     */   {
/*     */     private long time;
/*     */ 
/*     */     
/*     */     private boolean isNano;
/*     */ 
/*     */ 
/*     */     
/*     */     public Timer() {
/* 621 */       this(false);
/*     */     }
/*     */     
/*     */     public Timer(boolean isNano) {
/* 625 */       this.isNano = isNano;
/* 626 */       start();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long start() {
/* 633 */       this.time = DateTimeKit.current(this.isNano);
/* 634 */       return this.time;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long durationRestart() {
/* 641 */       long now = DateTimeKit.current(this.isNano);
/* 642 */       long d = now - this.time;
/* 643 */       this.time = now;
/* 644 */       return d;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long duration() {
/* 651 */       return DateTimeKit.current(this.isNano) - this.time;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String yearAndSeason(Calendar cal) {
/* 663 */     return cal.get(1) + " " + (cal.get(2) / 3 + 1);
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\support\DateTimeKit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */