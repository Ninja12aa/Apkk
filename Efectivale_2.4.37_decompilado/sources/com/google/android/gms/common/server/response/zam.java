package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    final int f7558b;

    /* renamed from: e, reason: collision with root package name */
    final String f7559e;

    /* renamed from: f, reason: collision with root package name */
    final FastJsonResponse.Field f7560f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zam(int i6, String str, FastJsonResponse.Field field) {
        this.f7558b = i6;
        this.f7559e = str;
        this.f7560f = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7558b);
        u1.b.v(parcel, 2, this.f7559e, false);
        u1.b.t(parcel, 3, this.f7560f, i6, false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zam(String str, FastJsonResponse.Field field) {
        this.f7558b = 1;
        this.f7559e = str;
        this.f7560f = field;
    }
}
