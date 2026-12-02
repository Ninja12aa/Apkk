package com.google.android.gms.location;

import C2.e;
import L2.i;
import L2.m;
import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.lang.reflect.Method;
import java.util.Arrays;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LocationRequest extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new F(18);

    /* renamed from: H, reason: collision with root package name */
    public int f6922H;

    /* renamed from: L, reason: collision with root package name */
    public long f6923L;

    /* renamed from: M, reason: collision with root package name */
    public long f6924M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f6925Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f6926X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f6927Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f6928Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f6929a0;

    /* renamed from: b0, reason: collision with root package name */
    public long f6930b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f6931c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int f6932d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f6933e0;

    /* renamed from: f0, reason: collision with root package name */
    public final WorkSource f6934f0;

    /* renamed from: g0, reason: collision with root package name */
    public final i f6935g0;

    public LocationRequest(int i6, long j, long j6, long j7, long j8, long j9, int i7, float f2, boolean z3, long j10, int i8, int i9, boolean z4, WorkSource workSource, i iVar) {
        this.f6922H = i6;
        if (i6 == 105) {
            this.f6923L = Long.MAX_VALUE;
        } else {
            this.f6923L = j;
        }
        this.f6924M = j6;
        this.f6925Q = j7;
        this.f6926X = j8 == Long.MAX_VALUE ? j9 : Math.min(Math.max(1L, j8 - SystemClock.elapsedRealtime()), j9);
        this.f6927Y = i7;
        this.f6928Z = f2;
        this.f6929a0 = z3;
        this.f6930b0 = j10 != -1 ? j10 : j;
        this.f6931c0 = i8;
        this.f6932d0 = i9;
        this.f6933e0 = z4;
        this.f6934f0 = workSource;
        this.f6935g0 = iVar;
    }

    public static String c(long j) {
        String sb;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = m.f1904b;
        synchronized (sb2) {
            sb2.setLength(0);
            m.a(j, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public final boolean b() {
        long j = this.f6925Q;
        if (j > 0 && (j >> 1) >= this.f6923L) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            int i6 = this.f6922H;
            if (i6 == locationRequest.f6922H) {
                if ((i6 == 105 || this.f6923L == locationRequest.f6923L) && this.f6924M == locationRequest.f6924M && b() == locationRequest.b()) {
                    if ((!b() || this.f6925Q == locationRequest.f6925Q) && this.f6926X == locationRequest.f6926X && this.f6927Y == locationRequest.f6927Y && this.f6928Z == locationRequest.f6928Z && this.f6929a0 == locationRequest.f6929a0 && this.f6931c0 == locationRequest.f6931c0 && this.f6932d0 == locationRequest.f6932d0 && this.f6933e0 == locationRequest.f6933e0 && this.f6934f0.equals(locationRequest.f6934f0) && v.k(this.f6935g0, locationRequest.f6935g0)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6922H), Long.valueOf(this.f6923L), Long.valueOf(this.f6924M), this.f6934f0});
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        i iVar;
        int intValue;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i6 = this.f6922H;
        long j = this.f6925Q;
        if (i6 == 105) {
            sb.append(T2.i.b(i6));
            if (j > 0) {
                sb.append("/");
                m.a(j, sb);
            }
        } else {
            sb.append("@");
            if (b()) {
                m.a(this.f6923L, sb);
                sb.append("/");
                m.a(j, sb);
            } else {
                m.a(this.f6923L, sb);
            }
            sb.append(" ");
            sb.append(T2.i.b(this.f6922H));
        }
        if (this.f6922H == 105 || this.f6924M != this.f6923L) {
            sb.append(", minUpdateInterval=");
            sb.append(c(this.f6924M));
        }
        if (this.f6928Z > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f6928Z);
        }
        if (this.f6922H != 105 ? this.f6930b0 != this.f6923L : this.f6930b0 != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(c(this.f6930b0));
        }
        long j6 = this.f6926X;
        if (j6 != Long.MAX_VALUE) {
            sb.append(", duration=");
            m.a(j6, sb);
        }
        int i7 = this.f6927Y;
        if (i7 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(i7);
        }
        boolean z3 = true;
        int i8 = this.f6932d0;
        if (i8 != 0) {
            sb.append(", ");
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        str2 = "THROTTLE_NEVER";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str2 = "THROTTLE_ALWAYS";
                }
            } else {
                str2 = "THROTTLE_BACKGROUND";
            }
            sb.append(str2);
        }
        int i9 = this.f6931c0;
        if (i9 != 0) {
            sb.append(", ");
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            sb.append(str);
        }
        if (this.f6929a0) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f6933e0) {
            sb.append(", bypass");
        }
        Method method = e.f696d;
        WorkSource workSource = this.f6934f0;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, null);
                v.g(invoke);
                z3 = ((Boolean) invoke).booleanValue();
            } catch (Exception e5) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e5);
            }
            if (!z3) {
                sb.append(", ");
                sb.append(workSource);
            }
            iVar = this.f6935g0;
            if (iVar != null) {
                sb.append(", impersonation=");
                sb.append(iVar);
            }
            sb.append(']');
            return sb.toString();
        }
        Method method2 = e.f695c;
        if (method2 != null) {
            try {
                Object invoke2 = method2.invoke(workSource, null);
                v.g(invoke2);
                intValue = ((Integer) invoke2).intValue();
            } catch (Exception e6) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
            }
            if (intValue != 0) {
                z3 = false;
            }
            if (!z3) {
            }
            iVar = this.f6935g0;
            if (iVar != null) {
            }
            sb.append(']');
            return sb.toString();
        }
        intValue = 0;
        if (intValue != 0) {
        }
        if (!z3) {
        }
        iVar = this.f6935g0;
        if (iVar != null) {
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f6922H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        long j = this.f6923L;
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeLong(j);
        long j6 = this.f6924M;
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeLong(j6);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f6927Y);
        float f2 = this.f6928Z;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeFloat(f2);
        AbstractC0332r8.k(parcel, 8, 8);
        parcel.writeLong(this.f6925Q);
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(this.f6929a0 ? 1 : 0);
        AbstractC0332r8.k(parcel, 10, 8);
        parcel.writeLong(this.f6926X);
        long j7 = this.f6930b0;
        AbstractC0332r8.k(parcel, 11, 8);
        parcel.writeLong(j7);
        AbstractC0332r8.k(parcel, 12, 4);
        parcel.writeInt(this.f6931c0);
        AbstractC0332r8.k(parcel, 13, 4);
        parcel.writeInt(this.f6932d0);
        AbstractC0332r8.k(parcel, 15, 4);
        parcel.writeInt(this.f6933e0 ? 1 : 0);
        AbstractC0332r8.f(parcel, 16, this.f6934f0, i6);
        AbstractC0332r8.f(parcel, 17, this.f6935g0, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
