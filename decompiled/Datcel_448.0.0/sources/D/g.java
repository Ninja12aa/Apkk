package D;

import java.util.Iterator;

/* loaded from: classes.dex */
public class g extends f {
    public int m;

    public g(m mVar) {
        super(mVar);
        if (mVar instanceof j) {
            this.f1217e = 2;
        } else {
            this.f1217e = 3;
        }
    }

    @Override // D.f
    public final void d(int i9) {
        if (this.f1222j) {
            return;
        }
        this.f1222j = true;
        this.f1219g = i9;
        Iterator it = this.f1223k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.a(dVar);
        }
    }
}
