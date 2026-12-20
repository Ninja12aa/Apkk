package com.google.android.gms.location;

import K6.C;
import N5.p;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.support.v4.media.session.c;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.d0;
import com.google.mlkit.common.MlKitException;
import com.medallia.digital.mobilesdk.C2527f4;
import com.medallia.digital.mobilesdk.W0;
import java.lang.reflect.Method;
import java.util.Arrays;
import p275r5.C3246o;
import p275r5.C3247p;
import p370x5.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends p291s5.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f19388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f19395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f19398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WorkSource f19399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ClientIdentity f19400n;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f19402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f19403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f19404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f19405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f19406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f19407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f19408h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f19409i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f19410j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f19411k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f19412l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public WorkSource f19413m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final ClientIdentity f19414n;

        public a(int i10, long j10) {
            this(j10);
            C.f(i10);
            this.f19401a = i10;
        }

        public a(long j10) {
            this.f19401a = MlKitException.MODEL_HASH_MISMATCH;
            this.f19403c = -1L;
            this.f19404d = 0L;
            this.f19405e = Long.MAX_VALUE;
            this.f19406f = Integer.MAX_VALUE;
            this.f19407g = 0.0f;
            this.f19408h = true;
            this.f19409i = -1L;
            this.f19410j = 0;
            this.f19411k = 0;
            this.f19412l = false;
            this.f19413m = null;
            this.f19414n = null;
            c(j10);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0092  */
        public a(@NonNull LocationRequest locationRequest) {
            int i10;
            boolean z10;
            this(locationRequest.f19387a, locationRequest.f19388b);
            long j10 = locationRequest.f19389c;
            C3247p.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", j10 == -1 || j10 >= 0);
            this.f19403c = j10;
            long j11 = locationRequest.f19390d;
            C3247p.a("maxUpdateDelayMillis must be greater than or equal to 0", j11 >= 0);
            this.f19404d = j11;
            long j12 = locationRequest.f19391e;
            C3247p.a("durationMillis must be greater than 0", j12 > 0);
            this.f19405e = j12;
            int i11 = locationRequest.f19392f;
            C3247p.a("maxUpdates must be greater than 0", i11 > 0);
            this.f19406f = i11;
            e(locationRequest.f19393g);
            this.f19408h = locationRequest.f19394h;
            d(locationRequest.f19395i);
            b(locationRequest.f19396j);
            int i12 = locationRequest.f19397k;
            if (i12 != 0 && i12 != 1) {
                i10 = 2;
                if (i12 != 2) {
                    i10 = i12;
                    z10 = false;
                }
                C3247p.c(z10, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                this.f19411k = i12;
                this.f19412l = locationRequest.f19398l;
                this.f19413m = locationRequest.f19399m;
                ClientIdentity clientIdentity = locationRequest.f19400n;
                C3247p.b(clientIdentity != null || clientIdentity.f17199f == null);
                this.f19414n = clientIdentity;
            }
            i10 = i12;
            z10 = true;
            C3247p.c(z10, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
            this.f19411k = i12;
            this.f19412l = locationRequest.f19398l;
            this.f19413m = locationRequest.f19399m;
            ClientIdentity clientIdentity2 = locationRequest.f19400n;
            C3247p.b(clientIdentity2 != null || clientIdentity2.f17199f == null);
            this.f19414n = clientIdentity2;
        }

        @NonNull
        public final LocationRequest a() {
            int i10 = this.f19401a;
            long j10 = this.f19402b;
            long jMin = this.f19403c;
            if (jMin == -1) {
                jMin = j10;
            } else if (i10 != 105) {
                jMin = Math.min(jMin, j10);
            }
            long jMax = Math.max(this.f19404d, this.f19402b);
            long j11 = this.f19405e;
            int i11 = this.f19406f;
            float f10 = this.f19407g;
            boolean z10 = this.f19408h;
            long j12 = this.f19409i;
            return new LocationRequest(i10, j10, jMin, jMax, Long.MAX_VALUE, j11, i11, f10, z10, j12 == -1 ? this.f19402b : j12, this.f19410j, this.f19411k, this.f19412l, new WorkSource(this.f19413m), this.f19414n);
        }

        @NonNull
        public final void b(int i10) {
            int i11;
            boolean z10 = true;
            if (i10 == 0 || i10 == 1) {
                i11 = i10;
            } else {
                i11 = 2;
                if (i10 != 2) {
                    z10 = false;
                    i11 = i10;
                }
            }
            C3247p.c(z10, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i11));
            this.f19410j = i10;
        }

        @NonNull
        public final void c(long j10) {
            C3247p.a("intervalMillis must be greater than or equal to 0", j10 >= 0);
            this.f19402b = j10;
        }

        @NonNull
        public final void d(long j10) {
            boolean z10 = true;
            if (j10 != -1 && j10 < 0) {
                z10 = false;
            }
            C3247p.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z10);
            this.f19409i = j10;
        }

        @NonNull
        public final void e(float f10) {
            C3247p.a("minUpdateDistanceMeters must be greater than or equal to 0", f10 >= 0.0f);
            this.f19407g = f10;
        }
    }

    @Deprecated
    public LocationRequest() {
        this(MlKitException.MODEL_HASH_MISMATCH, C2527f4.b.f24737c, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, C2527f4.b.f24737c, 0, 0, false, new WorkSource(), null);
    }

    public LocationRequest(int i10, long j10, long j11, long j12, long j13, long j14, int i11, float f10, boolean z10, long j15, int i12, int i13, boolean z11, WorkSource workSource, ClientIdentity clientIdentity) {
        long j16;
        this.f19387a = i10;
        if (i10 == 105) {
            this.f19388b = Long.MAX_VALUE;
            j16 = j10;
        } else {
            j16 = j10;
            this.f19388b = j16;
        }
        this.f19389c = j11;
        this.f19390d = j12;
        this.f19391e = j13 == Long.MAX_VALUE ? j14 : Math.min(Math.max(1L, j13 - SystemClock.elapsedRealtime()), j14);
        this.f19392f = i11;
        this.f19393g = f10;
        this.f19394h = z10;
        this.f19395i = j15 != -1 ? j15 : j16;
        this.f19396j = i12;
        this.f19397k = i13;
        this.f19398l = z11;
        this.f19399m = workSource;
        this.f19400n = clientIdentity;
    }

    @NonNull
    @Deprecated
    public static LocationRequest t() {
        return new LocationRequest(MlKitException.MODEL_HASH_MISMATCH, C2527f4.b.f24737c, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, C2527f4.b.f24737c, 0, 0, false, new WorkSource(), null);
    }

    public static String z(long j10) {
        String string;
        if (j10 == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = d0.f17228b;
        synchronized (sb2) {
            sb2.setLength(0);
            d0.a(j10, sb2);
            string = sb2.toString();
        }
        return string;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            int i10 = this.f19387a;
            if (i10 == locationRequest.f19387a && ((i10 == 105 || this.f19388b == locationRequest.f19388b) && this.f19389c == locationRequest.f19389c && v() == locationRequest.v() && ((!v() || this.f19390d == locationRequest.f19390d) && this.f19391e == locationRequest.f19391e && this.f19392f == locationRequest.f19392f && this.f19393g == locationRequest.f19393g && this.f19394h == locationRequest.f19394h && this.f19396j == locationRequest.f19396j && this.f19397k == locationRequest.f19397k && this.f19398l == locationRequest.f19398l && this.f19399m.equals(locationRequest.f19399m) && C3246o.a(this.f19400n, locationRequest.f19400n)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19387a), Long.valueOf(this.f19388b), Long.valueOf(this.f19389c), this.f19399m});
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0155  */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @NonNull
    public final String toString() {
        Method method;
        int iIntValue;
        String str;
        String str2;
        StringBuilder sbN = c.n("Request[");
        int i10 = this.f19387a;
        boolean zBooleanValue = false;
        if (i10 == 105) {
            sbN.append(C.g(i10));
            if (this.f19390d > 0) {
                sbN.append(W0.f24417c);
                d0.a(this.f19390d, sbN);
            }
        } else {
            sbN.append("@");
            if (v()) {
                d0.a(this.f19388b, sbN);
                sbN.append(W0.f24417c);
                d0.a(this.f19390d, sbN);
            } else {
                d0.a(this.f19388b, sbN);
            }
            sbN.append(" ");
            sbN.append(C.g(this.f19387a));
        }
        if (this.f19387a == 105 || this.f19389c != this.f19388b) {
            sbN.append(", minUpdateInterval=");
            sbN.append(z(this.f19389c));
        }
        if (this.f19393g > 0.0d) {
            sbN.append(", minUpdateDistance=");
            sbN.append(this.f19393g);
        }
        if (!(this.f19387a == 105) ? this.f19395i != this.f19388b : this.f19395i != Long.MAX_VALUE) {
            sbN.append(", maxUpdateAge=");
            sbN.append(z(this.f19395i));
        }
        long j10 = this.f19391e;
        if (j10 != Long.MAX_VALUE) {
            sbN.append(", duration=");
            d0.a(j10, sbN);
        }
        int i11 = this.f19392f;
        if (i11 != Integer.MAX_VALUE) {
            sbN.append(", maxUpdates=");
            sbN.append(i11);
        }
        int i12 = this.f19397k;
        if (i12 != 0) {
            sbN.append(", ");
            if (i12 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i12 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i12 != 2) {
                    throw new IllegalArgumentException();
                }
                str2 = "THROTTLE_NEVER";
            }
            sbN.append(str2);
        }
        int i13 = this.f19396j;
        if (i13 != 0) {
            sbN.append(", ");
            if (i13 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i13 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i13 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sbN.append(str);
        }
        if (this.f19394h) {
            sbN.append(", waitForAccurateLocation");
        }
        if (this.f19398l) {
            sbN.append(", bypass");
        }
        Method method2 = h.f37355d;
        WorkSource workSource = this.f19399m;
        if (method2 != null) {
            try {
                Object objInvoke = method2.invoke(workSource, null);
                C3247p.h(objInvoke);
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
            } catch (Exception e10) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e10);
                method = h.f37354c;
                if (method != null) {
                    try {
                        Object objInvoke2 = method.invoke(workSource, null);
                        C3247p.h(objInvoke2);
                        iIntValue = ((Integer) objInvoke2).intValue();
                    } catch (Exception e11) {
                        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                if (iIntValue == 0) {
                    zBooleanValue = true;
                }
            }
        } else {
            method = h.f37354c;
            if (method != null) {
                Object objInvoke3 = method.invoke(workSource, null);
                C3247p.h(objInvoke3);
                iIntValue = ((Integer) objInvoke3).intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue) {
            sbN.append(", ");
            sbN.append(workSource);
        }
        ClientIdentity clientIdentity = this.f19400n;
        if (clientIdentity != null) {
            sbN.append(", impersonation=");
            sbN.append(clientIdentity);
        }
        sbN.append(']');
        return sbN.toString();
    }

    public final boolean v() {
        long j10 = this.f19390d;
        return j10 > 0 && (j10 >> 1) >= this.f19388b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        int i11 = this.f19387a;
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        long j10 = this.f19388b;
        p291s5.c.o(parcel, 2, 8);
        parcel.writeLong(j10);
        long j11 = this.f19389c;
        p291s5.c.o(parcel, 3, 8);
        parcel.writeLong(j11);
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(this.f19392f);
        float f10 = this.f19393g;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeFloat(f10);
        long j12 = this.f19390d;
        p291s5.c.o(parcel, 8, 8);
        parcel.writeLong(j12);
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(this.f19394h ? 1 : 0);
        p291s5.c.o(parcel, 10, 8);
        parcel.writeLong(this.f19391e);
        long j13 = this.f19395i;
        p291s5.c.o(parcel, 11, 8);
        parcel.writeLong(j13);
        p291s5.c.o(parcel, 12, 4);
        parcel.writeInt(this.f19396j);
        p291s5.c.o(parcel, 13, 4);
        parcel.writeInt(this.f19397k);
        p291s5.c.o(parcel, 15, 4);
        parcel.writeInt(this.f19398l ? 1 : 0);
        p291s5.c.i(parcel, 16, this.f19399m, i10);
        p291s5.c.i(parcel, 17, this.f19400n, i10);
        p291s5.c.q(iP, parcel);
    }

    @NonNull
    @Deprecated
    public final void x(long j10) {
        C3247p.c(j10 >= 0, "illegal fastest interval: %d", Long.valueOf(j10));
        this.f19389c = j10;
    }

    @NonNull
    @Deprecated
    public final void y(long j10) {
        C3247p.a("intervalMillis must be greater than or equal to 0", j10 >= 0);
        long j11 = this.f19389c;
        long j12 = this.f19388b;
        if (j11 == j12 / 6) {
            this.f19389c = j10 / 6;
        }
        if (this.f19395i == j12) {
            this.f19395i = j10;
        }
        this.f19388b = j10;
    }
}
