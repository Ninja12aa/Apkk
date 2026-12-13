package R5;

import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeZone f5844a = DesugarTimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i9, char c3) {
        return i9 < str.length() && str.charAt(i9) == c3;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: IllegalArgumentException -> 0x00da, NumberFormatException -> 0x00dd, IndexOutOfBoundsException -> 0x00e0, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x00da, IndexOutOfBoundsException -> 0x00e0, NumberFormatException -> 0x00dd, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c0, B:53:0x00f4, B:55:0x00fa, B:59:0x01ac, B:64:0x010c, B:65:0x0127, B:66:0x0128, B:69:0x0145, B:71:0x0152, B:74:0x015b, B:76:0x017a, B:79:0x0189, B:80:0x01ab, B:81:0x0134, B:82:0x01dd, B:83:0x01e4, B:84:0x00d0, B:85:0x00d3, B:88:0x00bc), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd A[Catch: IllegalArgumentException -> 0x00da, NumberFormatException -> 0x00dd, IndexOutOfBoundsException -> 0x00e0, TryCatch #2 {IllegalArgumentException -> 0x00da, IndexOutOfBoundsException -> 0x00e0, NumberFormatException -> 0x00dd, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c0, B:53:0x00f4, B:55:0x00fa, B:59:0x01ac, B:64:0x010c, B:65:0x0127, B:66:0x0128, B:69:0x0145, B:71:0x0152, B:74:0x015b, B:76:0x017a, B:79:0x0189, B:80:0x01ab, B:81:0x0134, B:82:0x01dd, B:83:0x01e4, B:84:0x00d0, B:85:0x00d3, B:88:0x00bc), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date b(String str, ParsePosition parsePosition) {
        String message;
        int i9;
        int i10;
        int i11;
        int i12;
        int length;
        char charAt;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int c3 = c(index, i13, str);
            if (a(str, i13, '-')) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int c9 = c(i13, i14, str);
            if (a(str, i14, '-')) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int c10 = c(i14, i15, str);
            boolean a2 = a(str, i15, 'T');
            if (!a2 && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(c3, c9 - 1, c10);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (a2) {
                int i16 = i14 + 5;
                int c11 = c(i14 + 3, i16, str);
                if (a(str, i16, ':')) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int c12 = c(i16, i17, str);
                if (a(str, i17, ':')) {
                    i17 = i16 + 3;
                }
                if (str.length() > i17 && (charAt = str.charAt(i17)) != 'Z' && charAt != '+' && charAt != '-') {
                    int i18 = i17 + 2;
                    i12 = c(i17, i18, str);
                    if (i12 > 59 && i12 < 63) {
                        i12 = 59;
                    }
                    if (a(str, i18, '.')) {
                        int i19 = i17 + 3;
                        for (int i20 = i17 + 4; i20 < str.length(); i20++) {
                            char charAt2 = str.charAt(i20);
                            if (charAt2 >= '0' && charAt2 <= '9') {
                            }
                            length2 = i20;
                        }
                        length2 = str.length();
                        int min = Math.min(length2, i17 + 6);
                        i11 = c(i19, min, str);
                        int i21 = min - i19;
                        if (i21 == 1) {
                            i11 *= 100;
                        } else if (i21 == 2) {
                            i11 *= 10;
                        }
                        i9 = c11;
                        i15 = length2;
                        i10 = c12;
                    } else {
                        i9 = c11;
                        i15 = i18;
                        i10 = c12;
                        i11 = 0;
                    }
                    if (str.length() > i15) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    char charAt3 = str.charAt(i15);
                    TimeZone timeZone = f5844a;
                    if (charAt3 == 'Z') {
                        length = i15 + 1;
                    } else {
                        if (charAt3 != '+' && charAt3 != '-') {
                            throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt3 + "'");
                        }
                        String substring = str.substring(i15);
                        if (substring.length() < 5) {
                            substring = substring + "00";
                        }
                        length = i15 + substring.length();
                        if (!"+0000".equals(substring) && !"+00:00".equals(substring)) {
                            String str2 = "GMT" + substring;
                            timeZone = DesugarTimeZone.getTimeZone(str2);
                            String id = timeZone.getID();
                            if (!id.equals(str2) && !id.replace(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, StringUtils.EMPTY).equals(str2)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                            }
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, c3);
                    gregorianCalendar2.set(2, c9 - 1);
                    gregorianCalendar2.set(5, c10);
                    gregorianCalendar2.set(11, i9);
                    gregorianCalendar2.set(12, i10);
                    gregorianCalendar2.set(13, i12);
                    gregorianCalendar2.set(14, i11);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                }
                i15 = i17;
                i9 = c11;
                i10 = c12;
            } else {
                i9 = 0;
                i10 = 0;
            }
            i11 = 0;
            i12 = 0;
            if (str.length() > i15) {
            }
        } catch (IllegalArgumentException e9) {
            e = e9;
            String str3 = str == null ? null : "\"" + str + '\"';
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException(AbstractC1330t.e("Failed to parse date [", str3, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException2 = new ParseException(AbstractC1330t.e("Failed to parse date [", str3, "]: ", message), parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e11) {
            e = e11;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException22 = new ParseException(AbstractC1330t.e("Failed to parse date [", str3, "]: ", message), parsePosition.getIndex());
            parseException22.initCause(e);
            throw parseException22;
        }
    }

    public static int c(int i9, int i10, String str) {
        int i11;
        int i12;
        if (i9 < 0 || i10 > str.length() || i9 > i10) {
            throw new NumberFormatException(str);
        }
        if (i9 < i10) {
            i12 = i9 + 1;
            int digit = Character.digit(str.charAt(i9), 10);
            if (digit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = -digit;
        } else {
            i11 = 0;
            i12 = i9;
        }
        while (i12 < i10) {
            int i13 = i12 + 1;
            int digit2 = Character.digit(str.charAt(i12), 10);
            if (digit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = (i11 * 10) - digit2;
            i12 = i13;
        }
        return -i11;
    }
}
