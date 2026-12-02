package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new i();

    /* renamed from: b, reason: collision with root package name */
    private StreetViewPanoramaCamera f7852b;

    /* renamed from: e, reason: collision with root package name */
    private String f7853e;

    /* renamed from: f, reason: collision with root package name */
    private LatLng f7854f;

    /* renamed from: g, reason: collision with root package name */
    private Integer f7855g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f7856h;

    /* renamed from: i, reason: collision with root package name */
    private Boolean f7857i;

    /* renamed from: j, reason: collision with root package name */
    private Boolean f7858j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f7859k;

    /* renamed from: l, reason: collision with root package name */
    private Boolean f7860l;

    /* renamed from: m, reason: collision with root package name */
    private StreetViewSource f7861m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b7, byte b8, byte b9, byte b10, byte b11, StreetViewSource streetViewSource) {
        Boolean bool = Boolean.TRUE;
        this.f7856h = bool;
        this.f7857i = bool;
        this.f7858j = bool;
        this.f7859k = bool;
        this.f7861m = StreetViewSource.f7980e;
        this.f7852b = streetViewPanoramaCamera;
        this.f7854f = latLng;
        this.f7855g = num;
        this.f7853e = str;
        this.f7856h = o2.a.b(b7);
        this.f7857i = o2.a.b(b8);
        this.f7858j = o2.a.b(b9);
        this.f7859k = o2.a.b(b10);
        this.f7860l = o2.a.b(b11);
        this.f7861m = streetViewSource;
    }

    public String t0() {
        return this.f7853e;
    }

    public String toString() {
        return t1.d.c(this).a("PanoramaId", this.f7853e).a("Position", this.f7854f).a("Radius", this.f7855g).a("Source", this.f7861m).a("StreetViewPanoramaCamera", this.f7852b).a("UserNavigationEnabled", this.f7856h).a("ZoomGesturesEnabled", this.f7857i).a("PanningGesturesEnabled", this.f7858j).a("StreetNamesEnabled", this.f7859k).a("UseViewLifecycleInFragment", this.f7860l).toString();
    }

    public LatLng u0() {
        return this.f7854f;
    }

    public Integer v0() {
        return this.f7855g;
    }

    public StreetViewSource w0() {
        return this.f7861m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, x0(), i6, false);
        u1.b.v(parcel, 3, t0(), false);
        u1.b.t(parcel, 4, u0(), i6, false);
        u1.b.o(parcel, 5, v0(), false);
        u1.b.f(parcel, 6, o2.a.a(this.f7856h));
        u1.b.f(parcel, 7, o2.a.a(this.f7857i));
        u1.b.f(parcel, 8, o2.a.a(this.f7858j));
        u1.b.f(parcel, 9, o2.a.a(this.f7859k));
        u1.b.f(parcel, 10, o2.a.a(this.f7860l));
        u1.b.t(parcel, 11, w0(), i6, false);
        u1.b.b(parcel, a7);
    }

    public StreetViewPanoramaCamera x0() {
        return this.f7852b;
    }
}
