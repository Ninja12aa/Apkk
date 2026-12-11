package g3;

import B.AbstractC0020i;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f9304b = new AtomicReference();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference f9305c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f9306d = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final C1369h0 f9307a;

    public S(C1369h0 c1369h0) {
        this.f9307a = c1369h0;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        F2.C.h(atomicReference);
        F2.C.a(strArr.length == strArr2.length);
        for (int i5 = 0; i5 < strArr.length; i5++) {
            if (Objects.equals(str, strArr[i5])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i5];
                        if (str2 == null) {
                            str2 = strArr2[i5] + "(" + strArr[i5] + ")";
                            strArr3[i5] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f9307a.b() ? str : g(str, D0.f9037f, D0.f9032a, f9304b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f9307a.b() ? str : g(str, D0.f9040i, D0.f9039h, f9305c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        return !this.f9307a.b() ? str : str.startsWith("_exp_") ? AbstractC0020i.j("experiment_id(", str, ")") : g(str, D0.f9043m, D0.f9042l, f9306d);
    }

    public final String d(C1406u c1406u) {
        C1369h0 c1369h0 = this.f9307a;
        if (!c1369h0.b()) {
            return c1406u.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(c1406u.f9775U);
        sb.append(",name=");
        sb.append(a(c1406u.f9773S));
        sb.append(",params=");
        C1403t c1403t = c1406u.f9774T;
        sb.append(c1403t == null ? null : !c1369h0.b() ? c1403t.f9763S.toString() : e(c1403t.f()));
        return sb.toString();
    }

    public final String e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f9307a.b()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(b(str));
            sb.append("=");
            Object obj = bundle.get(str);
            sb.append(obj instanceof Bundle ? f(new Object[]{obj}) : obj instanceof Object[] ? f((Object[]) obj) : obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    public final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String e6 = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (e6 != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(e6);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
