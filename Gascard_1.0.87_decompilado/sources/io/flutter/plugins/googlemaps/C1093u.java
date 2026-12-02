package io.flutter.plugins.googlemaps;

import W2.C0643b;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1093u implements InterfaceC1095w {

    /* renamed from: a, reason: collision with root package name */
    public final W2.o f8269a = new W2.o();

    /* renamed from: b, reason: collision with root package name */
    public final String f8270b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8271c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8272d;

    public C1093u(String str, String str2) {
        this.f8271c = str;
        this.f8270b = str2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void a(float f2) {
        this.f8269a.f4880g0 = f2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void b(boolean z3) {
        this.f8272d = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void c(float f2, float f6) {
        W2.o oVar = this.f8269a;
        oVar.f4871X = f2;
        oVar.f4872Y = f6;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void d(float f2) {
        this.f8269a.f4879f0 = f2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void e(boolean z3) {
        this.f8269a.f4873Z = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void f(boolean z3) {
        this.f8269a.f4875b0 = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void g(float f2, float f6) {
        W2.o oVar = this.f8269a;
        oVar.f4877d0 = f2;
        oVar.f4878e0 = f6;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void h(float f2) {
        this.f8269a.f4876c0 = f2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void i(LatLng latLng) {
        this.f8269a.f4867H = latLng;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void j(C0643b c0643b) {
        this.f8269a.f4870Q = c0643b;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void k(String str, String str2) {
        W2.o oVar = this.f8269a;
        oVar.f4868L = str;
        oVar.f4869M = str2;
    }

    public final Float l() {
        return Float.valueOf(this.f8269a.f4880g0);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void setVisible(boolean z3) {
        this.f8269a.f4874a0 = z3;
    }
}
