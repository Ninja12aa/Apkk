package X4;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: EventInternal.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: compiled from: EventInternal.java */
    public static abstract class a {
        public final void a(String str, String str2) {
            ((HashMap) b()).put(str, str2);
        }

        public abstract Map<String, String> b();
    }

    public final String a(String str) {
        String str2 = b().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map<String, String> b();

    public abstract Integer c();

    public abstract h d();

    public abstract long e();

    public abstract byte[] f();

    public abstract byte[] g();

    public abstract List<byte[]> h();

    public final int i(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract Integer j();

    public abstract String k();

    public abstract String l();

    public abstract String m();

    public abstract long n();

    public final b.C0127b o() {
        b.C0127b c0127b = new b.C0127b();
        String strM = m();
        if (strM == null) {
            throw new NullPointerException("Null transportName");
        }
        c0127b.f9368a = strM;
        c0127b.f9369b = c();
        c0127b.f9374g = j();
        c0127b.f9375h = k();
        c0127b.f9376i = f();
        c0127b.f9377j = g();
        c0127b.f9378k = h();
        c0127b.f9379l = l();
        h hVarD = d();
        if (hVarD == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c0127b.f9370c = hVarD;
        c0127b.f9371d = Long.valueOf(e());
        c0127b.f9372e = Long.valueOf(n());
        c0127b.f9373f = new HashMap(b());
        return c0127b;
    }
}
