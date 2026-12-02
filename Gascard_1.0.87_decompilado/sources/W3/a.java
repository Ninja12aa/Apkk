package W3;

import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeZone f4923a = DesugarTimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i6, char c6) {
        if (i6 < str.length() && str.charAt(i6) == c6) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: IllegalArgumentException -> 0x00bc, NumberFormatException -> 0x00bf, IndexOutOfBoundsException -> 0x00c2, TRY_LEAVE, TryCatch #2 {IndexOutOfBoundsException -> 0x00c2, NumberFormatException -> 0x00bf, IllegalArgumentException -> 0x00bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c9, B:53:0x00f4, B:55:0x00fa, B:59:0x01ac, B:64:0x010c, B:65:0x0127, B:66:0x0128, B:69:0x0145, B:71:0x0152, B:74:0x015b, B:76:0x017a, B:79:0x0189, B:80:0x01ab, B:81:0x0134, B:82:0x01dd, B:83:0x01e4, B:84:0x00d9, B:85:0x00dc, B:88:0x00c5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd A[Catch: IllegalArgumentException -> 0x00bc, NumberFormatException -> 0x00bf, IndexOutOfBoundsException -> 0x00c2, TryCatch #2 {IndexOutOfBoundsException -> 0x00c2, NumberFormatException -> 0x00bf, IllegalArgumentException -> 0x00bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c9, B:53:0x00f4, B:55:0x00fa, B:59:0x01ac, B:64:0x010c, B:65:0x0127, B:66:0x0128, B:69:0x0145, B:71:0x0152, B:74:0x015b, B:76:0x017a, B:79:0x0189, B:80:0x01ab, B:81:0x0134, B:82:0x01dd, B:83:0x01e4, B:84:0x00d9, B:85:0x00dc, B:88:0x00c5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date b(String str, ParsePosition parsePosition) {
        String str2;
        String message;
        int i6;
        int i7;
        int i8;
        int i9;
        int length;
        char charAt;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i10 = index + 4;
            int c6 = c(str, index, i10);
            if (a(str, i10, '-')) {
                i10 = index + 5;
            }
            int i11 = i10 + 2;
            int c7 = c(str, i10, i11);
            if (a(str, i11, '-')) {
                i11 = i10 + 3;
            }
            int i12 = i11 + 2;
            int c8 = c(str, i11, i12);
            boolean a6 = a(str, i12, 'T');
            if (!a6 && str.length() <= i12) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(c6, c7 - 1, c8);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i12);
                return gregorianCalendar.getTime();
            }
            if (a6) {
                int i13 = i11 + 5;
                int c9 = c(str, i11 + 3, i13);
                if (a(str, i13, ':')) {
                    i13 = i11 + 6;
                }
                int i14 = i13 + 2;
                int c10 = c(str, i13, i14);
                if (a(str, i14, ':')) {
                    i14 = i13 + 3;
                }
                if (str.length() > i14 && (charAt = str.charAt(i14)) != 'Z' && charAt != '+' && charAt != '-') {
                    int i15 = i14 + 2;
                    i9 = c(str, i14, i15);
                    if (i9 > 59 && i9 < 63) {
                        i9 = 59;
                    }
                    if (a(str, i15, '.')) {
                        int i16 = i14 + 3;
                        for (int i17 = i14 + 4; i17 < str.length(); i17++) {
                            char charAt2 = str.charAt(i17);
                            if (charAt2 >= '0' && charAt2 <= '9') {
                            }
                            length2 = i17;
                        }
                        length2 = str.length();
                        int min = Math.min(length2, i14 + 6);
                        i8 = c(str, i16, min);
                        int i18 = min - i16;
                        if (i18 != 1) {
                            if (i18 == 2) {
                                i8 *= 10;
                            }
                        } else {
                            i8 *= 100;
                        }
                        i6 = c9;
                        i12 = length2;
                        i7 = c10;
                    } else {
                        i6 = c9;
                        i12 = i15;
                        i7 = c10;
                        i8 = 0;
                    }
                    if (str.length() <= i12) {
                        char charAt3 = str.charAt(i12);
                        TimeZone timeZone = f4923a;
                        if (charAt3 == 'Z') {
                            length = i12 + 1;
                        } else {
                            if (charAt3 != '+' && charAt3 != '-') {
                                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt3 + "'");
                            }
                            String substring = str.substring(i12);
                            if (substring.length() < 5) {
                                substring = substring + "00";
                            }
                            length = i12 + substring.length();
                            if (!"+0000".equals(substring) && !"+00:00".equals(substring)) {
                                String str3 = "GMT" + substring;
                                timeZone = DesugarTimeZone.getTimeZone(str3);
                                String id = timeZone.getID();
                                if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                                    throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                                }
                            }
                        }
                        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                        gregorianCalendar2.setLenient(false);
                        gregorianCalendar2.set(1, c6);
                        gregorianCalendar2.set(2, c7 - 1);
                        gregorianCalendar2.set(5, c8);
                        gregorianCalendar2.set(11, i6);
                        gregorianCalendar2.set(12, i7);
                        gregorianCalendar2.set(13, i9);
                        gregorianCalendar2.set(14, i8);
                        parsePosition.setIndex(length);
                        return gregorianCalendar2.getTime();
                    }
                    throw new IllegalArgumentException("No time zone indicator");
                }
                i12 = i14;
                i6 = c9;
                i7 = c10;
            } else {
                i6 = 0;
                i7 = 0;
            }
            i8 = 0;
            i9 = 0;
            if (str.length() <= i12) {
            }
        } catch (IndexOutOfBoundsException e5) {
            e = e5;
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (NumberFormatException e6) {
            e = e6;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (IllegalArgumentException e7) {
            e = e7;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException22 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException22.initCause(e);
            throw parseException22;
        }
    }

    public static int c(String str, int i6, int i7) {
        int i8;
        int i9;
        if (i6 >= 0 && i7 <= str.length() && i6 <= i7) {
            if (i6 < i7) {
                i9 = i6 + 1;
                int digit = Character.digit(str.charAt(i6), 10);
                if (digit >= 0) {
                    i8 = -digit;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
                }
            } else {
                i8 = 0;
                i9 = i6;
            }
            while (i9 < i7) {
                int i10 = i9 + 1;
                int digit2 = Character.digit(str.charAt(i9), 10);
                if (digit2 >= 0) {
                    i8 = (i8 * 10) - digit2;
                    i9 = i10;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
                }
            }
            return -i8;
        }
        throw new NumberFormatException(str);
    }
}
