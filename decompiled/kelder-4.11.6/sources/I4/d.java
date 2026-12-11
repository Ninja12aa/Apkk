package I4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class d implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final k[] f2126S;

    public d(k[] kVarArr) {
        this.f2126S = kVarArr;
    }

    private final Object readResolve() {
        k kVar = l.f2130S;
        for (k kVar2 : this.f2126S) {
            kVar = kVar.m(kVar2);
        }
        return kVar;
    }
}
