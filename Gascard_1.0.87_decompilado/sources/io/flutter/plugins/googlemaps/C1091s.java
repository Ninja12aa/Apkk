package io.flutter.plugins.googlemaps;

import O2.I6;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091s implements InterfaceC1092t {

    /* renamed from: H, reason: collision with root package name */
    public final g4.d f8265H;

    /* renamed from: L, reason: collision with root package name */
    public final W2.z f8266L;

    public C1091s(g4.d dVar, W2.z zVar) {
        this.f8265H = dVar;
        this.f8266L = zVar;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public final void e(int i6) {
        g4.d dVar = this.f8265H;
        dVar.f7626L = i6;
        M4.j jVar = g4.d.f7624d0;
        dVar.f7633b0 = I6.a(i6, i6 / 3.0d);
        dVar.f7634c0 = dVar.a(dVar.f7626L);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public final void f(ArrayList arrayList) {
        this.f8265H.c(arrayList);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public final void g(M4.j jVar) {
        this.f8265H.b(jVar);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public final void j(double d6) {
        g4.d dVar = this.f8265H;
        dVar.f7629X = d6;
        dVar.c(dVar.f7625H);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public final void m(double d6) {
        g4.d dVar = this.f8265H;
        dVar.f7628Q = d6;
        dVar.b(dVar.f7627M);
    }
}
