package g3;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class X extends AbstractC1416x0 {

    /* renamed from: U, reason: collision with root package name */
    public char f9392U;

    /* renamed from: V, reason: collision with root package name */
    public long f9393V;

    /* renamed from: W, reason: collision with root package name */
    public String f9394W;

    /* renamed from: X, reason: collision with root package name */
    public final V f9395X;

    /* renamed from: Y, reason: collision with root package name */
    public final V f9396Y;

    /* renamed from: Z, reason: collision with root package name */
    public final V f9397Z;

    /* renamed from: a0, reason: collision with root package name */
    public final V f9398a0;

    /* renamed from: b0, reason: collision with root package name */
    public final V f9399b0;

    /* renamed from: c0, reason: collision with root package name */
    public final V f9400c0;

    /* renamed from: d0, reason: collision with root package name */
    public final V f9401d0;

    /* renamed from: e0, reason: collision with root package name */
    public final V f9402e0;

    /* renamed from: f0, reason: collision with root package name */
    public final V f9403f0;

    public X(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9392U = (char) 0;
        this.f9393V = -1L;
        this.f9395X = new V(this, 6, false, false);
        this.f9396Y = new V(this, 6, true, false);
        this.f9397Z = new V(this, 6, false, true);
        this.f9398a0 = new V(this, 5, false, false);
        this.f9399b0 = new V(this, 5, true, false);
        this.f9400c0 = new V(this, 5, false, true);
        this.f9401d0 = new V(this, 4, false, false);
        this.f9402e0 = new V(this, 3, false, false);
        this.f9403f0 = new V(this, 2, false, false);
    }

    public static W K(String str) {
        if (str == null) {
            return null;
        }
        return new W(str);
    }

    public static String N(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String O5 = O(obj, z2);
        String O6 = O(obj2, z2);
        String O7 = O(obj3, z2);
        StringBuilder sb = new StringBuilder();
        String str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (str == null) {
            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(O5)) {
            sb.append(str2);
            sb.append(O5);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(O6)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(O6);
        }
        if (!TextUtils.isEmpty(O7)) {
            sb.append(str3);
            sb.append(O7);
        }
        return sb.toString();
    }

    public static String O(Object obj, boolean z2) {
        int lastIndexOf;
        String className;
        int lastIndexOf2;
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (obj == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z2) {
                return obj.toString();
            }
            Long l6 = (Long) obj;
            if (Math.abs(l6.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l6.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            int length = String.valueOf(round).length();
            if (charAt == '-') {
                str = "-";
            }
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(round2).length());
            sb.append(str);
            sb.append(round);
            sb.append("...");
            sb.append(str);
            sb.append(round2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof W ? ((W) obj).f9378a : z2 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z2 ? th.getClass().getName() : th.toString());
        String canonicalName = C1396q0.class.getCanonicalName();
        String substring = (TextUtils.isEmpty(canonicalName) || (lastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : canonicalName.substring(0, lastIndexOf);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length2 = stackTrace.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (lastIndexOf2 = className.lastIndexOf(46)) == -1) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : className.substring(0, lastIndexOf2)).equals(substring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
            i5++;
        }
        return sb2.toString();
    }

    @Override // g3.AbstractC1416x0
    public final boolean D() {
        return false;
    }

    public final V G() {
        return this.f9395X;
    }

    public final V H() {
        return this.f9398a0;
    }

    public final V I() {
        return this.f9402e0;
    }

    public final V J() {
        return this.f9403f0;
    }

    public final void L(int i5, boolean z2, boolean z6, String str, Object obj, Object obj2, Object obj3) {
        if (!z2 && Log.isLoggable(M(), i5)) {
            Log.println(i5, M(), N(false, str, obj, obj2, obj3));
        }
        if (z6 || i5 < 5) {
            return;
        }
        F2.C.h(str);
        C1390o0 c1390o0 = ((C1396q0) this.f2277S).f9714Y;
        if (c1390o0 == null) {
            Log.println(6, M(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!c1390o0.f9805T) {
                Log.println(6, M(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i5 >= 9) {
                i5 = 8;
            }
            c1390o0.L(new U(this, i5, str, obj, obj2, obj3));
        }
    }

    public final String M() {
        String str;
        synchronized (this) {
            try {
                if (this.f9394W == null) {
                    ((C1396q0) ((C1396q0) this.f2277S).f9711V.f2277S).getClass();
                    this.f9394W = "FA";
                }
                F2.C.h(this.f9394W);
                str = this.f9394W;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
