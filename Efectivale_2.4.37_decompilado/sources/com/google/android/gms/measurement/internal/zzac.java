package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new d();

    /* renamed from: b, reason: collision with root package name */
    public String f8888b;

    /* renamed from: e, reason: collision with root package name */
    public String f8889e;

    /* renamed from: f, reason: collision with root package name */
    public zzlc f8890f;

    /* renamed from: g, reason: collision with root package name */
    public long f8891g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f8892h;

    /* renamed from: i, reason: collision with root package name */
    public String f8893i;

    /* renamed from: j, reason: collision with root package name */
    public final zzaw f8894j;

    /* renamed from: k, reason: collision with root package name */
    public long f8895k;

    /* renamed from: l, reason: collision with root package name */
    public zzaw f8896l;

    /* renamed from: m, reason: collision with root package name */
    public final long f8897m;

    /* renamed from: n, reason: collision with root package name */
    public final zzaw f8898n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzac(zzac zzacVar) {
        t1.e.m(zzacVar);
        this.f8888b = zzacVar.f8888b;
        this.f8889e = zzacVar.f8889e;
        this.f8890f = zzacVar.f8890f;
        this.f8891g = zzacVar.f8891g;
        this.f8892h = zzacVar.f8892h;
        this.f8893i = zzacVar.f8893i;
        this.f8894j = zzacVar.f8894j;
        this.f8895k = zzacVar.f8895k;
        this.f8896l = zzacVar.f8896l;
        this.f8897m = zzacVar.f8897m;
        this.f8898n = zzacVar.f8898n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 2, this.f8888b, false);
        u1.b.v(parcel, 3, this.f8889e, false);
        u1.b.t(parcel, 4, this.f8890f, i6, false);
        u1.b.q(parcel, 5, this.f8891g);
        u1.b.c(parcel, 6, this.f8892h);
        u1.b.v(parcel, 7, this.f8893i, false);
        u1.b.t(parcel, 8, this.f8894j, i6, false);
        u1.b.q(parcel, 9, this.f8895k);
        u1.b.t(parcel, 10, this.f8896l, i6, false);
        u1.b.q(parcel, 11, this.f8897m);
        u1.b.t(parcel, 12, this.f8898n, i6, false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzac(String str, String str2, zzlc zzlcVar, long j6, boolean z6, String str3, zzaw zzawVar, long j7, zzaw zzawVar2, long j8, zzaw zzawVar3) {
        this.f8888b = str;
        this.f8889e = str2;
        this.f8890f = zzlcVar;
        this.f8891g = j6;
        this.f8892h = z6;
        this.f8893i = str3;
        this.f8894j = zzawVar;
        this.f8895k = j7;
        this.f8896l = zzawVar2;
        this.f8897m = j8;
        this.f8898n = zzawVar3;
    }
}
