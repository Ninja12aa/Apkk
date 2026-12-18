package androidx.datastore.core;

import kotlin.coroutines.Continuation;

/* compiled from: CorruptionHandler.kt */
/* loaded from: classes.dex */
public interface CorruptionHandler {
    Object handleCorruption(CorruptionException corruptionException, Continuation continuation);
}
