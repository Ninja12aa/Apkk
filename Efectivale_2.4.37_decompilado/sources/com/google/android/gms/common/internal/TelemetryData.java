package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TelemetryData> CREATOR = new t1.k();

    /* renamed from: b, reason: collision with root package name */
    private final int f7435b;

    /* renamed from: e, reason: collision with root package name */
    private List f7436e;

    public TelemetryData(int i6, List list) {
        this.f7435b = i6;
        this.f7436e = list;
    }

    public final int t0() {
        return this.f7435b;
    }

    public final List u0() {
        return this.f7436e;
    }

    public final void v0(MethodInvocation methodInvocation) {
        if (this.f7436e == null) {
            this.f7436e = new ArrayList();
        }
        this.f7436e.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7435b);
        u1.b.z(parcel, 2, this.f7436e, false);
        u1.b.b(parcel, a7);
    }
}
