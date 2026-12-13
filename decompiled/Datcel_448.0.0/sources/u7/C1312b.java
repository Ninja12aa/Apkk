package u7;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: u7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1312b extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    public final int f16651a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1312b(Object instance) {
        this(instance, null);
        kotlin.jvm.internal.k.f(instance, "instance");
    }

    public final boolean equals(Object obj) {
        T t5 = get();
        return t5 != 0 ? (obj instanceof C1312b) && ((C1312b) obj).get() == t5 : obj == this;
    }

    public final int hashCode() {
        return this.f16651a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312b(Object instance, ReferenceQueue referenceQueue) {
        super(instance, referenceQueue);
        kotlin.jvm.internal.k.f(instance, "instance");
        this.f16651a = System.identityHashCode(instance);
    }
}
