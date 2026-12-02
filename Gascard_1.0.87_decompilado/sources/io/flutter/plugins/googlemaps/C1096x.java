package io.flutter.plugins.googlemaps;

import O2.N6;
import android.content.res.AssetManager;
import b4.C0737c;
import e4.C0925a;
import e4.C0926b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p4.C1546a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1096x {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8296a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8297b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8298c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final V0.a f8299d;

    /* renamed from: e, reason: collision with root package name */
    public C0925a f8300e;

    /* renamed from: f, reason: collision with root package name */
    public final C1073f f8301f;

    /* renamed from: g, reason: collision with root package name */
    public final AssetManager f8302g;

    /* renamed from: h, reason: collision with root package name */
    public final float f8303h;

    /* renamed from: i, reason: collision with root package name */
    public final C1546a f8304i;

    public C1096x(V0.a aVar, C1073f c1073f, AssetManager assetManager, float f2, C1546a c1546a) {
        this.f8299d = aVar;
        this.f8301f = c1073f;
        this.f8302g = assetManager;
        this.f8303h = f2;
        this.f8304i = c1546a;
    }

    public final void a(q0 q0Var) {
        String str = q0Var.f8259l;
        String str2 = q0Var.f8260m;
        C1093u c1093u = new C1093u(str, str2);
        N6.i(q0Var, c1093u, this.f8302g, this.f8303h, this.f8304i);
        this.f8296a.put(str, c1093u);
        if (str2 == null) {
            W2.n a6 = this.f8300e.a(c1093u.f8269a);
            this.f8297b.put(str, new C1094v(a6, c1093u.f8272d));
            this.f8298c.put(a6.a(), str);
            return;
        }
        C0737c c0737c = (C0737c) this.f8301f.f8112L.get(str2);
        if (c0737c != null) {
            c4.e eVar = c0737c.f6254Q;
            ((ReentrantReadWriteLock) eVar.f602a).writeLock().lock();
            try {
                eVar.f6443b.o(c1093u);
                eVar.m();
                c0737c.a();
            } catch (Throwable th) {
                eVar.m();
                throw th;
            }
        }
    }

    public final boolean b(String str) {
        F3.f fVar = new F3.f(11);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap");
        sb.append((String) this.f8299d.f4559M);
        String sb2 = sb.toString();
        new O3.y(r2.f4558L, sb2, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str)), new O3.n(fVar, sb2, 14));
        C1094v c1094v = (C1094v) this.f8297b.get(str);
        if (c1094v != null) {
            return c1094v.f8284c;
        }
        return false;
    }

    public final void c(String str) {
        C0925a c0925a;
        W2.n nVar;
        C1093u c1093u = (C1093u) this.f8296a.remove(str);
        if (c1093u != null) {
            C1094v c1094v = (C1094v) this.f8297b.remove(str);
            String str2 = c1093u.f8270b;
            if (str2 != null) {
                C0737c c0737c = (C0737c) this.f8301f.f8112L.get(str2);
                if (c0737c != null) {
                    c4.e eVar = c0737c.f6254Q;
                    ((ReentrantReadWriteLock) eVar.f602a).writeLock().lock();
                    try {
                        eVar.f6443b.r(c1093u);
                        eVar.m();
                        c0737c.a();
                    } catch (Throwable th) {
                        eVar.m();
                        throw th;
                    }
                }
            } else if (c1094v != null && (c0925a = this.f8300e) != null && (nVar = (W2.n) c1094v.f8282a.get()) != null) {
                C0926b c0926b = c0925a.f7355b;
                if (c0925a.f7354a.remove(nVar)) {
                    c0926b.f7361H.remove(nVar);
                    C0926b.c(nVar);
                }
            }
            if (c1094v != null) {
                this.f8298c.remove(c1094v.f8283b);
            }
        }
    }
}
