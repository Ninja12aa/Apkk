package org.apache.commons.lang.time;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.text.StrBuilder;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class DurationFormatUtils {
    public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'";

    /* renamed from: y, reason: collision with root package name */
    static final Object f32439y = "y";
    static final Object M = "M";

    /* renamed from: d, reason: collision with root package name */
    static final Object f32436d = "d";
    static final Object H = "H";

    /* renamed from: m, reason: collision with root package name */
    static final Object f32437m = "m";

    /* renamed from: s, reason: collision with root package name */
    static final Object f32438s = "s";
    static final Object S = "S";

    static class Token {
        private int count;
        private Object value;

        Token(Object obj) {
            this.value = obj;
            this.count = 1;
        }

        static boolean containsTokenWithValue(Token[] tokenArr, Object obj) {
            for (Token token : tokenArr) {
                if (token.getValue() == obj) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            if (this.value.getClass() != token.value.getClass() || this.count != token.count) {
                return false;
            }
            Object obj2 = this.value;
            if (obj2 instanceof StringBuffer) {
                return obj2.toString().equals(token.value.toString());
            }
            boolean z10 = obj2 instanceof Number;
            Object obj3 = token.value;
            return z10 ? obj2.equals(obj3) : obj2 == obj3;
        }

        int getCount() {
            return this.count;
        }

        Object getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        void increment() {
            this.count++;
        }

        public String toString() {
            return StringUtils.repeat(this.value.toString(), this.count);
        }

        Token(Object obj, int i10) {
            this.value = obj;
            this.count = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r20 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        r6 = org.apache.commons.lang.StringUtils.leftPad(r6, r7, org.locationtech.spatial4j.io.PolyshapeWriter.KEY_POINT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r20 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r20 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (r20 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if (r20 != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static String format(Token[] tokenArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        String num;
        StrBuilder strBuilder = new StrBuilder();
        int i17 = i16;
        boolean z11 = false;
        for (Token token : tokenArr) {
            Object value = token.getValue();
            int count = token.getCount();
            if (value instanceof StringBuffer) {
                strBuilder.append(value.toString());
            } else if (value == f32439y) {
                num = Integer.toString(i10);
            } else if (value == M) {
                num = Integer.toString(i11);
            } else if (value == f32436d) {
                num = Integer.toString(i12);
            } else if (value == H) {
                num = Integer.toString(i13);
            } else {
                if (value == f32437m) {
                    num = Integer.toString(i14);
                } else if (value == f32438s) {
                    String num2 = Integer.toString(i15);
                    if (z10) {
                        num2 = StringUtils.leftPad(num2, count, PolyshapeWriter.KEY_POINT);
                    }
                    strBuilder.append(num2);
                    z11 = true;
                } else if (value == S) {
                    if (z11) {
                        i17 += 1000;
                        String num3 = Integer.toString(i17);
                        if (z10) {
                            num3 = StringUtils.leftPad(num3, count, PolyshapeWriter.KEY_POINT);
                        }
                        num = num3.substring(1);
                    } else {
                        num = Integer.toString(i17);
                        if (z10) {
                            num = StringUtils.leftPad(num, count, PolyshapeWriter.KEY_POINT);
                        }
                    }
                }
                strBuilder.append(num);
                z11 = false;
            }
        }
        return strBuilder.toString();
    }

    public static String formatDuration(long j10, String str) {
        return formatDuration(j10, str, true);
    }

    public static String formatDurationHMS(long j10) {
        return formatDuration(j10, "H:mm:ss.SSS");
    }

    public static String formatDurationISO(long j10) {
        return formatDuration(j10, ISO_EXTENDED_FORMAT_PATTERN, false);
    }

    public static String formatDurationWords(long j10, boolean z10, boolean z11) {
        String formatDuration = formatDuration(j10, "d' days 'H' hours 'm' minutes 's' seconds'");
        if (z10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(" ");
            stringBuffer.append(formatDuration);
            formatDuration = stringBuffer.toString();
            String replaceOnce = StringUtils.replaceOnce(formatDuration, " 0 days", "");
            if (replaceOnce.length() != formatDuration.length()) {
                String replaceOnce2 = StringUtils.replaceOnce(replaceOnce, " 0 hours", "");
                if (replaceOnce2.length() != replaceOnce.length()) {
                    formatDuration = StringUtils.replaceOnce(replaceOnce2, " 0 minutes", "");
                    if (formatDuration.length() != formatDuration.length()) {
                        formatDuration = StringUtils.replaceOnce(formatDuration, " 0 seconds", "");
                    }
                } else {
                    formatDuration = replaceOnce;
                }
            }
            if (formatDuration.length() != 0) {
                formatDuration = formatDuration.substring(1);
            }
        }
        if (z11) {
            String replaceOnce3 = StringUtils.replaceOnce(formatDuration, " 0 seconds", "");
            if (replaceOnce3.length() != formatDuration.length()) {
                formatDuration = StringUtils.replaceOnce(replaceOnce3, " 0 minutes", "");
                if (formatDuration.length() != replaceOnce3.length()) {
                    String replaceOnce4 = StringUtils.replaceOnce(formatDuration, " 0 hours", "");
                    if (replaceOnce4.length() != formatDuration.length()) {
                        formatDuration = StringUtils.replaceOnce(replaceOnce4, " 0 days", "");
                    }
                } else {
                    formatDuration = replaceOnce3;
                }
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(" ");
        stringBuffer2.append(formatDuration);
        return StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(stringBuffer2.toString(), " 1 seconds", " 1 second"), " 1 minutes", " 1 minute"), " 1 hours", " 1 hour"), " 1 days", " 1 day").trim();
    }

    public static String formatPeriod(long j10, long j11, String str) {
        return formatPeriod(j10, j11, str, true, TimeZone.getDefault());
    }

    public static String formatPeriodISO(long j10, long j11) {
        return formatPeriod(j10, j11, ISO_EXTENDED_FORMAT_PATTERN, false, TimeZone.getDefault());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Token[] lexx(String str) {
        Object obj;
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList(charArray.length);
        StringBuffer stringBuffer = null;
        Token token = null;
        boolean z10 = false;
        for (char c10 : charArray) {
            if (z10 && c10 != '\'') {
                stringBuffer.append(c10);
            } else if (c10 != '\'') {
                if (c10 == 'H') {
                    obj = H;
                } else if (c10 == 'M') {
                    obj = M;
                } else if (c10 == 'S') {
                    obj = S;
                } else if (c10 == 'd') {
                    obj = f32436d;
                } else if (c10 == 'm') {
                    obj = f32437m;
                } else if (c10 == 's') {
                    obj = f32438s;
                } else if (c10 != 'y') {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer();
                        arrayList.add(new Token(stringBuffer));
                    }
                    stringBuffer.append(c10);
                    obj = null;
                } else {
                    obj = f32439y;
                }
                if (obj != null) {
                    if (token == null || token.getValue() != obj) {
                        token = new Token(obj);
                        arrayList.add(token);
                    } else {
                        token.increment();
                    }
                    stringBuffer = null;
                }
            } else if (z10) {
                stringBuffer = null;
                obj = null;
                z10 = false;
                if (obj != null) {
                }
            } else {
                stringBuffer = new StringBuffer();
                arrayList.add(new Token(stringBuffer));
                z10 = true;
                obj = null;
                if (obj != null) {
                }
            }
        }
        return (Token[]) arrayList.toArray(new Token[arrayList.size()]);
    }

    public static String formatDuration(long j10, String str, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        Token[] lexx = lexx(str);
        if (Token.containsTokenWithValue(lexx, f32436d)) {
            int i14 = (int) (j10 / 86400000);
            j10 -= i14 * 86400000;
            i10 = i14;
        } else {
            i10 = 0;
        }
        if (Token.containsTokenWithValue(lexx, H)) {
            int i15 = (int) (j10 / 3600000);
            j10 -= i15 * 3600000;
            i11 = i15;
        } else {
            i11 = 0;
        }
        if (Token.containsTokenWithValue(lexx, f32437m)) {
            int i16 = (int) (j10 / 60000);
            j10 -= i16 * 60000;
            i12 = i16;
        } else {
            i12 = 0;
        }
        if (Token.containsTokenWithValue(lexx, f32438s)) {
            int i17 = (int) (j10 / 1000);
            j10 -= i17 * 1000;
            i13 = i17;
        } else {
            i13 = 0;
        }
        return format(lexx, 0, 0, i10, i11, i12, i13, Token.containsTokenWithValue(lexx, S) ? (int) j10 : 0, z10);
    }

    public static String formatPeriod(long j10, long j11, String str, boolean z10, TimeZone timeZone) {
        int i10;
        int i11;
        int i12;
        Token[] lexx = lexx(str);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(j10));
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(new Date(j11));
        int i13 = calendar2.get(14) - calendar.get(14);
        int i14 = calendar2.get(13) - calendar.get(13);
        int i15 = calendar2.get(12) - calendar.get(12);
        int i16 = calendar2.get(11) - calendar.get(11);
        int i17 = calendar2.get(5) - calendar.get(5);
        int i18 = calendar2.get(2) - calendar.get(2);
        int i19 = calendar2.get(1) - calendar.get(1);
        while (i13 < 0) {
            i13 += 1000;
            i14--;
        }
        while (i14 < 0) {
            i14 += 60;
            i15--;
        }
        while (i15 < 0) {
            i15 += 60;
            i16--;
        }
        while (i16 < 0) {
            i16 += 24;
            i17--;
        }
        int i20 = 0;
        if (Token.containsTokenWithValue(lexx, M)) {
            while (i17 < 0) {
                i17 += calendar.getActualMaximum(5);
                i18--;
                calendar.add(2, 1);
            }
            while (i18 < 0) {
                i18 += 12;
                i19--;
            }
            if (!Token.containsTokenWithValue(lexx, f32439y) && i19 != 0) {
                while (i19 != 0) {
                    i18 += i19 * 12;
                    i19 = 0;
                }
            }
            i10 = i18;
        } else {
            if (!Token.containsTokenWithValue(lexx, f32439y)) {
                int i21 = calendar2.get(1);
                if (i18 < 0) {
                    i21--;
                }
                while (calendar.get(1) != i21) {
                    int actualMaximum = i17 + (calendar.getActualMaximum(6) - calendar.get(6));
                    if ((calendar instanceof GregorianCalendar) && calendar.get(2) == 1 && calendar.get(5) == 29) {
                        actualMaximum++;
                    }
                    calendar.add(1, 1);
                    i17 = actualMaximum + calendar.get(6);
                }
                i19 = 0;
            }
            while (calendar.get(2) != calendar2.get(2)) {
                i17 += calendar.getActualMaximum(5);
                calendar.add(2, 1);
            }
            i10 = 0;
            while (i17 < 0) {
                i17 += calendar.getActualMaximum(5);
                i10--;
                calendar.add(2, 1);
            }
        }
        int i22 = i19;
        if (Token.containsTokenWithValue(lexx, f32436d)) {
            i11 = i17;
        } else {
            i16 += i17 * 24;
            i11 = 0;
        }
        if (!Token.containsTokenWithValue(lexx, H)) {
            i15 += i16 * 60;
            i16 = 0;
        }
        if (!Token.containsTokenWithValue(lexx, f32437m)) {
            i14 += i15 * 60;
            i15 = 0;
        }
        if (Token.containsTokenWithValue(lexx, f32438s)) {
            i12 = i13;
            i20 = i14;
        } else {
            i12 = i13 + (i14 * 1000);
        }
        return format(lexx, i22, i10, i11, i16, i15, i20, i12, z10);
    }
}
