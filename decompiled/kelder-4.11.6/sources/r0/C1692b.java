package r0;

import D2.e;
import Y2.AbstractC0465l0;
import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1692b {

    /* renamed from: a, reason: collision with root package name */
    public final int f11589a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11590b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11591c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11592d;

    public C1692b(long j, int i5, long j6, float f6) {
        this.f11590b = j;
        this.f11589a = i5;
        this.f11591c = j6;
        this.f11592d = f6;
    }

    public final LocationRequest a(String str) {
        long j = this.f11590b;
        if (Build.VERSION.SDK_INT >= 31) {
            return E.a.g(this);
        }
        Object obj = null;
        try {
            if (AbstractC0465l0.f4791a == null) {
                AbstractC0465l0.f4791a = Class.forName("android.location.LocationRequest");
            }
            Method method = AbstractC0465l0.f4792b;
            Class cls = Long.TYPE;
            if (method == null) {
                Method declaredMethod = AbstractC0465l0.f4791a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                AbstractC0465l0.f4792b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object invoke = AbstractC0465l0.f4792b.invoke(null, str, Long.valueOf(j), Float.valueOf(this.f11592d), Boolean.FALSE);
            if (invoke != null) {
                Method method2 = AbstractC0465l0.f4793c;
                Class cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = AbstractC0465l0.f4791a.getDeclaredMethod("setQuality", cls2);
                    AbstractC0465l0.f4793c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                AbstractC0465l0.f4793c.invoke(invoke, Integer.valueOf(this.f11589a));
                if (AbstractC0465l0.f4794d == null) {
                    Method declaredMethod3 = AbstractC0465l0.f4791a.getDeclaredMethod("setFastestInterval", cls);
                    AbstractC0465l0.f4794d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method3 = AbstractC0465l0.f4794d;
                long j6 = this.f11591c;
                if (j6 != -1) {
                    j = j6;
                }
                method3.invoke(invoke, Long.valueOf(j));
                obj = invoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return e.i(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1692b)) {
            return false;
        }
        C1692b c1692b = (C1692b) obj;
        return this.f11589a == c1692b.f11589a && this.f11590b == c1692b.f11590b && this.f11591c == c1692b.f11591c && Float.compare(c1692b.f11592d, this.f11592d) == 0;
    }

    public final int hashCode() {
        int i5 = this.f11589a * 31;
        long j = this.f11590b;
        int i6 = (i5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j6 = this.f11591c;
        return i6 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        long j = this.f11590b;
        if (j != Long.MAX_VALUE) {
            sb.append("@");
            v0.e.h(j, sb);
            int i5 = this.f11589a;
            if (i5 == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i5 == 102) {
                sb.append(" BALANCED");
            } else if (i5 == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        long j6 = this.f11591c;
        if (j6 != -1 && j6 < j) {
            sb.append(", minUpdateInterval=");
            v0.e.h(j6, sb);
        }
        float f6 = this.f11592d;
        if (f6 > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(f6);
        }
        if (0 > j) {
            sb.append(", maxUpdateDelay=");
            v0.e.h(0L, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
