package io.flutter.plugins.googlemaps;

import android.graphics.Rect;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1077h implements InterfaceC1086m {

    /* renamed from: a0, reason: collision with root package name */
    public List f8148a0;

    /* renamed from: b0, reason: collision with root package name */
    public List f8149b0;

    /* renamed from: c0, reason: collision with root package name */
    public List f8150c0;

    /* renamed from: d0, reason: collision with root package name */
    public List f8151d0;

    /* renamed from: e0, reason: collision with root package name */
    public List f8152e0;

    /* renamed from: f0, reason: collision with root package name */
    public List f8153f0;

    /* renamed from: g0, reason: collision with root package name */
    public List f8154g0;
    public List h0;

    /* renamed from: j0, reason: collision with root package name */
    public String f8156j0;

    /* renamed from: H, reason: collision with root package name */
    public final GoogleMapOptions f8141H = new GoogleMapOptions();

    /* renamed from: L, reason: collision with root package name */
    public boolean f8142L = false;

    /* renamed from: M, reason: collision with root package name */
    public boolean f8143M = false;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f8144Q = false;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8145X = true;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8146Y = false;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8147Z = true;

    /* renamed from: i0, reason: collision with root package name */
    public Rect f8155i0 = new Rect(0, 0, 0, 0);

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void a(int i6) {
        this.f8141H.f6940M = i6;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void b(float f2, float f6, float f7, float f8) {
        this.f8155i0 = new Rect((int) f6, (int) f2, (int) f8, (int) f7);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void c(boolean z3) {
        this.f8147Z = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void d(boolean z3) {
        this.f8145X = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void e(boolean z3) {
        this.f8144Q = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void f(boolean z3) {
        this.f8141H.f6943Y = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void g(boolean z3) {
        this.f8141H.f6949e0 = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void i(boolean z3) {
        this.f8142L = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void k(boolean z3) {
        this.f8141H.f6944Z = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void l(boolean z3) {
        this.f8141H.f6948d0 = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void n(LatLngBounds latLngBounds) {
        this.f8141H.f6952i0 = latLngBounds;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void p(boolean z3) {
        this.f8141H.f6946b0 = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void q(boolean z3) {
        this.f8143M = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void r(boolean z3) {
        this.f8141H.f6945a0 = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void s(String str) {
        this.f8156j0 = str;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void t(boolean z3) {
        this.f8141H.f6942X = Boolean.valueOf(z3);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void u(Float f2, Float f6) {
        GoogleMapOptions googleMapOptions = this.f8141H;
        if (f2 != null) {
            googleMapOptions.f6951g0 = f2;
        }
        if (f6 != null) {
            googleMapOptions.h0 = f6;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void v(boolean z3) {
        this.f8146Y = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void x(boolean z3) {
        this.f8141H.f6947c0 = Boolean.valueOf(z3);
    }
}
