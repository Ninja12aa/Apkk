package p259q5;

import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import p243p5.h;
import p243p5.l;
import p243p5.o;
import p243p5.p;
import p243p5.q;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E0<R extends o> extends q<R> implements p<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34929a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f34930b;

    public E0(WeakReference weakReference) {
        C3247p.i(weakReference, "GoogleApiClient reference must not be null");
        this.f34930b = weakReference;
        h hVar = (h) weakReference.get();
        new D0(this, hVar != null ? hVar.f() : Looper.getMainLooper());
    }

    @Override // p243p5.p
    public final void a(o oVar) {
        synchronized (this.f34929a) {
            if (oVar.q().t()) {
            } else {
                oVar.q();
                synchronized (this.f34929a) {
                    synchronized (this.f34929a) {
                    }
                }
                if (oVar instanceof l) {
                    try {
                        ((l) oVar).release();
                    } catch (RuntimeException e10) {
                        Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(oVar)), e10);
                    }
                }
            }
        }
    }
}
