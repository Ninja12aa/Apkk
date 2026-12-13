package x4;

import java.io.Serializable;

/* renamed from: x4.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1449J implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f17495a;

    public C1449J(Object[] objArr) {
        this.f17495a = objArr;
    }

    public Object readResolve() {
        return AbstractC1451L.E(this.f17495a);
    }
}
