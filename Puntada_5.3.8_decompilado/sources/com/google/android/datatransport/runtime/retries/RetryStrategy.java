package com.google.android.datatransport.runtime.retries;

/* loaded from: classes.dex */
public interface RetryStrategy<TInput, TResult> {
    Object shouldRetry(Object obj, Object obj2);
}
