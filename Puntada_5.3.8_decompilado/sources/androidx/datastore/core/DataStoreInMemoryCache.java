package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes.dex */
public final class DataStoreInMemoryCache {
    private final MutableStateFlow cachedValue;

    public DataStoreInMemoryCache() {
        UnInitialized unInitialized = UnInitialized.INSTANCE;
        Intrinsics.checkNotNull(unInitialized, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.cachedValue = StateFlowKt.MutableStateFlow(unInitialized);
    }

    public final State getCurrentState() {
        return (State) this.cachedValue.getValue();
    }

    public final Flow getFlow() {
        return this.cachedValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r6.getVersion() > r2.getVersion()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final State tryUpdate(State newState) {
        Object value;
        State state;
        Intrinsics.checkNotNullParameter(newState, "newState");
        MutableStateFlow mutableStateFlow = this.cachedValue;
        do {
            value = mutableStateFlow.getValue();
            state = (State) value;
            if (!(state instanceof ReadException ? true : Intrinsics.areEqual(state, UnInitialized.INSTANCE))) {
                if (!(state instanceof Data)) {
                    if (!(state instanceof Final)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            state = newState;
        } while (!mutableStateFlow.compareAndSet(value, state));
        return state;
    }
}
