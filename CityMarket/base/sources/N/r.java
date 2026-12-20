package N;

import O.AbstractC0961l;

/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends AbstractC0961l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0912s f4812a;

    public r(C0912s c0912s) {
        this.f4812a = c0912s;
    }

    @Override // O.AbstractC0961l
    public final void d(int i10, int i11) {
        androidx.camera.core.impl.utils.executor.a.d().execute(new C6.f(this, i11, 1));
    }

    @Override // O.AbstractC0961l
    public final void e(int i10) {
        androidx.camera.core.impl.utils.executor.a.d().execute(new C6.h(this, 4));
    }
}
