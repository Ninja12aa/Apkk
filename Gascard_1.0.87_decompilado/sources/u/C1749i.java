package u;

import H.AbstractC0089n;
import H.InterfaceC0104v;
import android.util.ArrayMap;
import io.flutter.plugin.platform.RunnableC1060f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1749i extends AbstractC0089n {

    /* renamed from: a, reason: collision with root package name */
    public HashSet f13255a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayMap f13256b;

    @Override // H.AbstractC0089n
    public final void a(int i6) {
        Iterator it = this.f13255a.iterator();
        while (it.hasNext()) {
            AbstractC0089n abstractC0089n = (AbstractC0089n) it.next();
            try {
                ((Executor) this.f13256b.get(abstractC0089n)).execute(new RunnableC1060f(abstractC0089n, i6, 1));
            } catch (RejectedExecutionException e5) {
                E1.x.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e5);
            }
        }
    }

    @Override // H.AbstractC0089n
    public final void b(int i6, InterfaceC0104v interfaceC0104v) {
        Iterator it = this.f13255a.iterator();
        while (it.hasNext()) {
            AbstractC0089n abstractC0089n = (AbstractC0089n) it.next();
            try {
                ((Executor) this.f13256b.get(abstractC0089n)).execute(new J0.a(abstractC0089n, i6, interfaceC0104v, 4));
            } catch (RejectedExecutionException e5) {
                E1.x.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e5);
            }
        }
    }

    @Override // H.AbstractC0089n
    public final void c(int i6, N2.u uVar) {
        Iterator it = this.f13255a.iterator();
        while (it.hasNext()) {
            AbstractC0089n abstractC0089n = (AbstractC0089n) it.next();
            try {
                ((Executor) this.f13256b.get(abstractC0089n)).execute(new J0.a(abstractC0089n, i6, uVar, 3));
            } catch (RejectedExecutionException e5) {
                E1.x.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e5);
            }
        }
    }
}
