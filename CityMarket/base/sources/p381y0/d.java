package p381y0;

import D0.f;
import D0.g;
import E0.C0585f;
import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: LocationRequestCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f37648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f37649g;

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Class<?> f37650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Method f37651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static Method f37652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Method f37653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Method f37654e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static Method f37655f;

        private a() {
        }
    }

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    public static class b {
        private b() {
        }

        public static LocationRequest a(d dVar) {
            LocationRequest.Builder quality = new LocationRequest.Builder(dVar.f37644b).setQuality(dVar.f37643a);
            long j10 = dVar.f37645c;
            if (j10 == -1) {
                j10 = dVar.f37644b;
            }
            return quality.setMinUpdateIntervalMillis(j10).setDurationMillis(dVar.f37646d).setMaxUpdates(dVar.f37647e).setMinUpdateDistanceMeters(dVar.f37648f).setMaxUpdateDelayMillis(dVar.f37649g).build();
        }
    }

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f37656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f37658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f37659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f37660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f37661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f37662g;

        public c(long j10) {
            f.d(j10, "intervalMillis");
            this.f37656a = j10;
            this.f37657b = MlKitException.MODEL_HASH_MISMATCH;
            this.f37658c = Long.MAX_VALUE;
            this.f37659d = Integer.MAX_VALUE;
            this.f37660e = -1L;
            this.f37661f = 0.0f;
            this.f37662g = 0L;
        }

        public c(@NonNull d dVar) {
            this.f37656a = dVar.f37644b;
            this.f37657b = dVar.f37643a;
            this.f37658c = dVar.f37646d;
            this.f37659d = dVar.f37647e;
            this.f37660e = dVar.f37645c;
            this.f37661f = dVar.f37648f;
            this.f37662g = dVar.f37649g;
        }
    }

    public d(long j10, int i10, long j11, int i11, long j12, float f10, long j13) {
        this.f37644b = j10;
        this.f37643a = i10;
        this.f37645c = j12;
        this.f37646d = j11;
        this.f37647e = i11;
        this.f37648f = f10;
        this.f37649g = j13;
    }

    @SuppressLint({"NewApi"})
    public final LocationRequest a(@NonNull String str) {
        long j10 = this.f37644b;
        if (Build.VERSION.SDK_INT >= 31) {
            return b.a(this);
        }
        Object obj = null;
        try {
            if (a.f37650a == null) {
                a.f37650a = Class.forName("android.location.LocationRequest");
            }
            if (a.f37651b == null) {
                Method declaredMethod = a.f37650a.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                a.f37651b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = a.f37651b.invoke(null, str, Long.valueOf(j10), Float.valueOf(this.f37648f), Boolean.FALSE);
            if (objInvoke != null) {
                if (a.f37652c == null) {
                    Method declaredMethod2 = a.f37650a.getDeclaredMethod("setQuality", Integer.TYPE);
                    a.f37652c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                a.f37652c.invoke(objInvoke, Integer.valueOf(this.f37643a));
                if (a.f37653d == null) {
                    Method declaredMethod3 = a.f37650a.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    a.f37653d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method = a.f37653d;
                long j11 = this.f37645c;
                if (j11 != -1) {
                    j10 = j11;
                }
                method.invoke(objInvoke, Long.valueOf(j10));
                int i10 = this.f37647e;
                if (i10 < Integer.MAX_VALUE) {
                    if (a.f37654e == null) {
                        Method declaredMethod4 = a.f37650a.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        a.f37654e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    a.f37654e.invoke(objInvoke, Integer.valueOf(i10));
                }
                long j12 = this.f37646d;
                if (j12 < Long.MAX_VALUE) {
                    if (a.f37655f == null) {
                        Method declaredMethod5 = a.f37650a.getDeclaredMethod("setExpireIn", Long.TYPE);
                        a.f37655f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    a.f37655f.invoke(objInvoke, Long.valueOf(j12));
                }
                obj = objInvoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return C0585f.i(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f37643a == dVar.f37643a && this.f37644b == dVar.f37644b && this.f37645c == dVar.f37645c && this.f37646d == dVar.f37646d && this.f37647e == dVar.f37647e && Float.compare(dVar.f37648f, this.f37648f) == 0 && this.f37649g == dVar.f37649g;
    }

    public final int hashCode() {
        int i10 = this.f37643a * 31;
        long j10 = this.f37644b;
        int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f37645c;
        return i11 + ((int) (j11 ^ (j11 >>> 32)));
    }

    @NonNull
    public final String toString() {
        StringBuilder sbN = android.support.v4.media.session.c.n("Request[");
        long j10 = this.f37644b;
        if (j10 != Long.MAX_VALUE) {
            sbN.append("@");
            g.a(j10, sbN);
            int i10 = this.f37643a;
            if (i10 == 100) {
                sbN.append(" HIGH_ACCURACY");
            } else if (i10 == 102) {
                sbN.append(" BALANCED");
            } else if (i10 == 104) {
                sbN.append(" LOW_POWER");
            }
        } else {
            sbN.append("PASSIVE");
        }
        long j11 = this.f37646d;
        if (j11 != Long.MAX_VALUE) {
            sbN.append(", duration=");
            g.a(j11, sbN);
        }
        int i11 = this.f37647e;
        if (i11 != Integer.MAX_VALUE) {
            sbN.append(", maxUpdates=");
            sbN.append(i11);
        }
        long j12 = this.f37645c;
        if (j12 != -1 && j12 < j10) {
            sbN.append(", minUpdateInterval=");
            g.a(j12, sbN);
        }
        float f10 = this.f37648f;
        if (f10 > 0.0d) {
            sbN.append(", minUpdateDistance=");
            sbN.append(f10);
        }
        long j13 = this.f37649g;
        if (j13 / 2 > j10) {
            sbN.append(", maxUpdateDelay=");
            g.a(j13, sbN);
        }
        sbN.append(']');
        return sbN.toString();
    }
}
