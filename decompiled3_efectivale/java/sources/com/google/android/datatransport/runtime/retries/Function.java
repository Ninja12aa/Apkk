package com.google.android.datatransport.runtime.retries;

import java.lang.Throwable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface Function<TInput, TResult, TException extends Throwable> {
    Object apply(Object obj);
}
