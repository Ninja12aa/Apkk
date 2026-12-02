package io.reactivex.internal.util;

import io.reactivex.Observer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ObservableQueueDrain<T, U> {
    void accept(Observer<? super U> observer, T t6);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i6);
}
