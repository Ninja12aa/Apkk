package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class j implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8964b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ k f8965e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(k kVar, c cVar) {
        this.f8965e = kVar;
        this.f8964b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        Continuation continuation;
        a0 a0Var4;
        a0 a0Var5;
        if (this.f8964b.l()) {
            a0Var5 = this.f8965e.f8968c;
            a0Var5.s();
            return;
        }
        try {
            continuation = this.f8965e.f8967b;
            Object a7 = continuation.a(this.f8964b);
            a0Var4 = this.f8965e.f8968c;
            a0Var4.r(a7);
        } catch (b e6) {
            if (e6.getCause() instanceof Exception) {
                a0Var3 = this.f8965e.f8968c;
                a0Var3.q((Exception) e6.getCause());
            } else {
                a0Var2 = this.f8965e.f8968c;
                a0Var2.q(e6);
            }
        } catch (Exception e7) {
            a0Var = this.f8965e.f8968c;
            a0Var.q(e7);
        }
    }
}
