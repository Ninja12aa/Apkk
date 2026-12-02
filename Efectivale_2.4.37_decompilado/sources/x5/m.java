package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15504a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f15505b;

    public m(Object obj, Function1 function1) {
        this.f15504a = obj;
        this.f15505b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (s5.h.a(this.f15504a, mVar.f15504a) && s5.h.a(this.f15505b, mVar.f15505b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f15504a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (hashCode * 31) + this.f15505b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f15504a + ", onCancellation=" + this.f15505b + ')';
    }
}
