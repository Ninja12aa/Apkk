package g5;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n implements Lazy, Serializable {

    /* renamed from: b, reason: collision with root package name */
    private Function0 f11907b;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f11908e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f11909f;

    public n(Function0 function0, Object obj) {
        s5.h.f(function0, "initializer");
        this.f11907b = function0;
        this.f11908e = p.f11910a;
        this.f11909f = obj == null ? this : obj;
    }

    public boolean a() {
        if (this.f11908e != p.f11910a) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj;
        Object obj2 = this.f11908e;
        p pVar = p.f11910a;
        if (obj2 != pVar) {
            return obj2;
        }
        synchronized (this.f11909f) {
            obj = this.f11908e;
            if (obj == pVar) {
                Function0 function0 = this.f11907b;
                s5.h.c(function0);
                obj = function0.invoke();
                this.f11908e = obj;
                this.f11907b = null;
            }
        }
        return obj;
    }

    public String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }

    public /* synthetic */ n(Function0 function0, Object obj, int i6, s5.f fVar) {
        this(function0, (i6 & 2) != 0 ? null : obj);
    }
}
