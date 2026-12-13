package x4;

import java.io.Serializable;
import java.util.Map;

/* renamed from: x4.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1455P implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f17504a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f17505b;

    public C1455P(AbstractC1456Q abstractC1456Q) {
        int i9 = ((n0) abstractC1456Q).f17579f;
        Object[] objArr = new Object[i9];
        Object[] objArr2 = new Object[i9];
        x0 it = abstractC1456Q.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i10] = entry.getKey();
            objArr2[i10] = entry.getValue();
            i10++;
        }
        this.f17504a = objArr;
        this.f17505b = objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object readResolve() {
        Object[] objArr = this.f17504a;
        boolean z8 = objArr instanceof AbstractC1461W;
        Object[] objArr2 = this.f17505b;
        if (!z8) {
            D0.k kVar = new D0.k(objArr.length, 14);
            for (int i9 = 0; i9 < objArr.length; i9++) {
                kVar.o(objArr[i9], objArr2[i9]);
            }
            return kVar.f();
        }
        AbstractC1461W abstractC1461W = (AbstractC1461W) objArr;
        D0.k kVar2 = new D0.k(abstractC1461W.size(), 14);
        x0 it = abstractC1461W.iterator();
        x0 it2 = ((AbstractC1445F) objArr2).iterator();
        while (it.hasNext()) {
            kVar2.o(it.next(), it2.next());
        }
        return kVar2.f();
    }
}
