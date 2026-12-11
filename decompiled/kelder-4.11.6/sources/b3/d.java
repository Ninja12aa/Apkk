package b3;

import F2.C;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f6352a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6353b;

    /* renamed from: c, reason: collision with root package name */
    public long f6354c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f6355d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f6356e = Long.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f6357f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public float f6358g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6359h = true;

    /* renamed from: i, reason: collision with root package name */
    public long f6360i = -1;
    public int j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f6361k = 0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6362l = false;

    /* renamed from: m, reason: collision with root package name */
    public WorkSource f6363m = null;

    public d(int i5, long j) {
        this.f6352a = 102;
        C.b(j >= 0, "intervalMillis must be greater than or equal to 0");
        this.f6353b = j;
        m.a(i5);
        this.f6352a = i5;
    }

    public final LocationRequest a() {
        int i5 = this.f6352a;
        long j = this.f6353b;
        long j6 = this.f6354c;
        if (j6 == -1) {
            j6 = j;
        } else if (i5 != 105) {
            j6 = Math.min(j6, j);
        }
        long max = Math.max(this.f6355d, this.f6353b);
        long j7 = this.f6356e;
        int i6 = this.f6357f;
        float f6 = this.f6358g;
        boolean z2 = this.f6359h;
        long j8 = this.f6360i;
        if (j8 == -1) {
            j8 = this.f6353b;
        }
        return new LocationRequest(i5, j, j6, max, Long.MAX_VALUE, j7, i6, f6, z2, j8, this.j, this.f6361k, this.f6362l, new WorkSource(this.f6363m), null);
    }

    public final void b(int i5) {
        int i6;
        boolean z2 = true;
        if (i5 != 0 && i5 != 1) {
            i6 = 2;
            if (i5 != 2) {
                z2 = false;
            }
            C.c(z2, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i6));
            this.j = i5;
        }
        i6 = i5;
        C.c(z2, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i6));
        this.j = i5;
    }

    public final void c(long j) {
        boolean z2 = true;
        if (j != -1 && j < 0) {
            z2 = false;
        }
        C.b(z2, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
        this.f6360i = j;
    }

    public final void d(long j) {
        boolean z2 = true;
        if (j != -1 && j < 0) {
            z2 = false;
        }
        C.b(z2, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
        this.f6354c = j;
    }
}
