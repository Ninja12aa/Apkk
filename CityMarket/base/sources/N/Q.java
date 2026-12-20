package N;

import O.AbstractC0961l;
import O.T;
import android.util.Log;
import androidx.camera.core.U;
import androidx.camera.core.V;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: TakePictureManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class Q implements O, androidx.camera.core.J.a, S.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f4767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f4768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J f4769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4770e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f4766a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4771f = false;

    public Q(x xVar) {
        Q.q.a();
        this.f4767b = xVar;
        this.f4770e = new ArrayList();
    }

    @Override // androidx.camera.core.J.a
    public final void a(androidx.camera.core.J j10) {
        androidx.camera.core.impl.utils.executor.a.d().execute(new F.E(this, 1));
    }

    public final void b() {
        Q.q.a();
        V v10 = new V(3, "Camera is closed.", null);
        ArrayDeque<S> arrayDeque = this.f4766a;
        for (S s10 : arrayDeque) {
            s10.a().execute(new F6.m(6, s10, v10));
        }
        arrayDeque.clear();
        for (J j10 : new ArrayList(this.f4770e)) {
            j10.getClass();
            Q.q.a();
            if (!j10.f4748d.f28629b.isDone()) {
                Q.q.a();
                j10.f4751g = true;
                R.b bVar = j10.f4753i;
                Objects.requireNonNull(bVar);
                bVar.cancel(true);
                j10.f4749e.c(v10);
                j10.f4750f.a(null);
                Q.q.a();
                S s11 = j10.f4745a;
                s11.a().execute(new F6.m(6, s11, v10));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        AbstractC0961l abstractC0961l;
        T t10;
        boolean z10 = false;
        boolean z11 = true;
        Q.q.a();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.f4769d != null) {
            Log.d("TakePictureManagerImpl", "There is already a request in-flight.");
            return;
        }
        if (this.f4771f) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        y yVar = this.f4768c;
        yVar.getClass();
        Q.q.a();
        if (yVar.f4833c.a() == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        S s10 = (S) this.f4766a.poll();
        if (s10 == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
            return;
        }
        J j10 = new J(s10, this);
        D0.f.g(null, !(this.f4769d != null));
        this.f4769d = j10;
        Q.q.a();
        j10.f4747c.f28629b.c(new F6.m(this, 5), androidx.camera.core.impl.utils.executor.a.a());
        this.f4770e.add(j10);
        Q.q.a();
        j10.f4748d.f28629b.c(new A3.d(7, this, j10), androidx.camera.core.impl.utils.executor.a.a());
        y yVar2 = this.f4768c;
        Q.q.a();
        h0.b.d dVar = j10.f4747c;
        yVar2.getClass();
        Q.q.a();
        O.I i10 = (O.I) yVar2.f4831a.e(androidx.camera.core.impl.m.f13760S, new androidx.camera.core.D(Arrays.asList(new androidx.camera.core.impl.j.a())));
        Objects.requireNonNull(i10);
        int i11 = y.f4829f;
        y.f4829f = i11 + 1;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(i10.hashCode());
        Objects.requireNonNull(i10.a());
        for (Iterator<androidx.camera.core.impl.j> it = r12.iterator(); it.hasNext(); it = it) {
            androidx.camera.core.impl.j next = it.next();
            androidx.camera.core.impl.i.a aVar = new androidx.camera.core.impl.i.a();
            androidx.camera.core.impl.i iVar = yVar2.f4832b;
            aVar.f13744c = iVar.f13737c;
            aVar.c(iVar.f13736b);
            aVar.a(s10.k());
            C0896b c0896b = yVar2.f4835e;
            T t11 = c0896b.f4824c;
            Objects.requireNonNull(t11);
            aVar.f13742a.add(t11);
            List<Integer> list = c0896b.f4778h;
            y yVar3 = yVar2;
            if (list.size() > 1 && (t10 = c0896b.f4825d) != null) {
                aVar.f13742a.add(t10);
            }
            T t12 = c0896b.f4826e;
            boolean z12 = t12 != null;
            if (z12) {
                Objects.requireNonNull(t12);
                aVar.f13742a.add(t12);
            }
            aVar.f13745d = z12;
            int i12 = c0896b.f4777g;
            if (ImageUtil.c(i12) || i12 == 32) {
                y.f4830g.getClass();
                if (((ImageCaptureRotationOptionQuirk) T.b.f7904a.b(ImageCaptureRotationOptionQuirk.class)) != null) {
                    androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.i.f13732h;
                } else {
                    aVar.f13743b.s(androidx.camera.core.impl.i.f13732h, Integer.valueOf(s10.h()));
                }
                aVar.f13743b.s(androidx.camera.core.impl.i.f13733i, Integer.valueOf(((s10.f() != null) && Q.r.c(s10.c(), c0896b.f4776f)) ? s10.b() == 0 ? 100 : 95 : s10.e()));
            }
            aVar.c(next.a().f13736b);
            aVar.f13748g.f5405a.put(strValueOf, 0);
            aVar.f13748g.f5405a.put("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i11));
            aVar.b(c0896b.f4822a);
            if (list.size() > 1 && (abstractC0961l = c0896b.f4823b) != null) {
                aVar.b(abstractC0961l);
            }
            arrayList.add(aVar.d());
            z10 = false;
            z11 = true;
            yVar2 = yVar3;
        }
        boolean z13 = z10;
        boolean z14 = z11;
        D0.c cVar = new D0.c(new C0907m(arrayList, j10), new I(i10, s10, j10, dVar, i11));
        C0907m c0907m = (C0907m) cVar.f1127a;
        Objects.requireNonNull(c0907m);
        I i13 = (I) cVar.f1128b;
        Objects.requireNonNull(i13);
        y yVar4 = this.f4768c;
        yVar4.getClass();
        Q.q.a();
        yVar4.f4835e.f4782l.accept(i13);
        Q.q.a();
        U u10 = U.this;
        synchronized (u10.f13550s) {
            try {
                if (u10.f13550s.get() == null) {
                    u10.f13550s.set(Integer.valueOf(u10.M()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        x xVar = this.f4767b;
        List<androidx.camera.core.impl.i> list2 = c0907m.f4802a;
        U u11 = U.this;
        u11.getClass();
        Q.q.a();
        ListenableFuture listenableFutureG = u11.e().g(u11.f13549r, u11.f13551t, list2);
        androidx.camera.camera2.pipe.internal.j jVar = new androidx.camera.camera2.pipe.internal.j(3);
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        R.g.a aVar2 = R.g.f6424a;
        R.b bVarF = R.g.f(listenableFutureG, new R.f(jVar), bVarA);
        bVarF.c(new R.g.b(bVarF, new P(this, c0907m)), androidx.camera.core.impl.utils.executor.a.d());
        Q.q.a();
        D0.f.g("CaptureRequestFuture can only be set once.", j10.f4753i == null ? z14 : z13);
        j10.f4753i = bVarF;
    }
}
