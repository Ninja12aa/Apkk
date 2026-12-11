package com.google.android.gms.location;

import F2.C;
import G2.a;
import L2.f;
import U2.m;
import U2.r;
import U2.x;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LocationRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new x(26);

    /* renamed from: S, reason: collision with root package name */
    public int f7973S;

    /* renamed from: T, reason: collision with root package name */
    public long f7974T;

    /* renamed from: U, reason: collision with root package name */
    public long f7975U;

    /* renamed from: V, reason: collision with root package name */
    public final long f7976V;

    /* renamed from: W, reason: collision with root package name */
    public final long f7977W;

    /* renamed from: X, reason: collision with root package name */
    public final int f7978X;

    /* renamed from: Y, reason: collision with root package name */
    public float f7979Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f7980Z;

    /* renamed from: a0, reason: collision with root package name */
    public long f7981a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f7982b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f7983c0;

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f7984d0;

    /* renamed from: e0, reason: collision with root package name */
    public final WorkSource f7985e0;

    /* renamed from: f0, reason: collision with root package name */
    public final m f7986f0;

    public LocationRequest(int i5, long j, long j6, long j7, long j8, long j9, int i6, float f6, boolean z2, long j10, int i7, int i8, boolean z6, WorkSource workSource, m mVar) {
        this.f7973S = i5;
        if (i5 == 105) {
            this.f7974T = Long.MAX_VALUE;
        } else {
            this.f7974T = j;
        }
        this.f7975U = j6;
        this.f7976V = j7;
        this.f7977W = j8 == Long.MAX_VALUE ? j9 : Math.min(Math.max(1L, j8 - SystemClock.elapsedRealtime()), j9);
        this.f7978X = i6;
        this.f7979Y = f6;
        this.f7980Z = z2;
        this.f7981a0 = j10 != -1 ? j10 : j;
        this.f7982b0 = i7;
        this.f7983c0 = i8;
        this.f7984d0 = z6;
        this.f7985e0 = workSource;
        this.f7986f0 = mVar;
    }

    public static String b(long j) {
        String sb;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = r.f3179b;
        synchronized (sb2) {
            sb2.setLength(0);
            r.a(j, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public final boolean a() {
        long j = this.f7976V;
        return j > 0 && (j >> 1) >= this.f7974T;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i5 = this.f7973S;
        if (i5 != locationRequest.f7973S) {
            return false;
        }
        if ((i5 == 105 || this.f7974T == locationRequest.f7974T) && this.f7975U == locationRequest.f7975U && a() == locationRequest.a()) {
            return (!a() || this.f7976V == locationRequest.f7976V) && this.f7977W == locationRequest.f7977W && this.f7978X == locationRequest.f7978X && this.f7979Y == locationRequest.f7979Y && this.f7980Z == locationRequest.f7980Z && this.f7982b0 == locationRequest.f7982b0 && this.f7983c0 == locationRequest.f7983c0 && this.f7984d0 == locationRequest.f7984d0 && this.f7985e0.equals(locationRequest.f7985e0) && C.l(this.f7986f0, locationRequest.f7986f0);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7973S), Long.valueOf(this.f7974T), Long.valueOf(this.f7975U), this.f7985e0});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i5 = this.f7973S;
        boolean z2 = i5 == 105;
        long j = this.f7976V;
        if (z2) {
            sb.append(b3.m.b(i5));
            if (j > 0) {
                sb.append("/");
                r.a(j, sb);
            }
        } else {
            sb.append("@");
            if (a()) {
                r.a(this.f7974T, sb);
                sb.append("/");
                r.a(j, sb);
            } else {
                r.a(this.f7974T, sb);
            }
            sb.append(" ");
            sb.append(b3.m.b(this.f7973S));
        }
        if (this.f7973S == 105 || this.f7975U != this.f7974T) {
            sb.append(", minUpdateInterval=");
            sb.append(b(this.f7975U));
        }
        if (this.f7979Y > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f7979Y);
        }
        if (!(this.f7973S == 105) ? this.f7981a0 != this.f7974T : this.f7981a0 != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(b(this.f7981a0));
        }
        long j6 = this.f7977W;
        if (j6 != Long.MAX_VALUE) {
            sb.append(", duration=");
            r.a(j6, sb);
        }
        int i6 = this.f7978X;
        if (i6 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(i6);
        }
        int i7 = this.f7983c0;
        if (i7 != 0) {
            sb.append(", ");
            if (i7 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i7 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i7 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "THROTTLE_NEVER";
            }
            sb.append(str);
        }
        int i8 = this.f7982b0;
        if (i8 != 0) {
            sb.append(", ");
            sb.append(b3.m.c(i8));
        }
        if (this.f7980Z) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f7984d0) {
            sb.append(", bypass");
        }
        WorkSource workSource = this.f7985e0;
        if (!f.b(workSource)) {
            sb.append(", ");
            sb.append(workSource);
        }
        m mVar = this.f7986f0;
        if (mVar != null) {
            sb.append(", impersonation=");
            sb.append(mVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        int i6 = this.f7973S;
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(i6);
        long j = this.f7974T;
        AbstractC0359z.k(parcel, 2, 8);
        parcel.writeLong(j);
        long j6 = this.f7975U;
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(j6);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(this.f7978X);
        float f6 = this.f7979Y;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(f6);
        AbstractC0359z.k(parcel, 8, 8);
        parcel.writeLong(this.f7976V);
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(this.f7980Z ? 1 : 0);
        AbstractC0359z.k(parcel, 10, 8);
        parcel.writeLong(this.f7977W);
        long j7 = this.f7981a0;
        AbstractC0359z.k(parcel, 11, 8);
        parcel.writeLong(j7);
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeInt(this.f7982b0);
        AbstractC0359z.k(parcel, 13, 4);
        parcel.writeInt(this.f7983c0);
        AbstractC0359z.k(parcel, 15, 4);
        parcel.writeInt(this.f7984d0 ? 1 : 0);
        AbstractC0359z.g(parcel, 16, this.f7985e0, i5);
        AbstractC0359z.g(parcel, 17, this.f7986f0, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
