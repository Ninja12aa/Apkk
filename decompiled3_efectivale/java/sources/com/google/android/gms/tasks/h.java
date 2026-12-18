package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class h implements zzae {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f8955a = new CountDownLatch(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h(g gVar) {
    }

    public final void a() {
        this.f8955a.await();
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void b() {
        this.f8955a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void c(Exception exc) {
        this.f8955a.countDown();
    }

    public final boolean d(long j6, TimeUnit timeUnit) {
        return this.f8955a.await(j6, timeUnit);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f8955a.countDown();
    }
}
