package m4;

import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final TimeZone f13691a = DesugarTimeZone.getTimeZone("UTC");

    private static boolean a(String str, int i6, char c7) {
        if (i6 < str.length() && str.charAt(i6) == c7) {
            return true;
        }
        return false;
    }

    private static int b(String str, int i6) {
        while (i6 < str.length()) {
            char charAt = str.charAt(i6);
            if (charAt >= '0' && charAt <= '9') {
                i6++;
            } else {
                return i6;
            }
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00de A[Catch: IllegalArgumentException -> 0x004a, NumberFormatException -> 0x004d, IndexOutOfBoundsException -> 0x0050, TryCatch #2 {IllegalArgumentException -> 0x004a, IndexOutOfBoundsException -> 0x0050, NumberFormatException -> 0x004d, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:18:0x005a, B:20:0x006a, B:21:0x006c, B:23:0x0078, B:24:0x007b, B:26:0x0081, B:30:0x008b, B:35:0x009b, B:37:0x00a3, B:42:0x00d8, B:44:0x00de, B:46:0x00e4, B:47:0x0191, B:52:0x00ee, B:53:0x0109, B:54:0x010a, B:57:0x0126, B:59:0x0133, B:62:0x013c, B:64:0x015b, B:67:0x016a, B:68:0x018c, B:70:0x018f, B:71:0x0115, B:72:0x01c2, B:73:0x01c9, B:74:0x00bb, B:75:0x00be), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c2 A[Catch: IllegalArgumentException -> 0x004a, NumberFormatException -> 0x004d, IndexOutOfBoundsException -> 0x0050, TryCatch #2 {IllegalArgumentException -> 0x004a, IndexOutOfBoundsException -> 0x0050, NumberFormatException -> 0x004d, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:18:0x005a, B:20:0x006a, B:21:0x006c, B:23:0x0078, B:24:0x007b, B:26:0x0081, B:30:0x008b, B:35:0x009b, B:37:0x00a3, B:42:0x00d8, B:44:0x00de, B:46:0x00e4, B:47:0x0191, B:52:0x00ee, B:53:0x0109, B:54:0x010a, B:57:0x0126, B:59:0x0133, B:62:0x013c, B:64:0x015b, B:67:0x016a, B:68:0x018c, B:70:0x018f, B:71:0x0115, B:72:0x01c2, B:73:0x01c9, B:74:0x00bb, B:75:0x00be), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date c(String str, ParsePosition parsePosition) {
        String str2;
        String message;
        int i6;
        int i7;
        int i8;
        int i9;
        int length;
        TimeZone timeZone;
        char charAt;
        try {
            int index = parsePosition.getIndex();
            int i10 = index + 4;
            int d6 = d(str, index, i10);
            if (a(str, i10, '-')) {
                i10 = index + 5;
            }
            int i11 = i10 + 2;
            int d7 = d(str, i10, i11);
            if (a(str, i11, '-')) {
                i11 = i10 + 3;
            }
            int i12 = i11 + 2;
            int d8 = d(str, i11, i12);
            boolean a7 = a(str, i12, 'T');
            if (!a7 && str.length() <= i12) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(d6, d7 - 1, d8);
                parsePosition.setIndex(i12);
                return gregorianCalendar.getTime();
            }
            if (a7) {
                int i13 = i11 + 5;
                int d9 = d(str, i11 + 3, i13);
                if (a(str, i13, ':')) {
                    i13 = i11 + 6;
                }
                int i14 = i13 + 2;
                int d10 = d(str, i13, i14);
                if (a(str, i14, ':')) {
                    i14 = i13 + 3;
                }
                if (str.length() > i14 && (charAt = str.charAt(i14)) != 'Z' && charAt != '+' && charAt != '-') {
                    int i15 = i14 + 2;
                    i9 = d(str, i14, i15);
                    if (i9 > 59 && i9 < 63) {
                        i9 = 59;
                    }
                    if (a(str, i15, '.')) {
                        int i16 = i14 + 3;
                        int b7 = b(str, i14 + 4);
                        int min = Math.min(b7, i14 + 6);
                        int d11 = d(str, i16, min);
                        int i17 = min - i16;
                        if (i17 != 1) {
                            if (i17 == 2) {
                                d11 *= 10;
                            }
                        } else {
                            d11 *= 100;
                        }
                        i6 = d9;
                        i12 = b7;
                        i7 = d10;
                        i8 = d11;
                    } else {
                        i6 = d9;
                        i12 = i15;
                        i7 = d10;
                        i8 = 0;
                    }
                    if (str.length() <= i12) {
                        char charAt2 = str.charAt(i12);
                        if (charAt2 == 'Z') {
                            timeZone = f13691a;
                            length = i12 + 1;
                        } else {
                            if (charAt2 != '+' && charAt2 != '-') {
                                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt2 + "'");
                            }
                            String substring = str.substring(i12);
                            if (substring.length() < 5) {
                                substring = substring + "00";
                            }
                            length = i12 + substring.length();
                            if (!"+0000".equals(substring) && !"+00:00".equals(substring)) {
                                String str3 = "GMT" + substring;
                                TimeZone timeZone2 = DesugarTimeZone.getTimeZone(str3);
                                String id = timeZone2.getID();
                                if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                                    throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                                }
                                timeZone = timeZone2;
                            }
                            timeZone = f13691a;
                        }
                        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                        gregorianCalendar2.setLenient(false);
                        gregorianCalendar2.set(1, d6);
                        gregorianCalendar2.set(2, d7 - 1);
                        gregorianCalendar2.set(5, d8);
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
                i6 = d9;
                i7 = d10;
            } else {
                i6 = 0;
                i7 = 0;
            }
            i8 = 0;
            i9 = 0;
            if (str.length() <= i12) {
            }
        } catch (IllegalArgumentException e6) {
            e = e6;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e7) {
            e = e7;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e8) {
            e = e8;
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

    private static int d(String str, int i6, int i7) {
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
