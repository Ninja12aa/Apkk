package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder;
import com.google.android.gms.location.FusedLocationProviderApi;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements FusedLocationProviderApi {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ com.google.android.gms.tasks.d d(final BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        dVar.a().b(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void a(com.google.android.gms.tasks.c cVar) {
                BaseImplementation$ResultHolder baseImplementation$ResultHolder2 = BaseImplementation$ResultHolder.this;
                if (cVar.n()) {
                    baseImplementation$ResultHolder2.b(Status.f7060i);
                    return;
                }
                if (cVar.l()) {
                    baseImplementation$ResultHolder2.a(Status.f7064m);
                    return;
                }
                Exception i6 = cVar.i();
                if (i6 instanceof q1.a) {
                    baseImplementation$ResultHolder2.a(((q1.a) i6).a());
                } else {
                    baseImplementation$ResultHolder2.a(Status.f7062k);
                }
            }
        });
        return dVar;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final Location a(GoogleApiClient googleApiClient) {
        boolean z6;
        boolean await;
        boolean z7 = false;
        if (googleApiClient != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "GoogleApiClient parameter is required.");
        v vVar = (v) googleApiClient.f(k.f7653k);
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        try {
            vVar.s0(new LastLocationRequest.a().a(), dVar);
            dVar.a().b(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.c
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void a(com.google.android.gms.tasks.c cVar) {
                    AtomicReference atomicReference2 = atomicReference;
                    CountDownLatch countDownLatch2 = countDownLatch;
                    if (cVar.n()) {
                        atomicReference2.set((Location) cVar.j());
                    }
                    countDownLatch2.countDown();
                }
            });
            try {
                long nanos = TimeUnit.SECONDS.toNanos(30L);
                long nanoTime = System.nanoTime() + nanos;
                while (true) {
                    try {
                        try {
                            await = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            nanos = nanoTime - System.nanoTime();
                            z7 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        z7 = true;
                        if (z7) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z7) {
                    Thread.currentThread().interrupt();
                }
                if (!await) {
                    return null;
                }
                return (Location) atomicReference.get();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult b(GoogleApiClient googleApiClient, LocationListener locationListener) {
        return googleApiClient.e(new e(this, googleApiClient, locationListener));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult c(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener) {
        Looper myLooper = Looper.myLooper();
        t1.e.n(myLooper, "invalid null looper");
        return googleApiClient.e(new d(this, googleApiClient, com.google.android.gms.common.api.internal.c.a(locationListener, myLooper, LocationListener.class.getSimpleName()), locationRequest));
    }
}
