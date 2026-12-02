package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new c();

    /* renamed from: b, reason: collision with root package name */
    final int f7534b;

    /* renamed from: e, reason: collision with root package name */
    final String f7535e;

    /* renamed from: f, reason: collision with root package name */
    final int f7536f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zac(int i6, String str, int i7) {
        this.f7534b = i6;
        this.f7535e = str;
        this.f7536f = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7534b);
        u1.b.v(parcel, 2, this.f7535e, false);
        u1.b.m(parcel, 3, this.f7536f);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zac(String str, int i6) {
        this.f7534b = 1;
        this.f7535e = str;
        this.f7536f = i6;
    }
}
