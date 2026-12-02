package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new ga();
    public final String A;

    /* renamed from: b, reason: collision with root package name */
    public final String f8911b;

    /* renamed from: e, reason: collision with root package name */
    public final String f8912e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8913f;

    /* renamed from: g, reason: collision with root package name */
    public final String f8914g;

    /* renamed from: h, reason: collision with root package name */
    public final long f8915h;

    /* renamed from: i, reason: collision with root package name */
    public final long f8916i;

    /* renamed from: j, reason: collision with root package name */
    public final String f8917j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8918k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8919l;

    /* renamed from: m, reason: collision with root package name */
    public final long f8920m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8921n;

    /* renamed from: o, reason: collision with root package name */
    public final long f8922o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8923p;

    /* renamed from: q, reason: collision with root package name */
    public final int f8924q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f8925r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f8926s;

    /* renamed from: t, reason: collision with root package name */
    public final String f8927t;

    /* renamed from: u, reason: collision with root package name */
    public final Boolean f8928u;

    /* renamed from: v, reason: collision with root package name */
    public final long f8929v;

    /* renamed from: w, reason: collision with root package name */
    public final List f8930w;

    /* renamed from: x, reason: collision with root package name */
    public final String f8931x;

    /* renamed from: y, reason: collision with root package name */
    public final String f8932y;

    /* renamed from: z, reason: collision with root package name */
    public final String f8933z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzq(String str, String str2, String str3, long j6, String str4, long j7, long j8, String str5, boolean z6, boolean z7, String str6, long j9, long j10, int i6, boolean z8, boolean z9, String str7, Boolean bool, long j11, List list, String str8, String str9, String str10, String str11) {
        t1.e.g(str);
        this.f8911b = str;
        this.f8912e = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f8913f = str3;
        this.f8920m = j6;
        this.f8914g = str4;
        this.f8915h = j7;
        this.f8916i = j8;
        this.f8917j = str5;
        this.f8918k = z6;
        this.f8919l = z7;
        this.f8921n = str6;
        this.f8922o = 0L;
        this.f8923p = j10;
        this.f8924q = i6;
        this.f8925r = z8;
        this.f8926s = z9;
        this.f8927t = str7;
        this.f8928u = bool;
        this.f8929v = j11;
        this.f8930w = list;
        this.f8931x = null;
        this.f8932y = str9;
        this.f8933z = str10;
        this.A = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 2, this.f8911b, false);
        u1.b.v(parcel, 3, this.f8912e, false);
        u1.b.v(parcel, 4, this.f8913f, false);
        u1.b.v(parcel, 5, this.f8914g, false);
        u1.b.q(parcel, 6, this.f8915h);
        u1.b.q(parcel, 7, this.f8916i);
        u1.b.v(parcel, 8, this.f8917j, false);
        u1.b.c(parcel, 9, this.f8918k);
        u1.b.c(parcel, 10, this.f8919l);
        u1.b.q(parcel, 11, this.f8920m);
        u1.b.v(parcel, 12, this.f8921n, false);
        u1.b.q(parcel, 13, this.f8922o);
        u1.b.q(parcel, 14, this.f8923p);
        u1.b.m(parcel, 15, this.f8924q);
        u1.b.c(parcel, 16, this.f8925r);
        u1.b.c(parcel, 18, this.f8926s);
        u1.b.v(parcel, 19, this.f8927t, false);
        u1.b.d(parcel, 21, this.f8928u, false);
        u1.b.q(parcel, 22, this.f8929v);
        u1.b.x(parcel, 23, this.f8930w, false);
        u1.b.v(parcel, 24, this.f8931x, false);
        u1.b.v(parcel, 25, this.f8932y, false);
        u1.b.v(parcel, 26, this.f8933z, false);
        u1.b.v(parcel, 27, this.A, false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzq(String str, String str2, String str3, String str4, long j6, long j7, String str5, boolean z6, boolean z7, long j8, String str6, long j9, long j10, int i6, boolean z8, boolean z9, String str7, Boolean bool, long j11, List list, String str8, String str9, String str10, String str11) {
        this.f8911b = str;
        this.f8912e = str2;
        this.f8913f = str3;
        this.f8920m = j8;
        this.f8914g = str4;
        this.f8915h = j6;
        this.f8916i = j7;
        this.f8917j = str5;
        this.f8918k = z6;
        this.f8919l = z7;
        this.f8921n = str6;
        this.f8922o = j9;
        this.f8923p = j10;
        this.f8924q = i6;
        this.f8925r = z8;
        this.f8926s = z9;
        this.f8927t = str7;
        this.f8928u = bool;
        this.f8929v = j11;
        this.f8930w = list;
        this.f8931x = str8;
        this.f8932y = str9;
        this.f8933z = str10;
        this.A = str11;
    }
}
