package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new g();

    /* renamed from: b, reason: collision with root package name */
    private final List f7731b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7732e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7733f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7734g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public @interface InitialTrigger {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GeofencingRequest(List list, int i6, String str, String str2) {
        this.f7731b = list;
        this.f7732e = i6;
        this.f7733f = str;
        this.f7734g = str2;
    }

    public int t0() {
        return this.f7732e;
    }

    public String toString() {
        return "GeofencingRequest[geofences=" + this.f7731b + ", initialTrigger=" + this.f7732e + ", tag=" + this.f7733f + ", attributionTag=" + this.f7734g + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, this.f7731b, false);
        u1.b.m(parcel, 2, t0());
        u1.b.v(parcel, 3, this.f7733f, false);
        u1.b.v(parcel, 4, this.f7734g, false);
        u1.b.b(parcel, a7);
    }
}
