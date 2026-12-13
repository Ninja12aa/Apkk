package O7;

import Q7.q0;
import a.AbstractC0345a;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5202b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f5201a = i9;
        this.f5202b = obj;
    }

    @Override // O7.e
    public final Iterator iterator() {
        switch (this.f5201a) {
            case 0:
                q0 q0Var = (q0) this.f5202b;
                f fVar = new f();
                fVar.f5200c = AbstractC0345a.e(q0Var, fVar, fVar);
                return fVar;
            case 1:
                return (Iterator) this.f5202b;
            default:
                return new P7.d((String) this.f5202b);
        }
    }
}
