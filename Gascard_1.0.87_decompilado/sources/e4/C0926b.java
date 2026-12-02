package e4;

import B0.RunnableC0053p;
import G5.i;
import O2.I6;
import O2.N6;
import U2.c;
import U2.d;
import U2.e;
import W2.A;
import W2.D;
import W2.n;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import io.flutter.plugins.googlemaps.C1076g0;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1091s;
import io.flutter.plugins.googlemaps.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0926b implements U2.b, d, e, c {

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f7361H;

    /* renamed from: L, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f7362L;

    public C0926b() {
        this.f7361H = new HashMap();
    }

    public static void c(Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            aVar.r(aVar.o(), 1);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // U2.c
    public void a(n nVar) {
        c cVar;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (cVar = c0925a.f7357d) != null) {
            cVar.a(nVar);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [W2.B, java.lang.Object, g4.d] */
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1076g0 c1076g0 = (C1076g0) it.next();
            r rVar = new r(0);
            String g6 = N6.g(c1076g0, rVar);
            g4.b bVar = (g4.b) rVar.f8262H;
            if (bVar.f7617a != null && (!r2.isEmpty())) {
                ?? obj = new Object();
                ArrayList arrayList = bVar.f7617a;
                i.c(arrayList);
                obj.f7625H = arrayList;
                int i6 = bVar.f7618b;
                obj.f7626L = i6;
                obj.f7627M = bVar.f7619c;
                obj.f7628Q = bVar.f7620d;
                obj.f7629X = bVar.f7621e;
                obj.f7633b0 = I6.a(i6, i6 / 3.0d);
                obj.b(obj.f7627M);
                obj.c(obj.f7625H);
                io.sentry.internal.debugmeta.b bVar2 = this.f7362L;
                A a6 = new A();
                a6.f4814H = new D(a6, obj);
                this.f7361H.put(g6, new C1091s(obj, bVar2.d(a6)));
            } else {
                throw new IllegalArgumentException("No input data: you must use either .data or .weightedData before building.");
            }
        }
    }

    @Override // U2.e
    public void h(n nVar) {
        C1081j c1081j;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (c1081j = c0925a.f7359f) != null) {
            c1081j.h(nVar);
        }
    }

    @Override // U2.e
    public void j(n nVar) {
        C1081j c1081j;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (c1081j = c0925a.f7359f) != null) {
            c1081j.j(nVar);
        }
    }

    @Override // U2.b
    public void m(n nVar) {
        U2.b bVar;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (bVar = c0925a.f7356c) != null) {
            bVar.m(nVar);
        }
    }

    @Override // U2.e
    public void w(n nVar) {
        C1081j c1081j;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (c1081j = c0925a.f7359f) != null) {
            c1081j.w(nVar);
        }
    }

    @Override // U2.d
    public boolean y(n nVar) {
        d dVar;
        C0925a c0925a = (C0925a) this.f7361H.get(nVar);
        if (c0925a != null && (dVar = c0925a.f7358e) != null) {
            return dVar.y(nVar);
        }
        return false;
    }

    public C0926b(io.sentry.internal.debugmeta.b bVar) {
        new HashMap();
        this.f7361H = new HashMap();
        this.f7362L = bVar;
        new Handler(Looper.getMainLooper()).post(new RunnableC0053p(14, this));
    }
}
