package n3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class l implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Object[] f11364S;

    public l(Object[] objArr) {
        this.f11364S = objArr;
    }

    public Object readResolve() {
        Object[] objArr = this.f11364S;
        int length = objArr.length;
        return length != 0 ? length != 1 ? m.p(objArr.length, (Object[]) objArr.clone()) : new C1648E(objArr[0]) : C1646C.f11334b0;
    }
}
