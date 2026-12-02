package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import u1.b;
import w1.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new c();

    /* renamed from: b, reason: collision with root package name */
    private final int f7499b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7500e;

    public ModuleInstallResponse(int i6, boolean z6) {
        this.f7499b = i6;
        this.f7500e = z6;
    }

    public int t0() {
        return this.f7499b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = b.a(parcel);
        b.m(parcel, 1, t0());
        b.c(parcel, 2, this.f7500e);
        b.b(parcel, a7);
    }
}
