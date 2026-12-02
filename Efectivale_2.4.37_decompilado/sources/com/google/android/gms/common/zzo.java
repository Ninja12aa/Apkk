package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new s();

    /* renamed from: b, reason: collision with root package name */
    private final String f7585b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7586e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7587f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f7588g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f7589h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f7590i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzo(String str, boolean z6, boolean z7, IBinder iBinder, boolean z8, boolean z9) {
        this.f7585b = str;
        this.f7586e = z6;
        this.f7587f = z7;
        this.f7588g = (Context) com.google.android.gms.dynamic.b.E0(IObjectWrapper.a.D0(iBinder));
        this.f7589h = z8;
        this.f7590i = z9;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.dynamic.IObjectWrapper, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f7585b;
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 1, str, false);
        u1.b.c(parcel, 2, this.f7586e);
        u1.b.c(parcel, 3, this.f7587f);
        u1.b.l(parcel, 4, com.google.android.gms.dynamic.b.F0(this.f7588g), false);
        u1.b.c(parcel, 5, this.f7589h);
        u1.b.c(parcel, 6, this.f7590i);
        u1.b.b(parcel, a7);
    }
}
