package W;

import O.RunnableC0950a;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.C1422i;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.m0;
import androidx.camera.core.w0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f8711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraInternal f8712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f8713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8714d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public class a implements R.c<w0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f8715a;

        public a(s sVar) {
            this.f8715a = sVar;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            s sVar = this.f8715a;
            if (sVar.f8685f == 2 && (th instanceof CancellationException)) {
                h0.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            h0.g("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + x.a(sVar.f8685f), th);
        }

        @Override // R.c
        public final void onSuccess(w0 w0Var) {
            w0 w0Var2 = w0Var;
            w0Var2.getClass();
            try {
                v.this.f8711a.b(w0Var2);
            } catch (m0 e10) {
                h0.c("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public abstract List<Y.e> a();

        public abstract s b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<Y.e, s> {
    }

    @SuppressLint({"LambdaLast"})
    public v(CameraInternal cameraInternal, u uVar, String str) {
        this.f8712b = cameraInternal;
        this.f8711a = uVar;
        this.f8714d = str;
    }

    public final void a(s sVar, Map.Entry<Y.e, s> entry) {
        s value = entry.getValue();
        h0.a("SurfaceProcessorNode", "     -> outputEdge = " + value);
        C1422i c1422i = null;
        C1422i c1422i2 = new C1422i(sVar.f8686g.f(), entry.getKey().a(), sVar.f8682c ? this.f8712b : null, entry.getKey().c(), entry.getKey().g());
        int iB = entry.getKey().b();
        value.getClass();
        Q.q.a();
        value.b();
        D0.f.g("Consumer can only be linked once.", !value.f8689j);
        value.f8689j = true;
        s.a aVar = value.f8691l;
        R.b bVarF = R.g.f(aVar.c(), new r(value, aVar, iB, c1422i2, c1422i), androidx.camera.core.impl.utils.executor.a.d());
        bVarF.c(new R.g.b(bVarF, new a(value)), androidx.camera.core.impl.utils.executor.a.d());
    }

    public final void b() {
        this.f8711a.release();
        Q.q.c(new F6.m(this, 14));
    }

    public final c c(W.c cVar) {
        boolean z10;
        Rect rect;
        Q.q.a();
        String str = this.f8714d;
        StringBuilder sbL = B.l.l(str == null ? "" : android.support.v4.media.session.c.k("[", str, "] "), "SurfaceProcessorNode Transform (Processor=");
        u uVar = this.f8711a;
        sbL.append(uVar);
        sbL.append("\n   inputEdge = ");
        s sVar = cVar.f8624a;
        sbL.append(sVar);
        h0.a("SurfaceProcessorNode", sbL.toString());
        List<Y.e> list = cVar.f8625b;
        Iterator<Y.e> it = list.iterator();
        while (it.hasNext()) {
            h0.a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f8713c = new c();
        for (Y.e eVar : list) {
            c cVar2 = this.f8713c;
            Rect rectA = eVar.a();
            int iC = eVar.c();
            boolean zG = eVar.g();
            Matrix matrix = new Matrix(sVar.f8681b);
            Matrix matrixA = Q.r.a(new RectF(rectA), Q.r.i(eVar.d()), iC, zG);
            matrix.postConcat(matrixA);
            D0.f.b(Q.r.e(Q.r.h(Q.r.g(rectA), iC), eVar.d()));
            if (eVar.h()) {
                Rect rectA2 = eVar.a();
                Rect rect2 = sVar.f8683d;
                D0.f.a("Output crop rect " + eVar.a() + " must contain input crop rect " + rect2, rectA2.contains(rect2));
                Rect rect3 = new Rect();
                RectF rectF = new RectF(rect2);
                matrixA.mapRect(rectF);
                rectF.round(rect3);
                rect = rect3;
                z10 = false;
            } else {
                Size sizeD = eVar.d();
                z10 = false;
                rect = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
            }
            androidx.camera.core.impl.f.b bVarI = sVar.f8686g.i();
            bVarI.b(eVar.d());
            cVar2.put(eVar, new s(eVar.e(), eVar.b(), bVarI.a(), matrix, false, rect, sVar.f8688i - iC, -1, sVar.f8684e != zG ? true : z10));
        }
        try {
            uVar.a(sVar.d(this.f8712b, true));
        } catch (m0 e10) {
            h0.c("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
        for (Map.Entry<Y.e, s> entry : this.f8713c.entrySet()) {
            a(sVar, entry);
            entry.getValue().a(new RunnableC0950a(5, this, sVar, entry));
        }
        H1.k kVar = new H1.k(this.f8713c, 2);
        sVar.getClass();
        sVar.f8694o.add(kVar);
        return this.f8713c;
    }
}
