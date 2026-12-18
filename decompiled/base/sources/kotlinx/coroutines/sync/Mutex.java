package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public interface Mutex {
    Object lock(Object obj, Continuation continuation);

    void unlock(Object obj);
}
