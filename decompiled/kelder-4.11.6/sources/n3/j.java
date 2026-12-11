package n3;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes.dex */
public final class j implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Object[] f11359S;

    /* renamed from: T, reason: collision with root package name */
    public final Object[] f11360T;

    public j(k kVar) {
        int i5 = ((C1645B) kVar).f11332X;
        Object[] objArr = new Object[i5];
        Object[] objArr2 = new Object[i5];
        T2.g it = kVar.entrySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i6] = entry.getKey();
            objArr2[i6] = entry.getValue();
            i6++;
        }
        this.f11359S = objArr;
        this.f11360T = objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object readResolve() {
        Object[] objArr = this.f11359S;
        boolean z2 = objArr instanceof m;
        Object[] objArr2 = this.f11360T;
        if (!z2) {
            B4.a aVar = new B4.a(objArr.length, 6);
            for (int i5 = 0; i5 < objArr.length; i5++) {
                aVar.i(objArr[i5], objArr2[i5]);
            }
            return aVar.e(true);
        }
        m mVar = (m) objArr;
        B4.a aVar2 = new B4.a(mVar.size(), 6);
        T2.g it = mVar.iterator();
        T2.g it2 = ((AbstractC1651b) objArr2).iterator();
        while (it.hasNext()) {
            aVar2.i(it.next(), it2.next());
        }
        return aVar2.e(true);
    }
}
