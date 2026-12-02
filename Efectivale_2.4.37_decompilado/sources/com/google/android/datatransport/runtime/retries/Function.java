package com.google.android.datatransport.runtime.retries;

import java.lang.Throwable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface Function<TInput, TResult, TException extends Throwable> {
    Object apply(Object obj);
}
