package p259q5;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC3202k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f34993a;

    public S(T t10) {
        this.f34993a = new WeakReference(t10);
    }

    @Override // p259q5.AbstractC3202k0
    public final void a() {
        T t10 = (T) this.f34993a.get();
        if (t10 == null) {
            return;
        }
        t10.l();
    }
}
