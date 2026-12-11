package X2;

/* renamed from: X2.j4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0269j4 {
    public static e5.c a(int i5, e5.a aVar, int i6) {
        if ((i6 & 2) != 0) {
            aVar = e5.a.f8747S;
        }
        if (i5 == -2) {
            if (aVar != e5.a.f8747S) {
                return new e5.n(1, aVar);
            }
            e5.g.f8785Q.getClass();
            return new e5.c(e5.f.f8784b);
        }
        if (i5 != -1) {
            return i5 != 0 ? i5 != Integer.MAX_VALUE ? aVar == e5.a.f8747S ? new e5.c(i5) : new e5.n(i5, aVar) : new e5.c(Integer.MAX_VALUE) : aVar == e5.a.f8747S ? new e5.c(0) : new e5.n(1, aVar);
        }
        if (aVar == e5.a.f8747S) {
            return new e5.n(1, e5.a.f8748T);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }
}
