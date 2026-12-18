package io.reactivex.internal.fuseable;

import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, Subscription {
    @Override // org.reactivestreams.Subscription
    /* synthetic */ void cancel();

    @Override // org.reactivestreams.Subscription
    /* synthetic */ void request(long j6);
}
