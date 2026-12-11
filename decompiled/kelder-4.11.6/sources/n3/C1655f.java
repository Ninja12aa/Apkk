package n3;

import Y2.W;
import java.io.Serializable;

/* renamed from: n3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1655f implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Object[] f11351S;

    public C1655f(Object[] objArr) {
        this.f11351S = objArr;
    }

    public Object readResolve() {
        C1653d c1653d = h.f11355T;
        Object[] objArr = this.f11351S;
        if (objArr.length == 0) {
            return w.f11380W;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        W.a(objArr2.length, objArr2);
        return h.o(objArr2.length, objArr2);
    }
}
