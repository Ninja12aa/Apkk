package androidx.datastore.core;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface ReadScope<T> extends Closeable {
    Object readData(Continuation continuation);
}
