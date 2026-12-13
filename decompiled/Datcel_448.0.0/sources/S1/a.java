package S1;

import J5.B;
import android.animation.TimeInterpolator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import r2.AbstractC1195i;
import z5.C1563d;

/* loaded from: classes.dex */
public final class a extends m {

    /* renamed from: J, reason: collision with root package name */
    public ArrayList f6201J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f6202K;

    /* renamed from: L, reason: collision with root package name */
    public int f6203L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f6204M;

    /* renamed from: N, reason: collision with root package name */
    public int f6205N;

    @Override // S1.m
    public final void A(TimeInterpolator timeInterpolator) {
        this.f6205N |= 1;
        ArrayList arrayList = this.f6201J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((m) this.f6201J.get(i9)).A(timeInterpolator);
            }
        }
        this.f6247d = timeInterpolator;
    }

    @Override // S1.m
    public final void B(C1563d c1563d) {
        super.B(c1563d);
        this.f6205N |= 4;
        if (this.f6201J != null) {
            for (int i9 = 0; i9 < this.f6201J.size(); i9++) {
                ((m) this.f6201J.get(i9)).B(c1563d);
            }
        }
    }

    @Override // S1.m
    public final void C() {
        this.f6205N |= 2;
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).C();
        }
    }

    @Override // S1.m
    public final void D(long j9) {
        this.f6245b = j9;
    }

    @Override // S1.m
    public final String F(String str) {
        String F5 = super.F(str);
        for (int i9 = 0; i9 < this.f6201J.size(); i9++) {
            StringBuilder c3 = B.j.c(F5, "\n");
            c3.append(((m) this.f6201J.get(i9)).F(str + "  "));
            F5 = c3.toString();
        }
        return F5;
    }

    public final void G(m mVar) {
        this.f6201J.add(mVar);
        mVar.f6252v = this;
        long j9 = this.f6246c;
        if (j9 >= 0) {
            mVar.y(j9);
        }
        if ((this.f6205N & 1) != 0) {
            mVar.A(this.f6247d);
        }
        if ((this.f6205N & 2) != 0) {
            mVar.C();
        }
        if ((this.f6205N & 4) != 0) {
            mVar.B(this.f6243F);
        }
        if ((this.f6205N & 8) != 0) {
            mVar.z(null);
        }
    }

    @Override // S1.m
    public final void c() {
        super.c();
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).c();
        }
    }

    @Override // S1.m
    public final void d(s sVar) {
        if (s(sVar.f6268b)) {
            Iterator it = this.f6201J.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.s(sVar.f6268b)) {
                    mVar.d(sVar);
                    sVar.f6269c.add(mVar);
                }
            }
        }
    }

    @Override // S1.m
    public final void f(s sVar) {
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).f(sVar);
        }
    }

    @Override // S1.m
    public final void g(s sVar) {
        if (s(sVar.f6268b)) {
            Iterator it = this.f6201J.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.s(sVar.f6268b)) {
                    mVar.g(sVar);
                    sVar.f6269c.add(mVar);
                }
            }
        }
    }

    @Override // S1.m
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final m clone() {
        a aVar = (a) super.clone();
        aVar.f6201J = new ArrayList();
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            m clone = ((m) this.f6201J.get(i9)).clone();
            aVar.f6201J.add(clone);
            clone.f6252v = aVar;
        }
        return aVar;
    }

    @Override // S1.m
    public final void l(FrameLayout frameLayout, B b9, B b10, ArrayList arrayList, ArrayList arrayList2) {
        long j9 = this.f6245b;
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) this.f6201J.get(i9);
            if (j9 > 0 && (this.f6202K || i9 == 0)) {
                long j10 = mVar.f6245b;
                if (j10 > 0) {
                    mVar.D(j10 + j9);
                } else {
                    mVar.D(j9);
                }
            }
            mVar.l(frameLayout, b9, b10, arrayList, arrayList2);
        }
    }

    @Override // S1.m
    public final void u(ViewGroup viewGroup) {
        super.u(viewGroup);
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).u(viewGroup);
        }
    }

    @Override // S1.m
    public final void w(FrameLayout frameLayout) {
        super.w(frameLayout);
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).w(frameLayout);
        }
    }

    @Override // S1.m
    public final void x() {
        if (this.f6201J.isEmpty()) {
            E();
            m();
            return;
        }
        h hVar = new h();
        hVar.f6224b = this;
        Iterator it = this.f6201J.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(hVar);
        }
        this.f6203L = this.f6201J.size();
        if (this.f6202K) {
            Iterator it2 = this.f6201J.iterator();
            while (it2.hasNext()) {
                ((m) it2.next()).x();
            }
            return;
        }
        for (int i9 = 1; i9 < this.f6201J.size(); i9++) {
            ((m) this.f6201J.get(i9 - 1)).a(new h((m) this.f6201J.get(i9), 1));
        }
        m mVar = (m) this.f6201J.get(0);
        if (mVar != null) {
            mVar.x();
        }
    }

    @Override // S1.m
    public final void y(long j9) {
        ArrayList arrayList;
        this.f6246c = j9;
        if (j9 < 0 || (arrayList = this.f6201J) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).y(j9);
        }
    }

    @Override // S1.m
    public final void z(AbstractC1195i abstractC1195i) {
        this.f6205N |= 8;
        int size = this.f6201J.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((m) this.f6201J.get(i9)).z(abstractC1195i);
        }
    }
}
