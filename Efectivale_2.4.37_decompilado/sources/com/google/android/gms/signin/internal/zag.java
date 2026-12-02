package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zag> CREATOR = new r2.c();

    /* renamed from: b, reason: collision with root package name */
    private final List f8937b;

    /* renamed from: e, reason: collision with root package name */
    private final String f8938e;

    public zag(List list, String str) {
        this.f8937b = list;
        this.f8938e = str;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status d0() {
        if (this.f8938e != null) {
            return Status.f7060i;
        }
        return Status.f7064m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.x(parcel, 1, this.f8937b, false);
        u1.b.v(parcel, 2, this.f8938e, false);
        u1.b.b(parcel, a7);
    }
}
