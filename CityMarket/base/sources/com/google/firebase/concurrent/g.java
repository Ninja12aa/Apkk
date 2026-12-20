package com.google.firebase.concurrent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f21455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f21456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j.a f21457d;

    public /* synthetic */ g(i iVar, Runnable runnable, j.a aVar, int i10) {
        this.f21454a = i10;
        this.f21455b = iVar;
        this.f21456c = runnable;
        this.f21457d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21454a) {
            case 0:
                i iVar = this.f21455b;
                iVar.getClass();
                iVar.f21461a.execute(new c(this.f21456c, this.f21457d, 0));
                break;
            default:
                i iVar2 = this.f21455b;
                iVar2.getClass();
                iVar2.f21461a.execute(new A3.c(28, this.f21456c, this.f21457d));
                break;
        }
    }
}
