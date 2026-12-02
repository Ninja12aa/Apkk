package com.google.android.gms.location;

import a2.q;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.a0;
import com.google.android.gms.internal.location.zzd;
import m2.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new j();

    /* renamed from: b, reason: collision with root package name */
    private int f7752b;

    /* renamed from: e, reason: collision with root package name */
    private long f7753e;

    /* renamed from: f, reason: collision with root package name */
    private long f7754f;

    /* renamed from: g, reason: collision with root package name */
    private long f7755g;

    /* renamed from: h, reason: collision with root package name */
    private long f7756h;

    /* renamed from: i, reason: collision with root package name */
    private int f7757i;

    /* renamed from: j, reason: collision with root package name */
    private float f7758j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7759k;

    /* renamed from: l, reason: collision with root package name */
    private long f7760l;

    /* renamed from: m, reason: collision with root package name */
    private final int f7761m;

    /* renamed from: n, reason: collision with root package name */
    private final int f7762n;

    /* renamed from: o, reason: collision with root package name */
    private final String f7763o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f7764p;

    /* renamed from: q, reason: collision with root package name */
    private final WorkSource f7765q;

    /* renamed from: r, reason: collision with root package name */
    private final zzd f7766r;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f7767a;

        /* renamed from: b, reason: collision with root package name */
        private long f7768b;

        /* renamed from: c, reason: collision with root package name */
        private long f7769c;

        /* renamed from: d, reason: collision with root package name */
        private long f7770d;

        /* renamed from: e, reason: collision with root package name */
        private long f7771e;

        /* renamed from: f, reason: collision with root package name */
        private int f7772f;

        /* renamed from: g, reason: collision with root package name */
        private float f7773g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7774h;

        /* renamed from: i, reason: collision with root package name */
        private long f7775i;

        /* renamed from: j, reason: collision with root package name */
        private int f7776j;

        /* renamed from: k, reason: collision with root package name */
        private int f7777k;

        /* renamed from: l, reason: collision with root package name */
        private String f7778l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f7779m;

        /* renamed from: n, reason: collision with root package name */
        private WorkSource f7780n;

        /* renamed from: o, reason: collision with root package name */
        private zzd f7781o;

        public a(LocationRequest locationRequest) {
            this.f7767a = locationRequest.C0();
            this.f7768b = locationRequest.w0();
            this.f7769c = locationRequest.B0();
            this.f7770d = locationRequest.y0();
            this.f7771e = locationRequest.u0();
            this.f7772f = locationRequest.z0();
            this.f7773g = locationRequest.A0();
            this.f7774h = locationRequest.F0();
            this.f7775i = locationRequest.x0();
            this.f7776j = locationRequest.v0();
            this.f7777k = locationRequest.K0();
            this.f7778l = locationRequest.N0();
            this.f7779m = locationRequest.O0();
            this.f7780n = locationRequest.L0();
            this.f7781o = locationRequest.M0();
        }

        public LocationRequest a() {
            int i6 = this.f7767a;
            long j6 = this.f7768b;
            long j7 = this.f7769c;
            if (j7 == -1) {
                j7 = j6;
            } else if (i6 != 105) {
                j7 = Math.min(j7, j6);
            }
            long max = Math.max(this.f7770d, this.f7768b);
            long j8 = this.f7771e;
            int i7 = this.f7772f;
            float f6 = this.f7773g;
            boolean z6 = this.f7774h;
            long j9 = this.f7775i;
            if (j9 == -1) {
                j9 = this.f7768b;
            }
            return new LocationRequest(i6, j6, j7, max, Long.MAX_VALUE, j8, i7, f6, z6, j9, this.f7776j, this.f7777k, this.f7778l, this.f7779m, new WorkSource(this.f7780n), this.f7781o);
        }

        public a b(int i6) {
            p.a(i6);
            this.f7776j = i6;
            return this;
        }

        public a c(long j6) {
            boolean z6 = true;
            if (j6 != -1 && j6 < 0) {
                z6 = false;
            }
            t1.e.b(z6, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.f7775i = j6;
            return this;
        }

        public a d(boolean z6) {
            this.f7774h = z6;
            return this;
        }

        public final a e(boolean z6) {
            this.f7779m = z6;
            return this;
        }

        public final a f(String str) {
            if (Build.VERSION.SDK_INT < 30) {
                this.f7778l = str;
            }
            return this;
        }

        public final a g(int i6) {
            int i7;
            boolean z6;
            if (i6 != 0 && i6 != 1) {
                i7 = 2;
                if (i6 == 2) {
                    z6 = true;
                    i6 = 2;
                } else {
                    i7 = i6;
                    z6 = false;
                }
            } else {
                i7 = i6;
                z6 = true;
            }
            t1.e.c(z6, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i6));
            this.f7777k = i7;
            return this;
        }

        public final a h(WorkSource workSource) {
            this.f7780n = workSource;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationRequest(int i6, long j6, long j7, long j8, long j9, long j10, int i7, float f6, boolean z6, long j11, int i8, int i9, String str, boolean z7, WorkSource workSource, zzd zzdVar) {
        long min;
        this.f7752b = i6;
        this.f7753e = j6;
        this.f7754f = j7;
        this.f7755g = j8;
        if (j9 == Long.MAX_VALUE) {
            min = j10;
        } else {
            min = Math.min(Math.max(1L, j9 - SystemClock.elapsedRealtime()), j10);
        }
        this.f7756h = min;
        this.f7757i = i7;
        this.f7758j = f6;
        this.f7759k = z6;
        this.f7760l = j11 != -1 ? j11 : j6;
        this.f7761m = i8;
        this.f7762n = i9;
        this.f7763o = str;
        this.f7764p = z7;
        this.f7765q = workSource;
        this.f7766r = zzdVar;
    }

    private static String P0(long j6) {
        if (j6 == Long.MAX_VALUE) {
            return "∞";
        }
        return a0.a(j6);
    }

    public static LocationRequest t0() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    public float A0() {
        return this.f7758j;
    }

    public long B0() {
        return this.f7754f;
    }

    public int C0() {
        return this.f7752b;
    }

    public boolean D0() {
        long j6 = this.f7755g;
        if (j6 > 0 && (j6 >> 1) >= this.f7753e) {
            return true;
        }
        return false;
    }

    public boolean E0() {
        if (this.f7752b == 105) {
            return true;
        }
        return false;
    }

    public boolean F0() {
        return this.f7759k;
    }

    public LocationRequest G0(long j6) {
        boolean z6;
        if (j6 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.c(z6, "illegal fastest interval: %d", Long.valueOf(j6));
        this.f7754f = j6;
        return this;
    }

    public LocationRequest H0(long j6) {
        boolean z6;
        if (j6 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "intervalMillis must be greater than or equal to 0");
        long j7 = this.f7754f;
        long j8 = this.f7753e;
        if (j7 == j8 / 6) {
            this.f7754f = j6 / 6;
        }
        if (this.f7760l == j8) {
            this.f7760l = j6;
        }
        this.f7753e = j6;
        return this;
    }

    public LocationRequest I0(long j6) {
        boolean z6;
        if (j6 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.c(z6, "illegal max wait time: %d", Long.valueOf(j6));
        this.f7755g = j6;
        return this;
    }

    public LocationRequest J0(int i6) {
        m2.d.a(i6);
        this.f7752b = i6;
        return this;
    }

    public final int K0() {
        return this.f7762n;
    }

    public final WorkSource L0() {
        return this.f7765q;
    }

    public final zzd M0() {
        return this.f7766r;
    }

    public final String N0() {
        return this.f7763o;
    }

    public final boolean O0() {
        return this.f7764p;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f7752b == locationRequest.f7752b && ((E0() || this.f7753e == locationRequest.f7753e) && this.f7754f == locationRequest.f7754f && D0() == locationRequest.D0() && ((!D0() || this.f7755g == locationRequest.f7755g) && this.f7756h == locationRequest.f7756h && this.f7757i == locationRequest.f7757i && this.f7758j == locationRequest.f7758j && this.f7759k == locationRequest.f7759k && this.f7761m == locationRequest.f7761m && this.f7762n == locationRequest.f7762n && this.f7764p == locationRequest.f7764p && this.f7765q.equals(locationRequest.f7765q) && t1.d.a(this.f7763o, locationRequest.f7763o) && t1.d.a(this.f7766r, locationRequest.f7766r)))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7752b), Long.valueOf(this.f7753e), Long.valueOf(this.f7754f), this.f7765q);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (E0()) {
            sb.append(m2.d.b(this.f7752b));
        } else {
            sb.append("@");
            if (D0()) {
                a0.b(this.f7753e, sb);
                sb.append("/");
                a0.b(this.f7755g, sb);
            } else {
                a0.b(this.f7753e, sb);
            }
            sb.append(" ");
            sb.append(m2.d.b(this.f7752b));
        }
        if (E0() || this.f7754f != this.f7753e) {
            sb.append(", minUpdateInterval=");
            sb.append(P0(this.f7754f));
        }
        if (this.f7758j > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f7758j);
        }
        if (!E0() ? this.f7760l != this.f7753e : this.f7760l != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(P0(this.f7760l));
        }
        if (this.f7756h != Long.MAX_VALUE) {
            sb.append(", duration=");
            a0.b(this.f7756h, sb);
        }
        if (this.f7757i != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f7757i);
        }
        if (this.f7762n != 0) {
            sb.append(", ");
            sb.append(m2.h.a(this.f7762n));
        }
        if (this.f7761m != 0) {
            sb.append(", ");
            sb.append(p.b(this.f7761m));
        }
        if (this.f7759k) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f7764p) {
            sb.append(", bypass");
        }
        if (this.f7763o != null) {
            sb.append(", moduleId=");
            sb.append(this.f7763o);
        }
        if (!q.d(this.f7765q)) {
            sb.append(", ");
            sb.append(this.f7765q);
        }
        if (this.f7766r != null) {
            sb.append(", impersonation=");
            sb.append(this.f7766r);
        }
        sb.append(']');
        return sb.toString();
    }

    public long u0() {
        return this.f7756h;
    }

    public int v0() {
        return this.f7761m;
    }

    public long w0() {
        return this.f7753e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, C0());
        u1.b.q(parcel, 2, w0());
        u1.b.q(parcel, 3, B0());
        u1.b.m(parcel, 6, z0());
        u1.b.j(parcel, 7, A0());
        u1.b.q(parcel, 8, y0());
        u1.b.c(parcel, 9, F0());
        u1.b.q(parcel, 10, u0());
        u1.b.q(parcel, 11, x0());
        u1.b.m(parcel, 12, v0());
        u1.b.m(parcel, 13, this.f7762n);
        u1.b.v(parcel, 14, this.f7763o, false);
        u1.b.c(parcel, 15, this.f7764p);
        u1.b.t(parcel, 16, this.f7765q, i6, false);
        u1.b.t(parcel, 17, this.f7766r, i6, false);
        u1.b.b(parcel, a7);
    }

    public long x0() {
        return this.f7760l;
    }

    public long y0() {
        return this.f7755g;
    }

    public int z0() {
        return this.f7757i;
    }
}
