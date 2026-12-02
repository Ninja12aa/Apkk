package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new t();

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7591b;

    /* renamed from: e, reason: collision with root package name */
    private final String f7592e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7593f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7594g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzq(boolean z6, String str, int i6, int i7) {
        this.f7591b = z6;
        this.f7592e = str;
        this.f7593f = x.a(i6) - 1;
        this.f7594g = h.a(i7) - 1;
    }

    public final String t0() {
        return this.f7592e;
    }

    public final boolean u0() {
        return this.f7591b;
    }

    public final int v0() {
        return h.a(this.f7594g);
    }

    public final int w0() {
        return x.a(this.f7593f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.c(parcel, 1, this.f7591b);
        u1.b.v(parcel, 2, this.f7592e, false);
        u1.b.m(parcel, 3, this.f7593f);
        u1.b.m(parcel, 4, this.f7594g);
        u1.b.b(parcel, a7);
    }
}
