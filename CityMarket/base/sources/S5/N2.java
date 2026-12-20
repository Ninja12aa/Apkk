package S5;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.V6;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N2 extends W3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f6992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L2 f6995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final L2 f6996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L2 f6997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L2 f6998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final L2 f6999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final L2 f7000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final L2 f7001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L2 f7002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final L2 f7003n;

    public N2(C1178s3 c1178s3) {
        super(c1178s3);
        this.f6992c = (char) 0;
        this.f6993d = -1L;
        this.f6995f = new L2(this, 6, false, false);
        this.f6996g = new L2(this, 6, true, false);
        this.f6997h = new L2(this, 6, false, true);
        this.f6998i = new L2(this, 5, false, false);
        this.f6999j = new L2(this, 5, true, false);
        this.f7000k = new L2(this, 5, false, true);
        this.f7001l = new L2(this, 4, false, false);
        this.f7002m = new L2(this, 3, false, false);
        this.f7003n = new L2(this, 2, false, false);
    }

    public static M2 p(String str) {
        if (str == null) {
            return null;
        }
        return new M2(str);
    }

    public static String s(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String strT = t(obj, z10);
        String strT2 = t(obj2, z10);
        String strT3 = t(obj3, z10);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strT)) {
            sb2.append(str2);
            sb2.append(strT);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strT2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strT2);
        }
        if (!TextUtils.isEmpty(strT3)) {
            sb2.append(str3);
            sb2.append(strT3);
        }
        return sb2.toString();
    }

    public static String t(Object obj, boolean z10) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return obj.toString();
            }
            Long l9 = (Long) obj;
            if (Math.abs(l9.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l9.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof M2) {
                return ((M2) obj).f6984a;
            }
            return z10 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z10 ? th.getClass().getName() : th.toString());
        String canonicalName = C1178s3.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb3.append(": ");
                    sb3.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb3.toString();
    }

    @Override // S5.W3
    public final boolean h() {
        return false;
    }

    public final L2 k() {
        return this.f6995f;
    }

    public final L2 l() {
        return this.f6998i;
    }

    public final L2 m() {
        return this.f7000k;
    }

    public final L2 n() {
        return this.f7002m;
    }

    public final L2 o() {
        return this.f7003n;
    }

    public final void q(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && Log.isLoggable(r(), i10)) {
            Log.println(i10, r(), s(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        C3247p.h(str);
        V6 v10 = this.f7124a.f7581g;
        if (v10 == null) {
            Log.println(6, r(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!v10.f7139b) {
                Log.println(6, r(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i10 >= 9) {
                i10 = 8;
            }
            v10.q(new K2(this, i10, str, obj, obj2, obj3));
        }
    }

    public final String r() {
        String str;
        synchronized (this) {
            try {
                if (this.f6994e == null) {
                    this.f7124a.f7578d.f7124a.getClass();
                    this.f6994e = "FA";
                }
                C3247p.h(this.f6994e);
                str = this.f6994e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
