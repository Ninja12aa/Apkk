package com.google.android.gms.internal.identity;

import N5.InterfaceC0921b;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Locale;
import p183l7.h;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends a implements InterfaceC0921b {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f17217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f17218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f17219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f17220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17223i;

    public b0(String str, int i10, short s10, double d10, double d11, float f10, long j10, int i11, int i12) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f10 <= 0.0f) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(f10).length() + 16);
            sb2.append("invalid radius: ");
            sb2.append(f10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d10 > 90.0d || d10 < -90.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d10).length() + 18);
            sb3.append("invalid latitude: ");
            sb3.append(d10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (d11 > 180.0d || d11 < -180.0d) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(d11).length() + 19);
            sb4.append("invalid longitude: ");
            sb4.append(d11);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            throw new IllegalArgumentException(h.i(new StringBuilder(String.valueOf(i10).length() + 35), "No supported transition specified: ", i10));
        }
        this.f17217c = s10;
        this.f17215a = str;
        this.f17218d = d10;
        this.f17219e = d11;
        this.f17220f = f10;
        this.f17216b = j10;
        this.f17221g = i13;
        this.f17222h = i11;
        this.f17223i = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f17220f == b0Var.f17220f && this.f17218d == b0Var.f17218d && this.f17219e == b0Var.f17219e && this.f17217c == b0Var.f17217c && this.f17221g == b0Var.f17221g) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.InterfaceC0921b
    public final String f() {
        return this.f17215a;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f17218d);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f17219e);
        return ((((Float.floatToIntBits(this.f17220f) + ((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31)) * 31) + this.f17217c) * 31) + this.f17221g;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s10 = this.f17217c;
        if (s10 != -1) {
            str = s10 != 1 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.f17215a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f17221g), Double.valueOf(this.f17218d), Double.valueOf(this.f17219e), Float.valueOf(this.f17220f), Integer.valueOf(this.f17222h / 1000), Integer.valueOf(this.f17223i), Long.valueOf(this.f17216b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 1, this.f17215a);
        c.o(parcel, 2, 8);
        parcel.writeLong(this.f17216b);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f17217c);
        c.o(parcel, 4, 8);
        parcel.writeDouble(this.f17218d);
        c.o(parcel, 5, 8);
        parcel.writeDouble(this.f17219e);
        c.o(parcel, 6, 4);
        parcel.writeFloat(this.f17220f);
        c.o(parcel, 7, 4);
        parcel.writeInt(this.f17221g);
        c.o(parcel, 8, 4);
        parcel.writeInt(this.f17222h);
        c.o(parcel, 9, 4);
        parcel.writeInt(this.f17223i);
        c.q(iP, parcel);
    }
}
