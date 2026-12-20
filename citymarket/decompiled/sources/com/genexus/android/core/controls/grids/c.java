package com.genexus.android.core.controls.grids;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.SectionIndexer;
import com.genexus.android.core.controls.p0;
import d4.o;
import java.util.ArrayList;
import java.util.Collections;
import k3.n;
import u3.g0;

/* loaded from: classes.dex */
public class c extends BaseAdapter implements i, SectionIndexer {

    /* renamed from: a, reason: collision with root package name */
    private final e f6757a;

    /* renamed from: b, reason: collision with root package name */
    private final n f6758b;

    /* renamed from: c, reason: collision with root package name */
    private o f6759c;

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f6760d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6762f;

    /* renamed from: g, reason: collision with root package name */
    private h f6763g = null;

    /* renamed from: e, reason: collision with root package name */
    private int f6761e = -1;

    public c(Context context, e eVar, n nVar) {
        this.f6757a = eVar;
        this.f6758b = nVar;
    }

    private r3.b j() {
        int i10 = this.f6761e;
        if (i10 < 0 || i10 >= getCount()) {
            return null;
        }
        return a(this.f6761e);
    }

    private boolean m(int i10) {
        r3.b a10 = a(i10);
        return a10 != null && n(a10);
    }

    private boolean n(r3.b bVar) {
        if (bVar.S()) {
            return true;
        }
        return this.f6761e != -1 && g(bVar) == this.f6761e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        if (this.f6758b.g2() == n.b.KeepWhileExecuting) {
            g0.f34458c.h(new p0(this));
        }
    }

    @Override // com.genexus.android.core.controls.grids.i
    public r3.b a(int i10) {
        ArrayList arrayList = this.f6760d;
        if (arrayList != null) {
            return (r3.b) arrayList.get(i10);
        }
        return null;
    }

    public void c(n nVar) {
        int i10;
        p3.j themeClass = nVar.getThemeClass();
        if (themeClass == null || !themeClass.r2()) {
            i10 = 0;
        } else {
            p3.f D1 = themeClass.D1();
            i10 = D1.f32564a + D1.f32566c;
        }
        if (themeClass != null && themeClass.s2()) {
            p3.f H1 = themeClass.H1();
            i10 += H1.f32564a + H1.f32566c;
        }
        if (i10 > 0) {
            this.f6757a.W(i10);
        }
    }

    public void d() {
        this.f6761e = -1;
        notifyDataSetChanged();
    }

    public void e(int i10, boolean z10) {
        if (this.f6758b.g2() != n.b.NoSelection && i10 >= 0 && i10 < getCount()) {
            r3.b j10 = j();
            if (this.f6761e != -1) {
                this.f6761e = -1;
                if (z10) {
                    this.f6757a.s().y(this.f6757a.u(), "SelectionChanged");
                }
                if (this.f6757a.D(j10)) {
                    notifyDataSetChanged();
                }
            }
        }
    }

    public CharSequence f(int i10) {
        return this.f6757a.v(a(i10));
    }

    public int g(r3.b bVar) {
        ArrayList arrayList = this.f6760d;
        if (arrayList != null) {
            return arrayList.indexOf(bVar);
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f6760d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.genexus.android.core.controls.grids.i
    public o getData() {
        return this.f6759c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return a(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i10) {
        r3.b a10 = a(i10);
        if (a10 != null) {
            boolean z10 = i10 % 2 == 0;
            k3.g0 y10 = this.f6757a.y(a10, z10, n(a10));
            if (y10 != null) {
                return this.f6758b.a2(z10).indexOf(y10);
            }
        }
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i10) {
        return this.f6757a.z(i10, this.f6760d);
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i10) {
        return 1;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return this.f6757a.B(this.f6760d);
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        h w10 = this.f6757a.w(this, i10, view, this.f6762f, m(i10));
        this.f6757a.U(w10, this.f6763g, a(i10), i10 > 0 ? a(i10 - 1) : null, i10 == getCount() - 1);
        this.f6763g = w10;
        return w10.n();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.f6758b.Z1().size();
    }

    public k3.g0 h(r3.b bVar, boolean z10) {
        return this.f6757a.y(bVar, z10, n(bVar));
    }

    public int i() {
        return this.f6761e;
    }

    public boolean k(int i10) {
        return this.f6757a.E(a(i10), i10 > 0 ? a(i10 - 1) : null);
    }

    public boolean l(r3.b bVar) {
        k3.g0 y10;
        return bVar == null || (y10 = this.f6757a.y(bVar, true, false)) == null || y10.K.size() == 0;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.f6757a.j(this.f6760d);
    }

    public void p(int i10) {
        this.f6757a.J(a(i10));
    }

    public void q(int i10, boolean z10) {
        r(i10, z10, new Runnable() { // from class: com.genexus.android.core.controls.grids.b
            @Override // java.lang.Runnable
            public final void run() {
                c.this.o();
            }
        });
    }

    public void r(int i10, boolean z10, Runnable runnable) {
        if (this.f6758b.g2() != n.b.NoSelection && i10 >= 0 && i10 < getCount()) {
            r3.b a10 = a(i10);
            r3.b j10 = j();
            if (a10 != j10) {
                if (!this.f6758b.o2()) {
                    this.f6761e = i10;
                }
                if (z10) {
                    this.f6757a.s().s(this.f6757a.u(), "SelectionChanged", null, runnable);
                }
            } else if (this.f6758b.g2() != n.b.KeepUntilNewSelection) {
                return;
            } else {
                this.f6761e = -1;
            }
            if (this.f6757a.D(a10) || this.f6757a.D(j10)) {
                notifyDataSetChanged();
            }
        }
    }

    public void s(int i10, int i11) {
        this.f6757a.Q(i10, i11);
    }

    public void t(o oVar) {
        this.f6759c = oVar;
        this.f6760d = new ArrayList(oVar.f());
        if (this.f6758b.l2()) {
            Collections.reverse(this.f6760d);
        }
        this.f6757a.R(oVar);
        notifyDataSetChanged();
    }

    public void u(boolean z10) {
        if (this.f6762f != z10) {
            this.f6762f = z10;
            this.f6757a.W(z10 ? 70 : 0);
            notifyDataSetChanged();
        }
    }
}
