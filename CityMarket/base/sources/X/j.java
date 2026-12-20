package X;

import B.l;
import Q.q;
import W.r;
import W.s;
import W.u;
import W.x;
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

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f9239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraInternal f9240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraInternal f9241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f9242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public X.b f9243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9244f;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public class a implements R.c<w0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f9245a;

        public a(s sVar) {
            this.f9245a = sVar;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            s sVar = this.f9245a;
            if (sVar.f8685f == 2 && (th instanceof CancellationException)) {
                h0.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            h0.g("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + x.a(sVar.f8685f), th);
        }

        @Override // R.c
        public final void onSuccess(w0 w0Var) {
            w0 w0Var2 = w0Var;
            w0Var2.getClass();
            try {
                j.this.f9239a.b(w0Var2);
            } catch (m0 e10) {
                h0.c("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static abstract class b {
        public abstract List<d> a();

        public abstract s b();

        public abstract s c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, s> {
    }

    @SuppressLint({"LambdaLast"})
    public j(CameraInternal cameraInternal, CameraInternal cameraInternal2, u uVar, String str) {
        this.f9240b = cameraInternal;
        this.f9241c = cameraInternal2;
        this.f9239a = uVar;
        this.f9244f = str;
    }

    public final void a(CameraInternal cameraInternal, CameraInternal cameraInternal2, s sVar, s sVar2, Map.Entry<d, s> entry) {
        s value = entry.getValue();
        h0.a("DualSurfaceProcessorNode", "     -> outputEdge = " + value);
        C1422i c1422i = new C1422i(sVar.f8686g.f(), entry.getKey().a().a(), sVar.f8682c ? cameraInternal : null, entry.getKey().a().c(), entry.getKey().a().g());
        C1422i c1422i2 = new C1422i(sVar2.f8686g.f(), entry.getKey().b().a(), sVar2.f8682c ? cameraInternal2 : null, entry.getKey().b().c(), entry.getKey().b().g());
        int iB = entry.getKey().a().b();
        value.getClass();
        q.a();
        value.b();
        D0.f.g("Consumer can only be linked once.", !value.f8689j);
        value.f8689j = true;
        s.a aVar = value.f8691l;
        R.b bVarF = R.g.f(aVar.c(), new r(value, aVar, iB, c1422i, c1422i2), androidx.camera.core.impl.utils.executor.a.d());
        bVarF.c(new R.g.b(bVarF, new a(value)), androidx.camera.core.impl.utils.executor.a.d());
    }

    public final c b(X.b bVar) {
        q.a();
        String str = this.f9244f;
        StringBuilder sbL = l.l(str == null ? "" : android.support.v4.media.session.c.k("[", str, "] "), "DualSurfaceProcessorNode Transform Processor = ");
        u uVar = this.f9239a;
        sbL.append(uVar);
        sbL.append("\n   primary input = ");
        sbL.append(bVar.f9208a);
        sbL.append("\n   secondary input = ");
        sbL.append(bVar.f9209b);
        h0.a("DualSurfaceProcessorNode", sbL.toString());
        Iterator<d> it = bVar.f9210c.iterator();
        while (it.hasNext()) {
            h0.a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f9243e = bVar;
        this.f9242d = new c();
        X.b bVar2 = this.f9243e;
        final s sVar = bVar2.f9208a;
        final s sVar2 = bVar2.f9209b;
        for (d dVar : bVar2.f9210c) {
            c cVar = this.f9242d;
            Y.e eVarA = dVar.a();
            Rect rectA = eVarA.a();
            int iC = eVarA.c();
            boolean zG = eVarA.g();
            Matrix matrix = new Matrix(sVar.f8681b);
            matrix.postConcat(Q.r.a(new RectF(rectA), Q.r.i(eVarA.d()), iC, zG));
            D0.f.b(Q.r.e(Q.r.h(Q.r.g(rectA), iC), eVarA.d()));
            Size sizeD = eVarA.d();
            Rect rect = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
            androidx.camera.core.impl.f.b bVarI = sVar.f8686g.i();
            bVarI.b(eVarA.d());
            cVar.put(dVar, new s(eVarA.e(), eVarA.b(), bVarI.a(), matrix, false, rect, sVar.f8688i - iC, -1, sVar.f8684e != zG));
        }
        try {
            uVar.a(sVar.d(this.f9240b, true));
        } catch (m0 e10) {
            h0.c("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
        try {
            uVar.a(sVar2.d(this.f9241c, false));
        } catch (m0 e11) {
            h0.c("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e11);
        }
        for (final Map.Entry<d, s> entry : this.f9242d.entrySet()) {
            final CameraInternal cameraInternal = this.f9240b;
            final CameraInternal cameraInternal2 = this.f9241c;
            a(cameraInternal, cameraInternal2, sVar, sVar2, entry);
            entry.getValue().a(new Runnable() { // from class: X.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9233a.a(cameraInternal, cameraInternal2, sVar, sVar2, entry);
                }
            });
        }
        return this.f9242d;
    }
}
