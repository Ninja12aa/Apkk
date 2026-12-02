package s5;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1681i implements Lazy, Serializable {

    /* renamed from: M, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f12842M = AtomicReferenceFieldUpdater.newUpdater(C1681i.class, Object.class, "L");

    /* renamed from: H, reason: collision with root package name */
    public volatile Function0 f12843H;

    /* renamed from: L, reason: collision with root package name */
    public volatile Object f12844L;

    private final Object writeReplace() {
        return new C1673a(getValue());
    }

    @Override // kotlin.Lazy
    public final boolean a() {
        if (this.f12844L != C1684l.f12851a) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this.f12844L;
        C1684l c1684l = C1684l.f12851a;
        if (obj != c1684l) {
            return obj;
        }
        Function0 function0 = this.f12843H;
        if (function0 != null) {
            Object invoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12842M;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c1684l, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != c1684l) {
                }
            }
            this.f12843H = null;
            return invoke;
        }
        return this.f12844L;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
