package z7;

import java.io.Serializable;

/* renamed from: z7.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1570d implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final k[] f18070a;

    public C1570d(k[] kVarArr) {
        this.f18070a = kVarArr;
    }

    private final Object readResolve() {
        k kVar = l.f18074a;
        for (k kVar2 : this.f18070a) {
            kVar = kVar.plus(kVar2);
        }
        return kVar;
    }
}
