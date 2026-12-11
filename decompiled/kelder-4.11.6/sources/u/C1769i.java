package u;

import D.AbstractC0097o;
import D.InterfaceC0110v;
import android.util.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: u.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1769i extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public HashSet f11988a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayMap f11989b;

    @Override // D.AbstractC0097o
    public final void a(int i5) {
        Iterator it = this.f11988a.iterator();
        while (it.hasNext()) {
            AbstractC0097o abstractC0097o = (AbstractC0097o) it.next();
            try {
                ((Executor) this.f11989b.get(abstractC0097o)).execute(new V.r(abstractC0097o, i5, 3));
            } catch (RejectedExecutionException e6) {
                B5.a.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e6);
            }
        }
    }

    @Override // D.AbstractC0097o
    public final void b(int i5, InterfaceC0110v interfaceC0110v) {
        Iterator it = this.f11988a.iterator();
        while (it.hasNext()) {
            AbstractC0097o abstractC0097o = (AbstractC0097o) it.next();
            try {
                ((Executor) this.f11989b.get(abstractC0097o)).execute(new Y0.a(abstractC0097o, i5, interfaceC0110v, 4));
            } catch (RejectedExecutionException e6) {
                B5.a.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e6);
            }
        }
    }

    @Override // D.AbstractC0097o
    public final void c(int i5, D.r rVar) {
        Iterator it = this.f11988a.iterator();
        while (it.hasNext()) {
            AbstractC0097o abstractC0097o = (AbstractC0097o) it.next();
            try {
                ((Executor) this.f11989b.get(abstractC0097o)).execute(new Y0.a(abstractC0097o, i5, rVar, 3));
            } catch (RejectedExecutionException e6) {
                B5.a.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e6);
            }
        }
    }
}
