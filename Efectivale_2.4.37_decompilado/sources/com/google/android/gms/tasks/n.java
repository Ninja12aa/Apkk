package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class n implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f8974b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(o oVar) {
        this.f8974b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCanceledListener onCanceledListener;
        OnCanceledListener onCanceledListener2;
        obj = this.f8974b.f8976b;
        synchronized (obj) {
            try {
                o oVar = this.f8974b;
                onCanceledListener = oVar.f8977c;
                if (onCanceledListener != null) {
                    onCanceledListener2 = oVar.f8977c;
                    onCanceledListener2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
