package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Fc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17412a;

    public /* synthetic */ Fc(ListenableFuture listenableFuture) {
        this.f17412a = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        try {
            com.google.common.util.concurrent.t.b(this.f17412a);
        } catch (ExecutionException e10) {
            C1969yd.b().post(new Runnable() { // from class: com.google.android.gms.internal.measurement.Ec
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    throw new RuntimeException(e10.getCause());
                }
            });
        }
    }
}
