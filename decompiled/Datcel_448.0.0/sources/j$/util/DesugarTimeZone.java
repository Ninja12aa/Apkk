package j$.util;

import j$.time.ZoneId;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class DesugarTimeZone {
    public static TimeZone getTimeZone(String str) {
        return TimeZone.getTimeZone(str);
    }

    public static TimeZone getTimeZone(ZoneId zoneId) {
        String t5 = zoneId.t();
        char charAt = t5.charAt(0);
        if (charAt == '+' || charAt == '-') {
            t5 = "GMT".concat(t5);
        } else if (charAt == 'Z' && t5.length() == 1) {
            t5 = "UTC";
        }
        return TimeZone.getTimeZone(t5);
    }
}
