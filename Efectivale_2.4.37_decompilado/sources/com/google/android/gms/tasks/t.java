package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class t implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8988b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f8989e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(u uVar, c cVar) {
        this.f8989e = uVar;
        this.f8988b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnSuccessListener onSuccessListener;
        OnSuccessListener onSuccessListener2;
        obj = this.f8989e.f8991b;
        synchronized (obj) {
            try {
                u uVar = this.f8989e;
                onSuccessListener = uVar.f8992c;
                if (onSuccessListener != null) {
                    onSuccessListener2 = uVar.f8992c;
                    onSuccessListener2.onSuccess(this.f8988b.j());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
