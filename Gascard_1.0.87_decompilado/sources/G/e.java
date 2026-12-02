package G;

import B.AbstractC0025m0;
import B.H;
import B.I;
import B.w0;
import H.InterfaceC0080i0;
import O2.M0;
import O2.O0;
import O3.y;
import android.util.Log;
import io.sentry.hints.j;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import m0.AbstractC1394c;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements H {

    /* renamed from: L, reason: collision with root package name */
    public y f1030L;

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f1031M;

    /* renamed from: H, reason: collision with root package name */
    public final ArrayDeque f1029H = new ArrayDeque();

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1032Q = false;

    public e(j jVar) {
        M0.a();
        this.f1031M = new ArrayList();
    }

    @Override // B.H
    public final void a(I i6) {
        O0.d().execute(new A.d(6, this));
    }

    public final void b() {
        M0.a();
        new Exception("Camera is closed.", null);
        ArrayDeque arrayDeque = this.f1029H;
        Iterator it = arrayDeque.iterator();
        if (!it.hasNext()) {
            arrayDeque.clear();
            Iterator it2 = new ArrayList(this.f1031M).iterator();
            if (!it2.hasNext()) {
                return;
            }
            AbstractC0025m0.x(it2.next());
            throw null;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final void c() {
        boolean z3;
        int L3;
        M0.a();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.f1032Q) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        y yVar = this.f1030L;
        yVar.getClass();
        M0.a();
        C1567k c1567k = (C1567k) yVar.f3285L;
        c1567k.getClass();
        M0.a();
        if (((w0) c1567k.f12438L) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("The ImageReader is not initialized.", z3);
        w0 w0Var = (w0) c1567k.f12438L;
        synchronized (w0Var.f327M) {
            L3 = ((InterfaceC0080i0) w0Var.f328Q).L() - w0Var.f325H;
        }
        if (L3 == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
        } else {
            if (this.f1029H.poll() == null) {
                Log.d("TakePictureManagerImpl", "No new request.");
                return;
            }
            throw new ClassCastException();
        }
    }
}
