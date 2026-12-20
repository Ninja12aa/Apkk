package h2;

import com.genexus.android.websockets.WebSocketClient;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final BigDecimal f28513a = new BigDecimal(0);

    public static int a(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        if (bigDecimal == null) {
            bigDecimal = f28513a;
        }
        if (bigDecimal2 == null) {
            bigDecimal2 = f28513a;
        }
        return bigDecimal.compareTo(bigDecimal2);
    }

    public static double b(BigDecimal bigDecimal) {
        return bigDecimal.scale() >= 18 ? bigDecimal.setScale(18, 5).doubleValue() : bigDecimal.doubleValue();
    }

    public static BigDecimal c(double d10) {
        return g(Double.toString(d10));
    }

    public static BigDecimal d(long j10) {
        return g(Long.toString(j10));
    }

    public static BigDecimal e(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return c(Math.pow(b(bigDecimal), b(bigDecimal2)));
    }

    public static BigDecimal f(String str) {
        return g(str);
    }

    public static BigDecimal g(String str) {
        int i10;
        String trim = str.trim();
        int indexOf = trim.indexOf(69);
        if (indexOf == -1) {
            indexOf = trim.indexOf(101);
        }
        if (indexOf != -1) {
            int i11 = indexOf + 1;
            if (trim.charAt(i11) == '+') {
                i11 = indexOf + 2;
            }
            i10 = Integer.parseInt(trim.substring(i11));
            trim = trim.substring(0, indexOf);
        } else {
            i10 = 0;
        }
        int indexOf2 = trim.indexOf(46);
        int length = (trim.length() - (indexOf2 == -1 ? trim.length() : indexOf2 + 1)) - i10;
        if (indexOf2 != -1) {
            trim = trim.substring(0, indexOf2) + trim.substring(indexOf2 + 1);
        }
        StringBuffer stringBuffer = new StringBuffer(trim);
        while (length < 0) {
            stringBuffer.append(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            length++;
        }
        try {
            return new BigDecimal(stringBuffer.toString()).movePointLeft(length);
        } catch (NumberFormatException unused) {
            return f28513a;
        }
    }
}
