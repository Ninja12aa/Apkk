package y3;

import com.genexus.android.websockets.WebSocketClient;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class l0 {

    private static class b implements u3.d0 {

        /* renamed from: a, reason: collision with root package name */
        private final e3.h f36290a;

        private b(e3.h hVar) {
            this.f36290a = hVar;
        }

        @Override // u3.d0
        public CharSequence a(String str) {
            return l0.d(str, this.f36290a);
        }

        @Override // u3.d0
        public boolean b() {
            return false;
        }
    }

    public static String a(Date date, String str, String str2) {
        return str.equals("date") ? u3.g0.f34473r.E(date, str2) : (str.equals("dtime") || str.equals("datetime")) ? u3.g0.f34473r.e(date, str2) : str.equals("time") ? u3.g0.f34473r.D(date, str2) : u3.g0.f34473r.E(date, str2);
    }

    private static String b(String str, String str2) {
        if (!u3.g0.f34473r.i(str2)) {
            return str;
        }
        if (!u3.g0.f34473r.i(str)) {
            str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        }
        try {
            return c(new BigDecimal(str), str2);
        } catch (NumberFormatException e10) {
            u3.g0.f34465j.e(String.format("Unexpected numeric value: '%s'.", str), e10);
            return str;
        }
    }

    public static String c(BigDecimal bigDecimal, String str) {
        if (bigDecimal == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        return g3.t.b(bigDecimal, str).trim();
    }

    public static CharSequence d(String str, e3.h hVar) {
        return str == null ? "" : hVar == null ? str : hVar.W() ? x3.m.a(hVar.e().m0(), str) : e(str, hVar.Q0().c(), hVar.T0(), hVar.getLength(), hVar.l());
    }

    public static CharSequence e(String str, String str2, String str3, int i10, int i11) {
        Date C;
        if (str != null) {
            if (str2.equals("date")) {
                C = u3.g0.f34473r.getDate(str);
            } else {
                if (f3.c.k(str2, i10)) {
                    C = u3.g0.f34473r.C(str, true, i11 >= 8, i11 == 12);
                } else if (str2.equals("dtime") || str2.equals("datetime")) {
                    C = u3.g0.f34473r.C(str, false, i11 >= 8, i11 == 12);
                } else if (str2.equals("numeric")) {
                    return b(str, str3);
                }
            }
            return a(C, str2, str3);
        }
        return str;
    }

    public static u3.d0 f(e3.h hVar) {
        return new b(hVar);
    }
}
