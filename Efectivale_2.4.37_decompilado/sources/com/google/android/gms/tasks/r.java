package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8983b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ s f8984e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar, c cVar) {
        this.f8984e = sVar;
        this.f8983b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnFailureListener onFailureListener;
        OnFailureListener onFailureListener2;
        obj = this.f8984e.f8986b;
        synchronized (obj) {
            try {
                s sVar = this.f8984e;
                onFailureListener = sVar.f8987c;
                if (onFailureListener != null) {
                    onFailureListener2 = sVar.f8987c;
                    onFailureListener2.c((Exception) t1.e.m(this.f8983b.i()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
