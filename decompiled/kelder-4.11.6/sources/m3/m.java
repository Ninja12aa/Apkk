package m3;

import X2.C4;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class m implements j, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Object f10944S;

    public m(Object obj) {
        this.f10944S = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return C4.a(this.f10944S, ((m) obj).f10944S);
        }
        return false;
    }

    @Override // m3.j
    public final Object get() {
        return this.f10944S;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10944S});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f10944S + ")";
    }
}
