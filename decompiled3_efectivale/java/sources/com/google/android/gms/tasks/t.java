package com.google.android.gms.tasks;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
