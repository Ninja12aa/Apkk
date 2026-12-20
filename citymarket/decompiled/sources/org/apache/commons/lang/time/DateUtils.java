package org.apache.commons.lang.time;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.lang.StringUtils;

/* loaded from: classes3.dex */
public class DateUtils {
    public static final int MILLIS_IN_DAY = 86400000;
    public static final int MILLIS_IN_HOUR = 3600000;
    public static final int MILLIS_IN_MINUTE = 60000;
    public static final int MILLIS_IN_SECOND = 1000;
    public static final long MILLIS_PER_DAY = 86400000;
    public static final long MILLIS_PER_HOUR = 3600000;
    public static final long MILLIS_PER_MINUTE = 60000;
    public static final long MILLIS_PER_SECOND = 1000;
    private static final int MODIFY_CEILING = 2;
    private static final int MODIFY_ROUND = 1;
    private static final int MODIFY_TRUNCATE = 0;
    public static final int RANGE_MONTH_MONDAY = 6;
    public static final int RANGE_MONTH_SUNDAY = 5;
    public static final int RANGE_WEEK_CENTER = 4;
    public static final int RANGE_WEEK_MONDAY = 2;
    public static final int RANGE_WEEK_RELATIVE = 3;
    public static final int RANGE_WEEK_SUNDAY = 1;
    public static final int SEMI_MONTH = 1001;
    public static final TimeZone UTC_TIME_ZONE = TimeZone.getTimeZone("GMT");
    private static final int[][] fields = {new int[]{14}, new int[]{13}, new int[]{12}, new int[]{11, 10}, new int[]{5, 5, 9}, new int[]{2, 1001}, new int[]{1}, new int[]{0}};

    static class DateIterator implements Iterator {
        private final Calendar endFinal;
        private final Calendar spot;

        DateIterator(Calendar calendar, Calendar calendar2) {
            this.endFinal = calendar2;
            this.spot = calendar;
            calendar.add(5, -1);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.spot.before(this.endFinal);
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.spot.equals(this.endFinal)) {
                throw new NoSuchElementException();
            }
            this.spot.add(5, 1);
            return this.spot.clone();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static Date add(Date date, int i10, int i11) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(i10, i11);
        return calendar.getTime();
    }

    public static Date addDays(Date date, int i10) {
        return add(date, 5, i10);
    }

    public static Date addHours(Date date, int i10) {
        return add(date, 11, i10);
    }

    public static Date addMilliseconds(Date date, int i10) {
        return add(date, 14, i10);
    }

    public static Date addMinutes(Date date, int i10) {
        return add(date, 12, i10);
    }

    public static Date addMonths(Date date, int i10) {
        return add(date, 2, i10);
    }

    public static Date addSeconds(Date date, int i10) {
        return add(date, 13, i10);
    }

    public static Date addWeeks(Date date, int i10) {
        return add(date, 3, i10);
    }

    public static Date addYears(Date date, int i10) {
        return add(date, 1, i10);
    }

    public static Calendar ceiling(Calendar calendar, int i10) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        modify(calendar2, i10, 2);
        return calendar2;
    }

    private static long getFragment(Calendar calendar, int i10, int i11) {
        int i12;
        long j10;
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        long millisPerUnit = getMillisPerUnit(i11);
        if (i10 == 1) {
            i12 = calendar.get(6);
        } else {
            if (i10 != 2) {
                j10 = 0;
                if (i10 != 1 || i10 == 2 || i10 == 5 || i10 == 6) {
                    j10 += (calendar.get(11) * 3600000) / millisPerUnit;
                } else {
                    switch (i10) {
                        case 11:
                            break;
                        case 12:
                            j10 += (calendar.get(13) * 1000) / millisPerUnit;
                        case 13:
                            return j10 + (calendar.get(14) / millisPerUnit);
                        case 14:
                            return j10;
                        default:
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("The fragment ");
                            stringBuffer.append(i10);
                            stringBuffer.append(" is not supported");
                            throw new IllegalArgumentException(stringBuffer.toString());
                    }
                }
                j10 += (calendar.get(12) * 60000) / millisPerUnit;
                j10 += (calendar.get(13) * 1000) / millisPerUnit;
                return j10 + (calendar.get(14) / millisPerUnit);
            }
            i12 = calendar.get(5);
        }
        j10 = (i12 * 86400000) / millisPerUnit;
        if (i10 != 1) {
        }
        j10 += (calendar.get(11) * 3600000) / millisPerUnit;
        j10 += (calendar.get(12) * 60000) / millisPerUnit;
        j10 += (calendar.get(13) * 1000) / millisPerUnit;
        return j10 + (calendar.get(14) / millisPerUnit);
    }

    public static long getFragmentInDays(Calendar calendar, int i10) {
        return getFragment(calendar, i10, 6);
    }

    public static long getFragmentInHours(Calendar calendar, int i10) {
        return getFragment(calendar, i10, 11);
    }

    public static long getFragmentInMilliseconds(Calendar calendar, int i10) {
        return getFragment(calendar, i10, 14);
    }

    public static long getFragmentInMinutes(Calendar calendar, int i10) {
        return getFragment(calendar, i10, 12);
    }

    public static long getFragmentInSeconds(Calendar calendar, int i10) {
        return getFragment(calendar, i10, 13);
    }

    private static long getMillisPerUnit(int i10) {
        if (i10 == 5 || i10 == 6) {
            return 86400000L;
        }
        switch (i10) {
            case 11:
                return 3600000L;
            case 12:
                return 60000L;
            case 13:
                return 1000L;
            case 14:
                return 1L;
            default:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("The unit ");
                stringBuffer.append(i10);
                stringBuffer.append(" cannot be represented is milleseconds");
                throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    private static int indexOfSignChars(String str, int i10) {
        int indexOf = StringUtils.indexOf(str, '+', i10);
        return indexOf < 0 ? StringUtils.indexOf(str, Soundex.SILENT_MARKER, i10) : indexOf;
    }

    public static boolean isSameDay(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean isSameInstant(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.getTime().getTime() == calendar2.getTime().getTime();
    }

    public static boolean isSameLocalTime(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.get(14) == calendar2.get(14) && calendar.get(13) == calendar2.get(13) && calendar.get(12) == calendar2.get(12) && calendar.get(10) == calendar2.get(10) && calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1) && calendar.get(0) == calendar2.get(0) && calendar.getClass() == calendar2.getClass();
    }

    public static Iterator iterator(Object obj, int i10) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return iterator((Date) obj, i10);
        }
        if (obj instanceof Calendar) {
            return iterator((Calendar) obj, i10);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Could not iterate based on ");
        stringBuffer.append(obj);
        throw new ClassCastException(stringBuffer.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c3, code lost:
    
        if (r17 == 9) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c5, code lost:
    
        if (r17 == 1001) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fd, code lost:
    
        r4 = false;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ff, code lost:
    
        if (r4 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0101, code lost:
    
        r4 = r16.getActualMinimum(r9[r5][0]);
        r8 = r16.getActualMaximum(r9[r5][0]);
        r11 = r16.get(r9[r5][0]) - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011e, code lost:
    
        if (r11 <= ((r8 - r4) / 2)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0120, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0123, code lost:
    
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0122, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0124, code lost:
    
        if (r11 == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0126, code lost:
    
        r4 = r9[r5][0];
        r16.set(r4, r16.get(r4) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0135, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00cc, code lost:
    
        if (r10[0] != 5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ce, code lost:
    
        r4 = r16.get(5);
        r6 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00d4, code lost:
    
        if (r6 < 15) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d6, code lost:
    
        r4 = r4 - 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00db, code lost:
    
        if (r4 <= 7) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00dd, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00e0, code lost:
    
        r11 = r4;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00df, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00d9, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00e8, code lost:
    
        if (r10[0] != 11) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ea, code lost:
    
        r4 = r16.get(11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00f0, code lost:
    
        if (r4 < 12) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f2, code lost:
    
        r4 = r4 - 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00f5, code lost:
    
        if (r4 < 6) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00f7, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00fa, code lost:
    
        r11 = r4;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00f9, code lost:
    
        r6 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void modify(Calendar calendar, int i10, int i11) {
        if (calendar.get(1) > 280000000) {
            throw new ArithmeticException("Calendar value too large for accurate calculations");
        }
        if (i10 == 14) {
            return;
        }
        Date time = calendar.getTime();
        long time2 = time.getTime();
        int i12 = calendar.get(14);
        if (i11 == 0 || i12 < 500) {
            time2 -= i12;
        }
        boolean z10 = i10 == 13;
        int i13 = calendar.get(13);
        if (!z10 && (i11 == 0 || i13 < 30)) {
            time2 -= i13 * 1000;
        }
        if (i10 == 12) {
            z10 = true;
        }
        int i14 = calendar.get(12);
        if (!z10 && (i11 == 0 || i14 < 30)) {
            time2 -= i14 * 60000;
        }
        if (time.getTime() != time2) {
            time.setTime(time2);
            calendar.setTime(time);
        }
        int i15 = 0;
        boolean z11 = false;
        while (i15 < fields.length) {
            int i16 = 0;
            while (true) {
                int[][] iArr = fields;
                int[] iArr2 = iArr[i15];
                if (i16 >= iArr2.length) {
                    break;
                }
                if (iArr2[i16] == i10) {
                    if (i11 == 2 || (i11 == 1 && z11)) {
                        if (i10 == 1001) {
                            if (calendar.get(5) == 1) {
                                calendar.add(5, 15);
                                return;
                            } else {
                                calendar.add(5, -15);
                                calendar.add(2, 1);
                                return;
                            }
                        }
                        if (i10 != 9) {
                            calendar.add(iArr2[0], 1);
                            return;
                        } else if (calendar.get(11) == 0) {
                            calendar.add(11, 12);
                            return;
                        } else {
                            calendar.add(11, -12);
                            calendar.add(5, 1);
                            return;
                        }
                    }
                    return;
                }
                i16++;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("The field ");
        stringBuffer.append(i10);
        stringBuffer.append(" is not supported");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static Date parseDate(String str, String[] strArr) {
        return parseDateWithLeniency(str, strArr, true);
    }

    public static Date parseDateStrictly(String str, String[] strArr) {
        return parseDateWithLeniency(str, strArr, false);
    }

    private static Date parseDateWithLeniency(String str, String[] strArr, boolean z10) {
        String str2;
        if (str == null || strArr == null) {
            throw new IllegalArgumentException("Date and Patterns must not be null");
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
        simpleDateFormat.setLenient(z10);
        ParsePosition parsePosition = new ParsePosition(0);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str3 = strArr[i10];
            if (str3.endsWith("ZZ")) {
                str3 = str3.substring(0, str3.length() - 1);
            }
            simpleDateFormat.applyPattern(str3);
            parsePosition.setIndex(0);
            if (strArr[i10].endsWith("ZZ")) {
                int indexOfSignChars = indexOfSignChars(str, 0);
                str2 = str;
                while (indexOfSignChars >= 0) {
                    str2 = reformatTimezone(str2, indexOfSignChars);
                    indexOfSignChars = indexOfSignChars(str2, indexOfSignChars + 1);
                }
            } else {
                str2 = str;
            }
            Date parse = simpleDateFormat.parse(str2, parsePosition);
            if (parse != null && parsePosition.getIndex() == str2.length()) {
                return parse;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Unable to parse the date: ");
        stringBuffer.append(str);
        throw new ParseException(stringBuffer.toString(), -1);
    }

    private static String reformatTimezone(String str, int i10) {
        int i11;
        if (i10 < 0 || (i11 = i10 + 5) >= str.length() || !Character.isDigit(str.charAt(i10 + 1)) || !Character.isDigit(str.charAt(i10 + 2))) {
            return str;
        }
        int i12 = i10 + 3;
        if (str.charAt(i12) != ':') {
            return str;
        }
        int i13 = i10 + 4;
        if (!Character.isDigit(str.charAt(i13)) || !Character.isDigit(str.charAt(i11))) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str.substring(0, i12));
        stringBuffer.append(str.substring(i13));
        return stringBuffer.toString();
    }

    public static Calendar round(Calendar calendar, int i10) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        modify(calendar2, i10, 1);
        return calendar2;
    }

    private static Date set(Date date, int i10, int i11) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        calendar.setTime(date);
        calendar.set(i10, i11);
        return calendar.getTime();
    }

    public static Date setDays(Date date, int i10) {
        return set(date, 5, i10);
    }

    public static Date setHours(Date date, int i10) {
        return set(date, 11, i10);
    }

    public static Date setMilliseconds(Date date, int i10) {
        return set(date, 14, i10);
    }

    public static Date setMinutes(Date date, int i10) {
        return set(date, 12, i10);
    }

    public static Date setMonths(Date date, int i10) {
        return set(date, 2, i10);
    }

    public static Date setSeconds(Date date, int i10) {
        return set(date, 13, i10);
    }

    public static Date setYears(Date date, int i10) {
        return set(date, 1, i10);
    }

    public static Calendar toCalendar(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static Calendar truncate(Calendar calendar, int i10) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        modify(calendar2, i10, 0);
        return calendar2;
    }

    public static int truncatedCompareTo(Calendar calendar, Calendar calendar2, int i10) {
        return truncate(calendar, i10).getTime().compareTo(truncate(calendar2, i10).getTime());
    }

    public static boolean truncatedEquals(Calendar calendar, Calendar calendar2, int i10) {
        return truncatedCompareTo(calendar, calendar2, i10) == 0;
    }

    public static Date ceiling(Object obj, int i10) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return ceiling((Date) obj, i10);
        }
        if (obj instanceof Calendar) {
            return ceiling((Calendar) obj, i10).getTime();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Could not find ceiling of for type: ");
        stringBuffer.append(obj.getClass());
        throw new ClassCastException(stringBuffer.toString());
    }

    private static long getFragment(Date date, int i10, int i11) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return getFragment(calendar, i10, i11);
    }

    public static long getFragmentInDays(Date date, int i10) {
        return getFragment(date, i10, 6);
    }

    public static long getFragmentInHours(Date date, int i10) {
        return getFragment(date, i10, 11);
    }

    public static long getFragmentInMilliseconds(Date date, int i10) {
        return getFragment(date, i10, 14);
    }

    public static long getFragmentInMinutes(Date date, int i10) {
        return getFragment(date, i10, 12);
    }

    public static long getFragmentInSeconds(Date date, int i10) {
        return getFragment(date, i10, 13);
    }

    public static boolean isSameDay(Date date, Date date2) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return isSameDay(calendar, calendar2);
    }

    public static boolean isSameInstant(Date date, Date date2) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return date.getTime() == date2.getTime();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d A[LOOP:0: B:20:0x0077->B:22:0x007d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087 A[LOOP:1: B:24:0x0081->B:26:0x0087, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Iterator iterator(Calendar calendar, int i10) {
        Calendar truncate;
        Calendar truncate2;
        int i11;
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        int i12 = 2;
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                truncate = truncate(calendar, 5);
                truncate2 = truncate(calendar, 5);
                if (i10 != 2) {
                    if (i10 == 3) {
                        i12 = calendar.get(7);
                        i11 = i12 - 1;
                    } else if (i10 != 4) {
                        i11 = 7;
                        i12 = 1;
                    } else {
                        int i13 = calendar.get(7) - 3;
                        i11 = calendar.get(7) + 3;
                        i12 = i13;
                    }
                    if (i12 < 1) {
                        i12 += 7;
                    }
                    if (i12 > 7) {
                        i12 -= 7;
                    }
                    if (i11 < 1) {
                        i11 += 7;
                    }
                    if (i11 > 7) {
                        i11 -= 7;
                    }
                    while (truncate.get(7) != i12) {
                        truncate.add(5, -1);
                    }
                    while (truncate2.get(7) != i11) {
                        truncate2.add(5, 1);
                    }
                    return new DateIterator(truncate, truncate2);
                }
                i11 = 1;
                if (i12 < 1) {
                }
                if (i12 > 7) {
                }
                if (i11 < 1) {
                }
                if (i11 > 7) {
                }
                while (truncate.get(7) != i12) {
                }
                while (truncate2.get(7) != i11) {
                }
                return new DateIterator(truncate, truncate2);
            case 5:
            case 6:
                Calendar truncate3 = truncate(calendar, 2);
                Calendar calendar2 = (Calendar) truncate3.clone();
                calendar2.add(2, 1);
                calendar2.add(5, -1);
                if (i10 == 6) {
                    truncate2 = calendar2;
                    truncate = truncate3;
                    i11 = 1;
                    if (i12 < 1) {
                    }
                    if (i12 > 7) {
                    }
                    if (i11 < 1) {
                    }
                    if (i11 > 7) {
                    }
                    while (truncate.get(7) != i12) {
                    }
                    while (truncate2.get(7) != i11) {
                    }
                    return new DateIterator(truncate, truncate2);
                }
                truncate2 = calendar2;
                i12 = 1;
                truncate = truncate3;
                i11 = 7;
                if (i12 < 1) {
                }
                if (i12 > 7) {
                }
                if (i11 < 1) {
                }
                if (i11 > 7) {
                }
                while (truncate.get(7) != i12) {
                }
                while (truncate2.get(7) != i11) {
                }
                return new DateIterator(truncate, truncate2);
            default:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("The range style ");
                stringBuffer.append(i10);
                stringBuffer.append(" is not valid.");
                throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    public static Date round(Object obj, int i10) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return round((Date) obj, i10);
        }
        if (obj instanceof Calendar) {
            return round((Calendar) obj, i10).getTime();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Could not round ");
        stringBuffer.append(obj);
        throw new ClassCastException(stringBuffer.toString());
    }

    public static Date truncate(Object obj, int i10) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return truncate((Date) obj, i10);
        }
        if (obj instanceof Calendar) {
            return truncate((Calendar) obj, i10).getTime();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Could not truncate ");
        stringBuffer.append(obj);
        throw new ClassCastException(stringBuffer.toString());
    }

    public static int truncatedCompareTo(Date date, Date date2, int i10) {
        return truncate(date, i10).compareTo(truncate(date2, i10));
    }

    public static boolean truncatedEquals(Date date, Date date2, int i10) {
        return truncatedCompareTo(date, date2, i10) == 0;
    }

    public static Date ceiling(Date date, int i10) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        modify(calendar, i10, 2);
        return calendar.getTime();
    }

    public static Iterator iterator(Date date, int i10) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return iterator(calendar, i10);
    }

    public static Date round(Date date, int i10) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        modify(calendar, i10, 1);
        return calendar.getTime();
    }

    public static Date truncate(Date date, int i10) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        modify(calendar, i10, 0);
        return calendar.getTime();
    }
}
