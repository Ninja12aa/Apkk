package s5;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1687o implements Lazy, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public Function0 f12853H;

    /* renamed from: L, reason: collision with root package name */
    public Object f12854L;

    private final Object writeReplace() {
        return new C1673a(getValue());
    }

    @Override // kotlin.Lazy
    public final boolean a() {
        if (this.f12854L != C1684l.f12851a) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this.f12854L == C1684l.f12851a) {
            Function0 function0 = this.f12853H;
            G5.i.c(function0);
            this.f12854L = function0.invoke();
            this.f12853H = null;
        }
        return this.f12854L;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
