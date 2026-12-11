package F;

import java.util.Enumeration;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class k implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1444a;

    /* renamed from: b, reason: collision with root package name */
    public int f1445b;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        switch (this.f1444a) {
            case 0:
                int i5 = this.f1445b;
                p[] pVarArr = n.f1453c;
                if (i5 < 4) {
                    break;
                }
                break;
            default:
                int i6 = this.f1445b;
                p[] pVarArr2 = n.f1453c;
                if (i6 < 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f1444a) {
            case 0:
                HashMap hashMap = new HashMap();
                for (p pVar : n.f1454d[this.f1445b]) {
                    hashMap.put(pVar.f1466b, pVar);
                }
                this.f1445b++;
                return hashMap;
            default:
                this.f1445b++;
                return new HashMap();
        }
    }
}
