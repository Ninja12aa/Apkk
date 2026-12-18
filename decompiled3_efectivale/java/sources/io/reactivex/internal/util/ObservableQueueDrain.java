package io.reactivex.internal.util;

import io.reactivex.Observer;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface ObservableQueueDrain<T, U> {
    void accept(Observer<? super U> observer, T t6);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i6);
}
