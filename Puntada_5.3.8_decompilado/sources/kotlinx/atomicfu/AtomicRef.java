package kotlinx.atomicfu;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.atomicfu.TraceBase;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class AtomicRef<T> {
    private static final Companion Companion = new Companion(null);
    private static final AtomicReferenceFieldUpdater FU = AtomicReferenceFieldUpdater.newUpdater(AtomicRef.class, Object.class, "value");
    private final TraceBase trace;
    private volatile Object value;

    public AtomicRef(Object obj, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.trace = trace;
        this.value = obj;
    }

    @NotNull
    public final TraceBase getTrace() {
        return this.trace;
    }

    public final T getValue() {
        return (T) this.value;
    }

    public final void setValue(T t) {
        this.value = t;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("set(" + t + ')');
        }
    }

    private final T getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return getValue();
    }

    private final void setValue(Object obj, KProperty property, T t) {
        Intrinsics.checkNotNullParameter(property, "property");
        setValue(t);
    }

    public final void lazySet(T t) {
        FU.lazySet(this, t);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("lazySet(" + t + ')');
        }
    }

    public final boolean compareAndSet(T t, T t2) {
        TraceBase traceBase;
        boolean m = AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(FU, this, t, t2);
        if (m && (traceBase = this.trace) != TraceBase.None.INSTANCE) {
            traceBase.append("CAS(" + t + ", " + t2 + ')');
        }
        return m;
    }

    public final T getAndSet(T t) {
        T t2 = (T) FU.getAndSet(this, t);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("getAndSet(" + t + "):" + t2);
        }
        return t2;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    /* loaded from: classes2.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
