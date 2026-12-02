package androidx.lifecycle;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface LiveDataScope<T> {
    Object emit(Object obj, Continuation continuation);
}
