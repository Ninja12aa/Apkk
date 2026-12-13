package x4;

import java.io.Serializable;

/* renamed from: x4.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1460V implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f17513a;

    public C1460V(Object[] objArr) {
        this.f17513a = objArr;
    }

    public Object readResolve() {
        Object[] objArr = this.f17513a;
        int length = objArr.length;
        return length != 0 ? length != 1 ? AbstractC1461W.C(objArr.length, (Object[]) objArr.clone()) : new v0(objArr[0]) : o0.f17581w;
    }
}
