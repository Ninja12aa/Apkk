package s5;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1682j implements Lazy, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public Function0 f12845H;

    /* renamed from: L, reason: collision with root package name */
    public volatile Object f12846L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f12847M;

    public C1682j(Function0 function0) {
        G5.i.f("initializer", function0);
        this.f12845H = function0;
        this.f12846L = C1684l.f12851a;
        this.f12847M = this;
    }

    private final Object writeReplace() {
        return new C1673a(getValue());
    }

    @Override // kotlin.Lazy
    public final boolean a() {
        if (this.f12846L != C1684l.f12851a) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f12846L;
        C1684l c1684l = C1684l.f12851a;
        if (obj2 != c1684l) {
            return obj2;
        }
        synchronized (this.f12847M) {
            obj = this.f12846L;
            if (obj == c1684l) {
                Function0 function0 = this.f12845H;
                G5.i.c(function0);
                obj = function0.invoke();
                this.f12846L = obj;
                this.f12845H = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
