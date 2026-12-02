package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.maps.zzam;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    private zzam f7998b;

    /* renamed from: e, reason: collision with root package name */
    private TileProvider f7999e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8000f;

    /* renamed from: g, reason: collision with root package name */
    private float f8001g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f8002h;

    /* renamed from: i, reason: collision with root package name */
    private float f8003i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TileOverlayOptions(IBinder iBinder, boolean z6, float f6, boolean z7, float f7) {
        a aVar;
        this.f8000f = true;
        this.f8002h = true;
        this.f8003i = 0.0f;
        zzam D0 = j2.c.D0(iBinder);
        this.f7998b = D0;
        if (D0 == null) {
            aVar = null;
        } else {
            aVar = new a(this);
        }
        this.f7999e = aVar;
        this.f8000f = z6;
        this.f8001g = f6;
        this.f8002h = z7;
        this.f8003i = f7;
    }

    public boolean t0() {
        return this.f8002h;
    }

    public float u0() {
        return this.f8003i;
    }

    public float v0() {
        return this.f8001g;
    }

    public boolean w0() {
        return this.f8000f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int a7 = u1.b.a(parcel);
        zzam zzamVar = this.f7998b;
        if (zzamVar == null) {
            asBinder = null;
        } else {
            asBinder = zzamVar.asBinder();
        }
        u1.b.l(parcel, 2, asBinder, false);
        u1.b.c(parcel, 3, w0());
        u1.b.j(parcel, 4, v0());
        u1.b.c(parcel, 5, t0());
        u1.b.j(parcel, 6, u0());
        u1.b.b(parcel, a7);
    }
}
