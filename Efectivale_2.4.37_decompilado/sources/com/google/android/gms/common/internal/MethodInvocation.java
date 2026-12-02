package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new t1.t();

    /* renamed from: b, reason: collision with root package name */
    private final int f7421b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7422e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7423f;

    /* renamed from: g, reason: collision with root package name */
    private final long f7424g;

    /* renamed from: h, reason: collision with root package name */
    private final long f7425h;

    /* renamed from: i, reason: collision with root package name */
    private final String f7426i;

    /* renamed from: j, reason: collision with root package name */
    private final String f7427j;

    /* renamed from: k, reason: collision with root package name */
    private final int f7428k;

    /* renamed from: l, reason: collision with root package name */
    private final int f7429l;

    public MethodInvocation(int i6, int i7, int i8, long j6, long j7, String str, String str2, int i9, int i10) {
        this.f7421b = i6;
        this.f7422e = i7;
        this.f7423f = i8;
        this.f7424g = j6;
        this.f7425h = j7;
        this.f7426i = str;
        this.f7427j = str2;
        this.f7428k = i9;
        this.f7429l = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7421b);
        u1.b.m(parcel, 2, this.f7422e);
        u1.b.m(parcel, 3, this.f7423f);
        u1.b.q(parcel, 4, this.f7424g);
        u1.b.q(parcel, 5, this.f7425h);
        u1.b.v(parcel, 6, this.f7426i, false);
        u1.b.v(parcel, 7, this.f7427j, false);
        u1.b.m(parcel, 8, this.f7428k);
        u1.b.m(parcel, 9, this.f7429l);
        u1.b.b(parcel, a7);
    }
}
