package g5;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements Lazy, Serializable {

    /* renamed from: b, reason: collision with root package name */
    private Function0 f11910b;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f11911e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f11912f;

    public n(Function0 function0, Object obj) {
        s5.h.f(function0, "initializer");
        this.f11910b = function0;
        this.f11911e = p.f11913a;
        this.f11912f = obj == null ? this : obj;
    }

    public boolean a() {
        if (this.f11911e != p.f11913a) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj;
        Object obj2 = this.f11911e;
        p pVar = p.f11913a;
        if (obj2 != pVar) {
            return obj2;
        }
        synchronized (this.f11912f) {
            obj = this.f11911e;
            if (obj == pVar) {
                Function0 function0 = this.f11910b;
                s5.h.c(function0);
                obj = function0.invoke();
                this.f11911e = obj;
                this.f11910b = null;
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
