package x4;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: x4.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1483s extends h0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final w4.d f17596a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f17597b;

    public C1483s(w4.d dVar, h0 h0Var) {
        this.f17596a = dVar;
        this.f17597b = h0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        w4.d dVar = this.f17596a;
        return this.f17597b.compare(dVar.apply(obj), dVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1483s) {
            C1483s c1483s = (C1483s) obj;
            if (this.f17596a.equals(c1483s.f17596a) && this.f17597b.equals(c1483s.f17597b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17596a, this.f17597b});
    }

    public final String toString() {
        return this.f17597b + ".onResultOf(" + this.f17596a + ")";
    }
}
