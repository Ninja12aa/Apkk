package com.google.android.gms.tasks;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
