package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.messaging.h1;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class WithinAppServiceBinder extends Binder {

    /* renamed from: b, reason: collision with root package name */
    private final IntentHandler f11005b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    interface IntentHandler {
        com.google.android.gms.tasks.c a(Intent intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WithinAppServiceBinder(IntentHandler intentHandler) {
        this.f11005b = intentHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(final h1.a aVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            this.f11005b.a(aVar.f11072a).c(new Executor() { // from class: com.google.firebase.messaging.e1
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            }, new OnCompleteListener() { // from class: com.google.firebase.messaging.d1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void a(com.google.android.gms.tasks.c cVar) {
                    h1.a.this.b();
                }
            });
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
