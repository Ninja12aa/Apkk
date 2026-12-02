package i0;

import O2.M6;
import android.location.LocationRequest;
import android.os.Build;
import c0.AbstractC0748G;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1042b {

    /* renamed from: a, reason: collision with root package name */
    public final int f7703a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7704b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7705c;

    /* renamed from: d, reason: collision with root package name */
    public final float f7706d;

    public C1042b(long j, int i6, long j6, float f2) {
        this.f7704b = j;
        this.f7703a = i6;
        this.f7705c = j6;
        this.f7706d = f2;
    }

    public final LocationRequest a(String str) {
        long j = this.f7704b;
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0748G.e(this);
        }
        Class cls = Integer.TYPE;
        Object obj = null;
        try {
            if (M6.f2495a == null) {
                M6.f2495a = Class.forName("android.location.LocationRequest");
            }
            Method method = M6.f2496b;
            Class cls2 = Long.TYPE;
            if (method == null) {
                Method declaredMethod = M6.f2495a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls2, Float.TYPE, Boolean.TYPE);
                M6.f2496b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object invoke = M6.f2496b.invoke(null, str, Long.valueOf(j), Float.valueOf(this.f7706d), Boolean.FALSE);
            if (invoke != null) {
                if (M6.f2497c == null) {
                    Method declaredMethod2 = M6.f2495a.getDeclaredMethod("setQuality", cls);
                    M6.f2497c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                M6.f2497c.invoke(invoke, Integer.valueOf(this.f7703a));
                if (M6.f2498d == null) {
                    Method declaredMethod3 = M6.f2495a.getDeclaredMethod("setFastestInterval", cls2);
                    M6.f2498d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method2 = M6.f2498d;
                long j6 = this.f7705c;
                if (j6 != -1) {
                    j = j6;
                }
                method2.invoke(invoke, Long.valueOf(j));
                obj = invoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return (LocationRequest) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1042b) {
            C1042b c1042b = (C1042b) obj;
            if (this.f7703a == c1042b.f7703a && this.f7704b == c1042b.f7704b && this.f7705c == c1042b.f7705c && Float.compare(c1042b.f7706d, this.f7706d) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f7703a * 31;
        long j = this.f7704b;
        int i7 = (i6 + ((int) (j ^ (j >>> 32)))) * 31;
        long j6 = this.f7705c;
        return i7 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        long j = this.f7704b;
        if (j != Long.MAX_VALUE) {
            sb.append("@");
            AbstractC1394c.g(j, sb);
            int i6 = this.f7703a;
            if (i6 != 100) {
                if (i6 != 102) {
                    if (i6 == 104) {
                        sb.append(" LOW_POWER");
                    }
                } else {
                    sb.append(" BALANCED");
                }
            } else {
                sb.append(" HIGH_ACCURACY");
            }
        } else {
            sb.append("PASSIVE");
        }
        long j6 = this.f7705c;
        if (j6 != -1 && j6 < j) {
            sb.append(", minUpdateInterval=");
            AbstractC1394c.g(j6, sb);
        }
        float f2 = this.f7706d;
        if (f2 > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(f2);
        }
        if (0 > j) {
            sb.append(", maxUpdateDelay=");
            AbstractC1394c.g(0L, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
