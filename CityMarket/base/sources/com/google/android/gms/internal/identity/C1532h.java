package com.google.android.gms.internal.identity;

import N5.f;
import W5.C1246k;
import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p243p5.h;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1532h {
    public final Location a(h hVar) throws Throwable {
        boolean zAwait;
        boolean z10 = false;
        C3247p.a("GoogleApiClient parameter is required.", hVar != null);
        T t10 = (T) hVar.e(C1538n.f17248k);
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C1246k c1246k = new C1246k();
        try {
            f.a aVar = new f.a();
            t10.H(new f(aVar.f5030a, aVar.f5031b, aVar.f5032c, aVar.f5033d), c1246k);
            c1246k.f8920a.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.j
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    if (task.isSuccessful()) {
                        atomicReference.set((Location) task.getResult());
                    }
                    countDownLatch.countDown();
                }
            });
            try {
                long nanos = TimeUnit.SECONDS.toNanos(30L);
                long jNanoTime = System.nanoTime() + nanos;
                while (true) {
                    try {
                        try {
                            zAwait = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                            break;
                        } catch (Throwable th) {
                            th = th;
                            z10 = true;
                            if (z10) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        nanos = jNanoTime - System.nanoTime();
                        z10 = true;
                    }
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                if (zAwait) {
                    return (Location) atomicReference.get();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
