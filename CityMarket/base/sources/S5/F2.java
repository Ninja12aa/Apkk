package S5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f6867b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f6868c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f6869d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2 f6870a;

    public F2(E2 e10) {
        this.f6870a = e10;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        C3247p.h(atomicReference);
        C3247p.b(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i10];
                        if (str2 == null) {
                            str2 = strArr2[i10] + '(' + strArr[i10] + ')';
                            strArr3[i10] = str2;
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
        return !((C1059c4) this.f6870a).a() ? str : g(str, Z3.f7176d, Z3.f7173a, f6867b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        return !((C1059c4) this.f6870a).a() ? str : g(str, C1043a4.f7210b, C1043a4.f7209a, f6868c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        if (((C1059c4) this.f6870a).a()) {
            return str.startsWith("_exp_") ? Dc.a.j(')', "experiment_id(", str) : g(str, Y3.f7159b, Y3.f7158a, f6869d);
        }
        return str;
    }

    public final String d(C c10) {
        String string;
        C1059c4 c1059c4 = (C1059c4) this.f6870a;
        if (!c1059c4.a()) {
            return c10.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(c10.f6773c);
        sb2.append(",name=");
        sb2.append(a(c10.f6771a));
        sb2.append(",params=");
        C1223z c1223z = c10.f6772b;
        if (c1223z == null) {
            string = null;
        } else {
            string = !c1059c4.a() ? c1223z.f7839a.toString() : e(c1223z.y());
        }
        sb2.append(string);
        return sb2.toString();
    }

    public final String e(Bundle bundle) {
        String strF;
        if (bundle == null) {
            return null;
        }
        if (!((C1059c4) this.f6870a).a()) {
            return bundle.toString();
        }
        StringBuilder sbN = android.support.v4.media.session.c.n("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbN.length() != 8) {
                sbN.append(", ");
            }
            sbN.append(b(str));
            sbN.append('=');
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strF = f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strF = f((Object[]) obj);
            } else {
                strF = obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbN.append(strF);
        }
        sbN.append("}]");
        return sbN.toString();
    }

    public final String f(Object[] objArr) {
        if (objArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (Object obj : objArr) {
            String strE = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (strE != null) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append(strE);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }
}
