package W5;

import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: renamed from: W5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1246k<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f8920a = new K();

    public C1246k() {
    }

    public C1246k(@NonNull AbstractC1236a abstractC1236a) {
        abstractC1236a.b(new H(this));
    }

    public final void a(@NonNull Exception exc) {
        this.f8920a.p(exc);
    }

    public final void b(TResult tresult) {
        this.f8920a.n(tresult);
    }

    public final boolean c(@NonNull Exception exc) {
        K k10 = this.f8920a;
        k10.getClass();
        C3247p.i(exc, "Exception must not be null");
        synchronized (k10.f8911a) {
            try {
                if (k10.f8913c) {
                    return false;
                }
                k10.f8913c = true;
                k10.f8916f = exc;
                k10.f8912b.b(k10);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.f8920a.o(obj);
    }
}
