package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    private final long f7819b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7820e;

    /* renamed from: f, reason: collision with root package name */
    private final WorkSource f7821f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7822g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f7823h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f7824i;

    /* renamed from: j, reason: collision with root package name */
    private final String f7825j;

    /* renamed from: k, reason: collision with root package name */
    private final long f7826k;

    /* renamed from: l, reason: collision with root package name */
    private String f7827l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzb(long j6, boolean z6, WorkSource workSource, String str, int[] iArr, boolean z7, String str2, long j7, String str3) {
        this.f7819b = j6;
        this.f7820e = z6;
        this.f7821f = workSource;
        this.f7822g = str;
        this.f7823h = iArr;
        this.f7824i = z7;
        this.f7825j = str2;
        this.f7826k = j7;
        this.f7827l = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.q(parcel, 1, this.f7819b);
        u1.b.c(parcel, 2, this.f7820e);
        u1.b.t(parcel, 3, this.f7821f, i6, false);
        u1.b.v(parcel, 4, this.f7822g, false);
        u1.b.n(parcel, 5, this.f7823h, false);
        u1.b.c(parcel, 6, this.f7824i);
        u1.b.v(parcel, 7, this.f7825j, false);
        u1.b.q(parcel, 8, this.f7826k);
        u1.b.v(parcel, 9, this.f7827l, false);
        u1.b.b(parcel, a7);
    }
}
