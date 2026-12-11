package F4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class k implements d, Serializable {

    /* renamed from: U, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1650U = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "T");

    /* renamed from: S, reason: collision with root package name */
    public volatile R4.a f1651S;

    /* renamed from: T, reason: collision with root package name */
    public volatile Object f1652T;

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new b(getValue());
    }

    @Override // F4.d
    public final Object getValue() {
        Object obj = this.f1652T;
        n nVar = n.f1659a;
        if (obj != nVar) {
            return obj;
        }
        R4.a aVar = this.f1651S;
        if (aVar != null) {
            Object invoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1650U;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != nVar) {
                }
            }
            this.f1651S = null;
            return invoke;
        }
        return this.f1652T;
    }

    public final String toString() {
        return this.f1652T != n.f1659a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
