package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class p implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8978b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ q f8979e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(q qVar, c cVar) {
        this.f8979e = qVar;
        this.f8978b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCompleteListener onCompleteListener;
        OnCompleteListener onCompleteListener2;
        obj = this.f8979e.f8981b;
        synchronized (obj) {
            try {
                q qVar = this.f8979e;
                onCompleteListener = qVar.f8982c;
                if (onCompleteListener != null) {
                    onCompleteListener2 = qVar.f8982c;
                    onCompleteListener2.a(this.f8978b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
