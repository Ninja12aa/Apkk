package n3;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class o implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Comparator f11368S;

    /* renamed from: T, reason: collision with root package name */
    public final Object[] f11369T;

    public o(Comparator comparator, Object[] objArr) {
        this.f11368S = comparator;
        this.f11369T = objArr;
    }

    public Object readResolve() {
        n nVar = new n(this.f11368S);
        nVar.b(this.f11369T);
        return nVar.e();
    }
}
