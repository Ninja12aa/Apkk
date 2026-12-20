package androidx.camera.core;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class z0 implements R.c<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f14006a;

    public z0(y0 y0Var, Runnable runnable) {
        this.f14006a = runnable;
    }

    @Override // R.c
    public final void onFailure(Throwable th) {
    }

    @Override // R.c
    public final void onSuccess(Void r10) {
        this.f14006a.run();
    }
}
