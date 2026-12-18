package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15490a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f15491b;

    public m(Object obj, Function1 function1) {
        this.f15490a = obj;
        this.f15491b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (s5.h.a(this.f15490a, mVar.f15490a) && s5.h.a(this.f15491b, mVar.f15491b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f15490a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (hashCode * 31) + this.f15491b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f15490a + ", onCancellation=" + this.f15491b + ')';
    }
}
