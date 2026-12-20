package io.reactivex.parallel;

import Ic.c;

/* JADX INFO: loaded from: classes3.dex */
public enum ParallelFailureHandling implements c<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // Ic.c
    public ParallelFailureHandling apply(Long l9, Throwable th) {
        return this;
    }
}
