package C;

import B.A0;
import B.B;
import B.C0009c0;
import B.C0013e0;
import B.C0015f0;
import B.H;
import B.I;
import B.RunnableC0008c;
import B.Z;
import D.C0073c;
import D.C0080f0;
import D.C0100p0;
import D.C0103r0;
import D.N;
import D.O;
import D.P;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.D2;
import android.util.Log;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class t implements H {

    /* renamed from: T, reason: collision with root package name */
    public final J3.c f474T;

    /* renamed from: U, reason: collision with root package name */
    public l f475U;

    /* renamed from: V, reason: collision with root package name */
    public r f476V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f477W;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayDeque f473S = new ArrayDeque();

    /* renamed from: X, reason: collision with root package name */
    public boolean f478X = false;

    public t(J3.c cVar) {
        AbstractC0294o.a();
        this.f474T = cVar;
        this.f477W = new ArrayList();
    }

    @Override // B.H
    public final void a(I i5) {
        AbstractC0329u.d().execute(new s(this, 1));
    }

    public final void b() {
        AbstractC0294o.a();
        C0015f0 c0015f0 = new C0015f0("Camera is closed.", null);
        ArrayDeque arrayDeque = this.f473S;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            fVar.getClass();
            fVar.f415b.execute(new RunnableC0008c(10, fVar, c0015f0));
        }
        arrayDeque.clear();
        Iterator it2 = new ArrayList(this.f477W).iterator();
        while (it2.hasNext()) {
            r rVar = (r) it2.next();
            rVar.getClass();
            AbstractC0294o.a();
            if (!rVar.f465d.f5597T.isDone()) {
                AbstractC0294o.a();
                rVar.f468g = true;
                H.b bVar = rVar.f470i;
                Objects.requireNonNull(bVar);
                bVar.cancel(true);
                rVar.f466e.d(c0015f0);
                rVar.f467f.b(null);
                AbstractC0294o.a();
                f fVar2 = rVar.f462a;
                fVar2.f415b.execute(new RunnableC0008c(10, fVar2, c0015f0));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        int i5;
        int i6 = 8;
        int i7 = 0;
        AbstractC0294o.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (this.f476V != null) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
            return;
        }
        if (this.f478X) {
            Log.d("TakePictureManager", "The class is paused.");
            return;
        }
        l lVar = this.f475U;
        lVar.getClass();
        AbstractC0294o.a();
        if (((l) lVar.f432V).h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        f fVar = (f) this.f473S.poll();
        if (fVar == null) {
            Log.d("TakePictureManager", "No new request.");
            return;
        }
        r rVar = new r(fVar, this);
        v0.e.g(!(this.f476V != null), null);
        this.f476V = rVar;
        AbstractC0294o.a();
        rVar.f464c.addListener(new s(this, i7), AbstractC0329u.a());
        this.f477W.add(rVar);
        AbstractC0294o.a();
        rVar.f465d.addListener(new RunnableC0008c(i6, this, rVar), AbstractC0329u.a());
        l lVar2 = this.f475U;
        AbstractC0294o.a();
        androidx.concurrent.futures.n nVar = rVar.f464c;
        lVar2.getClass();
        AbstractC0294o.a();
        B b2 = (B) ((C0080f0) lVar2.f430T).g(C0080f0.f1101V, new B(Arrays.asList(new P())));
        Objects.requireNonNull(b2);
        int i8 = l.f428X;
        l.f428X = i8 + 1;
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(b2.hashCode());
        List<P> list = b2.f59a;
        Objects.requireNonNull(list);
        for (P p6 : list) {
            N n4 = new N();
            O o6 = (O) lVar2.f431U;
            n4.f942c = o6.f954c;
            n4.c(o6.f953b);
            n4.a(fVar.j);
            a aVar = (a) lVar2.f429S;
            A0 a02 = aVar.f396b;
            Objects.requireNonNull(a02);
            ((HashSet) n4.f943d).add(a02);
            n4.f940a = aVar.f397c != null ? 1 : i7;
            if (D2.c(aVar.f399e)) {
                if (((ImageCaptureRotationOptionQuirk) J.b.f2134a.c(ImageCaptureRotationOptionQuirk.class)) != null) {
                    C0073c c0073c = O.f950i;
                    i5 = i7;
                } else {
                    i5 = i7;
                    ((C0100p0) n4.f944e).x(O.f950i, Integer.valueOf(fVar.f420g));
                }
                ((C0100p0) n4.f944e).x(O.j, Integer.valueOf(((fVar.f416c != null ? 1 : i5) == 0 || !F.s.b(fVar.f418e, aVar.f398d)) ? fVar.f421h : fVar.f422i == 0 ? 100 : 95));
            } else {
                i5 = i7;
            }
            n4.c(p6.f960a.f953b);
            ((C0103r0) n4.f946g).f1006a.put(valueOf, Integer.valueOf(i5));
            ((C0103r0) n4.f946g).f1006a.put("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i8));
            n4.b(aVar.f395a);
            arrayList.add(n4.d());
            i7 = i5;
        }
        int i9 = i7;
        C0009c0 c0009c0 = new C0009c0(5, arrayList, rVar);
        p pVar = new p(b2, fVar.f417d, fVar.f418e, fVar.f420g, fVar.f421h, fVar.f419f, rVar, nVar, i8);
        l lVar3 = this.f475U;
        lVar3.getClass();
        AbstractC0294o.a();
        ((a) lVar3.f429S).f402h.accept(pVar);
        AbstractC0294o.a();
        C0013e0 c0013e0 = (C0013e0) this.f474T.f2167T;
        synchronized (c0013e0.f200p) {
            try {
                if (c0013e0.f200p.get() == null) {
                    c0013e0.f200p.set(Integer.valueOf(c0013e0.G()));
                }
            } finally {
            }
        }
        C0013e0 c0013e02 = (C0013e0) this.f474T.f2167T;
        c0013e02.getClass();
        AbstractC0294o.a();
        boolean z2 = i9;
        H.b j = H.l.j(c0013e02.e().n(arrayList, c0013e02.f199o, c0013e02.f201q), new J3.c(18, new Z(z2 ? 1 : 0)), AbstractC0329u.a());
        H.l.a(j, new C0009c0(8, this, c0009c0, z2), AbstractC0329u.d());
        AbstractC0294o.a();
        boolean z6 = z2;
        if (rVar.f470i == null) {
            z6 = true;
        }
        v0.e.g(z6, "CaptureRequestFuture can only be set once.");
        rVar.f470i = j;
    }
}
