package x4;

import java.util.Comparator;

/* renamed from: x4.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1490z extends AbstractC1441B {
    public static AbstractC1441B f(int i9) {
        return i9 < 0 ? AbstractC1441B.f17482b : i9 > 0 ? AbstractC1441B.f17483c : AbstractC1441B.f17481a;
    }

    @Override // x4.AbstractC1441B
    public final AbstractC1441B a(int i9, int i10) {
        return f(Integer.compare(i9, i10));
    }

    @Override // x4.AbstractC1441B
    public final AbstractC1441B b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // x4.AbstractC1441B
    public final AbstractC1441B c(boolean z8, boolean z9) {
        return f(Boolean.compare(z8, z9));
    }

    @Override // x4.AbstractC1441B
    public final AbstractC1441B d(boolean z8, boolean z9) {
        return f(Boolean.compare(z9, z8));
    }

    @Override // x4.AbstractC1441B
    public final int e() {
        return 0;
    }
}
