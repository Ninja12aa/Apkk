package U;

import B.A;
import B.C0033v;
import B.C0036y;
import B.G0;
import B.InterfaceC0031t;
import B.InterfaceC0032u;
import C.l;
import D.AbstractC0074c0;
import D.AbstractC0118z;
import D.C0081g;
import D.C0116y;
import D.D;
import D.F;
import D.K;
import D.K0;
import X2.AbstractC0239e4;
import X2.AbstractC0294o;
import android.content.Context;
import android.os.Trace;
import androidx.concurrent.futures.n;
import androidx.lifecycle.InterfaceC0695u;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n.C1610n;
import u.V;

/* loaded from: classes.dex */
public final class h implements InterfaceC0032u {

    /* renamed from: h, reason: collision with root package name */
    public static final h f3123h = new h();

    /* renamed from: a, reason: collision with root package name */
    public final Object f3124a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public f f3125b;

    /* renamed from: c, reason: collision with root package name */
    public n f3126c;

    /* renamed from: d, reason: collision with root package name */
    public final l f3127d;

    /* renamed from: e, reason: collision with root package name */
    public C0036y f3128e;

    /* renamed from: f, reason: collision with root package name */
    public Context f3129f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f3130g;

    public h() {
        l lVar = new l();
        lVar.f430T = new Object();
        lVar.f431U = new HashMap();
        lVar.f432V = new HashMap();
        lVar.f429S = new ArrayDeque();
        this.f3127d = lVar;
        this.f3130g = new HashMap();
    }

    public static final void a(h hVar, A a3) {
        hVar.getClass();
        Trace.beginSection(AbstractC0239e4.d("CX:configureInstanceInternal"));
        try {
            synchronized (hVar.f3124a) {
                v0.e.g(hVar.f3125b == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                hVar.f3125b = new f(a3);
            }
        } finally {
            Trace.endSection();
        }
    }

    public static final C0116y b(C0033v c0033v, h hVar) {
        hVar.getClass();
        Iterator it = c0033v.f288a.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.l.e(next, "cameraSelector.cameraFilterSet");
            C0081g c0081g = InterfaceC0031t.f277a;
            if (!kotlin.jvm.internal.l.a(c0081g, c0081g)) {
                synchronized (AbstractC0074c0.f1062a) {
                }
                kotlin.jvm.internal.l.c(hVar.f3129f);
            }
        }
        return AbstractC0118z.f1193a;
    }

    public static final void c(h hVar, int i5) {
        C0036y c0036y = hVar.f3128e;
        if (c0036y == null) {
            return;
        }
        C1610n c1610n = c0036y.a().f12046b;
        if (i5 != c1610n.f11189a) {
            Iterator it = ((ArrayList) c1610n.f11191c).iterator();
            while (it.hasNext()) {
                K k6 = (K) it.next();
                int i6 = c1610n.f11189a;
                synchronized (k6.f923b) {
                    boolean z2 = true;
                    k6.f924c = i5 == 2 ? 2 : 1;
                    boolean z6 = i6 != 2 && i5 == 2;
                    if (i6 != 2 || i5 == 2) {
                        z2 = false;
                    }
                    if (z6 || z2) {
                        k6.b();
                    }
                }
            }
        }
        if (c1610n.f11189a == 2 && i5 != 2) {
            ((ArrayList) c1610n.f11193e).clear();
        }
        c1610n.f11189a = i5;
    }

    public final b d(InterfaceC0695u lifecycleOwner, C0033v c0033v, C0033v c0033v2, J3.c cVar, ArrayList effects, G0... useCases) {
        F f6;
        K0 k02;
        b bVar;
        Collection unmodifiableCollection;
        boolean contains;
        kotlin.jvm.internal.l.f(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.l.f(effects, "effects");
        kotlin.jvm.internal.l.f(useCases, "useCases");
        Trace.beginSection(AbstractC0239e4.d("CX:bindToLifecycle-internal"));
        try {
            AbstractC0294o.a();
            C0036y c0036y = this.f3128e;
            kotlin.jvm.internal.l.c(c0036y);
            F c6 = c0033v.c(c0036y.f309a.r());
            kotlin.jvm.internal.l.e(c6, "primaryCameraSelector.se…cameraRepository.cameras)");
            c6.j(true);
            K0 e6 = e(c0033v);
            if (c0033v2 != null) {
                C0036y c0036y2 = this.f3128e;
                kotlin.jvm.internal.l.c(c0036y2);
                F c7 = c0033v2.c(c0036y2.f309a.r());
                c7.j(false);
                k02 = e(c0033v2);
                f6 = c7;
            } else {
                f6 = null;
                k02 = null;
            }
            l lVar = this.f3127d;
            I.a s6 = I.g.s(e6, k02);
            synchronized (lVar.f430T) {
                bVar = (b) ((HashMap) lVar.f431U).get(new a(lifecycleOwner, s6));
            }
            l lVar2 = this.f3127d;
            synchronized (lVar2.f430T) {
                unmodifiableCollection = Collections.unmodifiableCollection(((HashMap) lVar2.f431U).values());
            }
            ArrayList arrayList = new ArrayList();
            for (G0 g02 : useCases) {
                if (g02 != null) {
                    arrayList.add(g02);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                G0 g03 = (G0) it.next();
                for (Object lifecycleCameras : unmodifiableCollection) {
                    kotlin.jvm.internal.l.e(lifecycleCameras, "lifecycleCameras");
                    b bVar2 = (b) lifecycleCameras;
                    synchronized (bVar2.f3110S) {
                        contains = ((ArrayList) bVar2.f3112U.v()).contains(g03);
                    }
                    if (contains && !bVar2.equals(bVar)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{g03}, 1)));
                    }
                }
            }
            if (bVar == null) {
                l lVar3 = this.f3127d;
                C0036y c0036y3 = this.f3128e;
                kotlin.jvm.internal.l.c(c0036y3);
                C1610n c1610n = c0036y3.a().f12046b;
                C0036y c0036y4 = this.f3128e;
                kotlin.jvm.internal.l.c(c0036y4);
                n2.g gVar = c0036y4.f315g;
                if (gVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                C0036y c0036y5 = this.f3128e;
                kotlin.jvm.internal.l.c(c0036y5);
                V v3 = c0036y5.f316h;
                if (v3 == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                bVar = lVar3.g(lifecycleOwner, new I.g(c6, f6, e6, k02, c1610n, gVar, v3));
            }
            b bVar3 = bVar;
            if (useCases.length != 0) {
                l lVar4 = this.f3127d;
                List f7 = G4.l.f(Arrays.copyOf(useCases, useCases.length));
                C0036y c0036y6 = this.f3128e;
                kotlin.jvm.internal.l.c(c0036y6);
                lVar4.a(bVar3, cVar, effects, f7, c0036y6.a().f12046b);
            }
            return bVar3;
        } finally {
            Trace.endSection();
        }
    }

    public final K0 e(C0033v cameraSelector) {
        Object obj;
        kotlin.jvm.internal.l.f(cameraSelector, "cameraSelector");
        Trace.beginSection(AbstractC0239e4.d("CX:getCameraInfo"));
        try {
            C0036y c0036y = this.f3128e;
            kotlin.jvm.internal.l.c(c0036y);
            D k6 = cameraSelector.c(c0036y.f309a.r()).k();
            kotlin.jvm.internal.l.e(k6, "cameraSelector.select(mC…meras).cameraInfoInternal");
            C0116y b2 = b(cameraSelector, this);
            I.a aVar = new I.a(k6.f(), b2.f1191S);
            synchronized (this.f3124a) {
                obj = this.f3130g.get(aVar);
                if (obj == null) {
                    obj = new K0(k6, b2);
                    this.f3130g.put(aVar, obj);
                }
            }
            return (K0) obj;
        } finally {
            Trace.endSection();
        }
    }

    public final void f() {
        Trace.beginSection(AbstractC0239e4.d("CX:unbindAll"));
        try {
            AbstractC0294o.a();
            c(this, 0);
            this.f3127d.u();
        } finally {
            Trace.endSection();
        }
    }
}
