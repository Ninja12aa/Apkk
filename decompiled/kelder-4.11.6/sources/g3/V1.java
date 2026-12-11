package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class V1 extends G2.a {
    public static final Parcelable.Creator<V1> CREATOR = new C1409v(6);

    /* renamed from: S, reason: collision with root package name */
    public final String f9349S;

    /* renamed from: T, reason: collision with root package name */
    public final String f9350T;

    /* renamed from: U, reason: collision with root package name */
    public final String f9351U;

    /* renamed from: V, reason: collision with root package name */
    public final String f9352V;

    /* renamed from: W, reason: collision with root package name */
    public final long f9353W;

    /* renamed from: X, reason: collision with root package name */
    public final long f9354X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f9355Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f9356Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f9357a0;

    /* renamed from: b0, reason: collision with root package name */
    public final long f9358b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f9359c0;

    /* renamed from: d0, reason: collision with root package name */
    public final long f9360d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f9361e0;

    /* renamed from: f0, reason: collision with root package name */
    public final boolean f9362f0;

    /* renamed from: g0, reason: collision with root package name */
    public final boolean f9363g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Boolean f9364h0;

    /* renamed from: i0, reason: collision with root package name */
    public final long f9365i0;

    /* renamed from: j0, reason: collision with root package name */
    public final List f9366j0;

    /* renamed from: k0, reason: collision with root package name */
    public final String f9367k0;

    /* renamed from: l0, reason: collision with root package name */
    public final String f9368l0;
    public final String m0;

    /* renamed from: n0, reason: collision with root package name */
    public final boolean f9369n0;

    /* renamed from: o0, reason: collision with root package name */
    public final long f9370o0;
    public final int p0;
    public final String q0;

    /* renamed from: r0, reason: collision with root package name */
    public final int f9371r0;

    /* renamed from: s0, reason: collision with root package name */
    public final long f9372s0;

    /* renamed from: t0, reason: collision with root package name */
    public final String f9373t0;

    /* renamed from: u0, reason: collision with root package name */
    public final String f9374u0;

    /* renamed from: v0, reason: collision with root package name */
    public final long f9375v0;

    /* renamed from: w0, reason: collision with root package name */
    public final int f9376w0;

    /* renamed from: x0, reason: collision with root package name */
    public final long f9377x0;

    public V1(String str, String str2, String str3, long j, String str4, long j6, long j7, String str5, boolean z2, boolean z6, String str6, long j8, int i5, boolean z7, boolean z8, Boolean bool, long j9, List list, String str7, String str8, String str9, boolean z9, long j10, int i6, String str10, int i7, long j11, String str11, String str12, long j12, int i8, long j13) {
        F2.C.e(str);
        this.f9349S = str;
        this.f9350T = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f9351U = str3;
        this.f9358b0 = j;
        this.f9352V = str4;
        this.f9353W = j6;
        this.f9354X = j7;
        this.f9355Y = str5;
        this.f9356Z = z2;
        this.f9357a0 = z6;
        this.f9359c0 = str6;
        this.f9360d0 = j8;
        this.f9361e0 = i5;
        this.f9362f0 = z7;
        this.f9363g0 = z8;
        this.f9364h0 = bool;
        this.f9365i0 = j9;
        this.f9366j0 = list;
        this.f9367k0 = str7;
        this.f9368l0 = str8;
        this.m0 = str9;
        this.f9369n0 = z9;
        this.f9370o0 = j10;
        this.p0 = i6;
        this.q0 = str10;
        this.f9371r0 = i7;
        this.f9372s0 = j11;
        this.f9373t0 = str11;
        this.f9374u0 = str12;
        this.f9375v0 = j12;
        this.f9376w0 = i8;
        this.f9377x0 = j13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f9349S);
        AbstractC0359z.h(parcel, 3, this.f9350T);
        AbstractC0359z.h(parcel, 4, this.f9351U);
        AbstractC0359z.h(parcel, 5, this.f9352V);
        AbstractC0359z.k(parcel, 6, 8);
        parcel.writeLong(this.f9353W);
        AbstractC0359z.k(parcel, 7, 8);
        parcel.writeLong(this.f9354X);
        AbstractC0359z.h(parcel, 8, this.f9355Y);
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(this.f9356Z ? 1 : 0);
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeInt(this.f9357a0 ? 1 : 0);
        AbstractC0359z.k(parcel, 11, 8);
        parcel.writeLong(this.f9358b0);
        AbstractC0359z.h(parcel, 12, this.f9359c0);
        AbstractC0359z.k(parcel, 14, 8);
        parcel.writeLong(this.f9360d0);
        AbstractC0359z.k(parcel, 15, 4);
        parcel.writeInt(this.f9361e0);
        AbstractC0359z.k(parcel, 16, 4);
        parcel.writeInt(this.f9362f0 ? 1 : 0);
        AbstractC0359z.k(parcel, 18, 4);
        parcel.writeInt(this.f9363g0 ? 1 : 0);
        Boolean bool = this.f9364h0;
        if (bool != null) {
            AbstractC0359z.k(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        AbstractC0359z.k(parcel, 22, 8);
        parcel.writeLong(this.f9365i0);
        List<String> list = this.f9366j0;
        if (list != null) {
            int l7 = AbstractC0359z.l(parcel, 23);
            parcel.writeStringList(list);
            AbstractC0359z.m(parcel, l7);
        }
        AbstractC0359z.h(parcel, 25, this.f9367k0);
        AbstractC0359z.h(parcel, 26, this.f9368l0);
        AbstractC0359z.h(parcel, 27, this.m0);
        AbstractC0359z.k(parcel, 28, 4);
        parcel.writeInt(this.f9369n0 ? 1 : 0);
        AbstractC0359z.k(parcel, 29, 8);
        parcel.writeLong(this.f9370o0);
        AbstractC0359z.k(parcel, 30, 4);
        parcel.writeInt(this.p0);
        AbstractC0359z.h(parcel, 31, this.q0);
        AbstractC0359z.k(parcel, 32, 4);
        parcel.writeInt(this.f9371r0);
        AbstractC0359z.k(parcel, 34, 8);
        parcel.writeLong(this.f9372s0);
        AbstractC0359z.h(parcel, 35, this.f9373t0);
        AbstractC0359z.h(parcel, 36, this.f9374u0);
        AbstractC0359z.k(parcel, 37, 8);
        parcel.writeLong(this.f9375v0);
        AbstractC0359z.k(parcel, 38, 4);
        parcel.writeInt(this.f9376w0);
        AbstractC0359z.k(parcel, 39, 8);
        parcel.writeLong(this.f9377x0);
        AbstractC0359z.m(parcel, l6);
    }

    public V1(String str, String str2, String str3, String str4, long j, long j6, String str5, boolean z2, boolean z6, long j7, String str6, long j8, int i5, boolean z7, boolean z8, Boolean bool, long j9, ArrayList arrayList, String str7, String str8, String str9, boolean z9, long j10, int i6, String str10, int i7, long j11, String str11, String str12, long j12, int i8, long j13) {
        this.f9349S = str;
        this.f9350T = str2;
        this.f9351U = str3;
        this.f9358b0 = j7;
        this.f9352V = str4;
        this.f9353W = j;
        this.f9354X = j6;
        this.f9355Y = str5;
        this.f9356Z = z2;
        this.f9357a0 = z6;
        this.f9359c0 = str6;
        this.f9360d0 = j8;
        this.f9361e0 = i5;
        this.f9362f0 = z7;
        this.f9363g0 = z8;
        this.f9364h0 = bool;
        this.f9365i0 = j9;
        this.f9366j0 = arrayList;
        this.f9367k0 = str7;
        this.f9368l0 = str8;
        this.m0 = str9;
        this.f9369n0 = z9;
        this.f9370o0 = j10;
        this.p0 = i6;
        this.q0 = str10;
        this.f9371r0 = i7;
        this.f9372s0 = j11;
        this.f9373t0 = str11;
        this.f9374u0 = str12;
        this.f9375v0 = j12;
        this.f9376w0 = i8;
        this.f9377x0 = j13;
    }
}
