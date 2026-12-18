package com.google.firebase.analytics;

import androidx.documentfile.provider.DocumentsContractApi19$$ExternalSyntheticAutoCloseableForwarder1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-api@@21.3.0 */
/* loaded from: classes.dex */
final class zza extends ThreadPoolExecutor implements AutoCloseable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(FirebaseAnalytics firebaseAnalytics, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue) {
        super(0, 1, 30L, timeUnit, blockingQueue);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        DocumentsContractApi19$$ExternalSyntheticAutoCloseableForwarder1.m(this);
    }
}
