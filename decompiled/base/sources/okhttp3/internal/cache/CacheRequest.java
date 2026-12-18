package okhttp3.internal.cache;

import okio.Sink;

/* compiled from: CacheRequest.kt */
/* loaded from: classes2.dex */
public interface CacheRequest {
    void abort();

    Sink body();
}
