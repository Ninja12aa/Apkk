package e1;

import C0.C0058o;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class x extends s {
    public int p0;

    /* renamed from: n0, reason: collision with root package name */
    public ArrayList f8609n0 = new ArrayList();

    /* renamed from: o0, reason: collision with root package name */
    public boolean f8610o0 = true;
    public boolean q0 = false;

    /* renamed from: r0, reason: collision with root package name */
    public int f8611r0 = 0;

    @Override // e1.s
    public final void A(View view) {
        for (int i5 = 0; i5 < this.f8609n0.size(); i5++) {
            ((s) this.f8609n0.get(i5)).A(view);
        }
        this.f8587V.remove(view);
    }

    @Override // e1.s
    public final void B(View view) {
        super.B(view);
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).B(view);
        }
    }

    @Override // e1.s
    public final void C() {
        if (this.f8609n0.isEmpty()) {
            I();
            q();
            return;
        }
        C1295h c1295h = new C1295h();
        c1295h.f8562b = this;
        Iterator it = this.f8609n0.iterator();
        while (it.hasNext()) {
            ((s) it.next()).b(c1295h);
        }
        this.p0 = this.f8609n0.size();
        if (this.f8610o0) {
            Iterator it2 = this.f8609n0.iterator();
            while (it2.hasNext()) {
                ((s) it2.next()).C();
            }
            return;
        }
        for (int i5 = 1; i5 < this.f8609n0.size(); i5++) {
            ((s) this.f8609n0.get(i5 - 1)).b(new C1295h(1, (s) this.f8609n0.get(i5)));
        }
        s sVar = (s) this.f8609n0.get(0);
        if (sVar != null) {
            sVar.C();
        }
    }

    @Override // e1.s
    public final void D(C1297j c1297j) {
        this.f8600i0 = c1297j;
        this.f8611r0 |= 8;
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).D(c1297j);
        }
    }

    @Override // e1.s
    public final void E() {
        this.f8611r0 |= 1;
        ArrayList arrayList = this.f8609n0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((s) this.f8609n0.get(i5)).E();
            }
        }
    }

    @Override // e1.s
    public final void F(W2.u uVar) {
        super.F(uVar);
        this.f8611r0 |= 4;
        if (this.f8609n0 != null) {
            for (int i5 = 0; i5 < this.f8609n0.size(); i5++) {
                ((s) this.f8609n0.get(i5)).F(uVar);
            }
        }
    }

    @Override // e1.s
    public final void G() {
        this.f8611r0 |= 2;
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).G();
        }
    }

    @Override // e1.s
    public final void H(long j) {
        this.f8585T = j;
    }

    @Override // e1.s
    public final String J(String str) {
        String J5 = super.J(str);
        for (int i5 = 0; i5 < this.f8609n0.size(); i5++) {
            StringBuilder sb = new StringBuilder();
            sb.append(J5);
            sb.append("\n");
            sb.append(((s) this.f8609n0.get(i5)).J(str + "  "));
            J5 = sb.toString();
        }
        return J5;
    }

    public final void K(s sVar) {
        this.f8609n0.add(sVar);
        sVar.f8590Y = this;
        if ((this.f8611r0 & 1) != 0) {
            sVar.E();
        }
        if ((this.f8611r0 & 2) != 0) {
            sVar.G();
        }
        if ((this.f8611r0 & 4) != 0) {
            sVar.F(this.f8601j0);
        }
        if ((this.f8611r0 & 8) != 0) {
            sVar.D(this.f8600i0);
        }
    }

    @Override // e1.s
    public final void e(View view) {
        for (int i5 = 0; i5 < this.f8609n0.size(); i5++) {
            ((s) this.f8609n0.get(i5)).e(view);
        }
        this.f8587V.add(view);
    }

    @Override // e1.s
    public final void g() {
        super.g();
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).g();
        }
    }

    @Override // e1.s
    public final void h(z zVar) {
        if (w(zVar.f8616b)) {
            Iterator it = this.f8609n0.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                if (sVar.w(zVar.f8616b)) {
                    sVar.h(zVar);
                    zVar.f8617c.add(sVar);
                }
            }
        }
    }

    @Override // e1.s
    public final void j(z zVar) {
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).j(zVar);
        }
    }

    @Override // e1.s
    public final void k(z zVar) {
        if (w(zVar.f8616b)) {
            Iterator it = this.f8609n0.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                if (sVar.w(zVar.f8616b)) {
                    sVar.k(zVar);
                    zVar.f8617c.add(sVar);
                }
            }
        }
    }

    @Override // e1.s
    /* renamed from: n */
    public final s clone() {
        x xVar = (x) super.clone();
        xVar.f8609n0 = new ArrayList();
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            s clone = ((s) this.f8609n0.get(i5)).clone();
            xVar.f8609n0.add(clone);
            clone.f8590Y = xVar;
        }
        return xVar;
    }

    @Override // e1.s
    public final void p(ViewGroup viewGroup, C0058o c0058o, C0058o c0058o2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f8585T;
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            s sVar = (s) this.f8609n0.get(i5);
            if (j > 0 && (this.f8610o0 || i5 == 0)) {
                long j6 = sVar.f8585T;
                if (j6 > 0) {
                    sVar.H(j6 + j);
                } else {
                    sVar.H(j);
                }
            }
            sVar.p(viewGroup, c0058o, c0058o2, arrayList, arrayList2);
        }
    }

    @Override // e1.s
    public final void y(ViewGroup viewGroup) {
        super.y(viewGroup);
        int size = this.f8609n0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((s) this.f8609n0.get(i5)).y(viewGroup);
        }
    }
}
