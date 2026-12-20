package com.google.firebase.concurrent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f21438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.a f21439c;

    public /* synthetic */ c(Runnable runnable, j.a aVar, int i10) {
        this.f21437a = i10;
        this.f21438b = runnable;
        this.f21439c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        j.a aVar = this.f21439c;
        Runnable runnable = this.f21438b;
        switch (this.f21437a) {
            case 0:
                try {
                    runnable.run();
                    return;
                } catch (Exception e10) {
                    int i10 = j.f21463i;
                    j.this.r(e10);
                    throw e10;
                }
            default:
                j jVar = j.this;
                try {
                    runnable.run();
                    int i11 = j.f21463i;
                    jVar.q(null);
                    return;
                } catch (Exception e11) {
                    int i12 = j.f21463i;
                    jVar.r(e11);
                    return;
                }
        }
    }
}
