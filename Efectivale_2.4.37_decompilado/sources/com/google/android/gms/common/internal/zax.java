package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new h();

    /* renamed from: b, reason: collision with root package name */
    final int f7487b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7488e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7489f;

    /* renamed from: g, reason: collision with root package name */
    private final Scope[] f7490g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zax(int i6, int i7, int i8, Scope[] scopeArr) {
        this.f7487b = i6;
        this.f7488e = i7;
        this.f7489f = i8;
        this.f7490g = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7487b);
        u1.b.m(parcel, 2, this.f7488e);
        u1.b.m(parcel, 3, this.f7489f);
        u1.b.y(parcel, 4, this.f7490g, i6, false);
        u1.b.b(parcel, a7);
    }
}
