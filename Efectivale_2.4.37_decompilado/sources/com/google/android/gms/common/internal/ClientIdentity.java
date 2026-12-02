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
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new t1.j();

    /* renamed from: b, reason: collision with root package name */
    public final int f7396b;

    /* renamed from: e, reason: collision with root package name */
    public final String f7397e;

    public ClientIdentity(int i6, String str) {
        this.f7396b = i6;
        this.f7397e = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        if (clientIdentity.f7396b == this.f7396b && t1.d.a(clientIdentity.f7397e, this.f7397e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7396b;
    }

    public final String toString() {
        return this.f7396b + ":" + this.f7397e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7396b);
        u1.b.v(parcel, 2, this.f7397e, false);
        u1.b.b(parcel, a7);
    }
}
