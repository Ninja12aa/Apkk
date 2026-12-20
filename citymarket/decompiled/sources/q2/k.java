package q2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import androidx.recyclerview.widget.RecyclerView;
import com.simplecityapps.recyclerview_fastscroll.views.a;
import d4.o;
import java.util.ArrayList;
import k3.n;
import q2.k;
import u3.g0;

/* loaded from: classes.dex */
public class k extends RecyclerView.g implements a.d {

    /* renamed from: a, reason: collision with root package name */
    private final n f32886a;

    /* renamed from: b, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f32887b;

    /* renamed from: c, reason: collision with root package name */
    private o f32888c;

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f32889d;

    /* renamed from: g, reason: collision with root package name */
    private View.OnClickListener f32892g;

    /* renamed from: h, reason: collision with root package name */
    private String f32893h;

    /* renamed from: i, reason: collision with root package name */
    private View f32894i;

    /* renamed from: k, reason: collision with root package name */
    private boolean f32896k;

    /* renamed from: j, reason: collision with root package name */
    private View f32895j = null;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f32890e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f32891f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private q2.b f32897a;

        /* renamed from: q2.k$a$a, reason: collision with other inner class name */
        class C0278a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f32899a = false;

            /* renamed from: b, reason: collision with root package name */
            private boolean f32900b = false;

            C0278a() {
            }

            private void b() {
                if (this.f32899a && this.f32900b && k.this.f32886a.g2() == n.b.KeepWhileExecuting) {
                    u3.f fVar = g0.f34458c;
                    final k kVar = k.this;
                    fVar.h(new Runnable() { // from class: q2.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.e(k.this);
                        }
                    });
                }
            }

            public void d() {
                this.f32900b = true;
                b();
            }

            public void e() {
                this.f32899a = true;
                b();
            }
        }

        public a(q2.b bVar) {
            this.f32897a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            final C0278a c0278a = new C0278a();
            int childLayoutPosition = this.f32897a.getChildLayoutPosition(view);
            if (k.this.f32886a.h2() == n.c.None) {
                k.this.s(childLayoutPosition, true, new Runnable() { // from class: q2.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.a.C0278a.this.e();
                    }
                });
                this.f32897a.H0(childLayoutPosition);
            }
            k.this.q(childLayoutPosition, new Runnable() { // from class: q2.i
                @Override // java.lang.Runnable
                public final void run() {
                    k.a.C0278a.this.d();
                }
            });
        }
    }

    public static class b extends RecyclerView.d0 {
        public b(View view) {
            super(view);
        }
    }

    public k(n nVar, com.genexus.android.core.controls.grids.e eVar, q2.b bVar) {
        this.f32886a = nVar;
        this.f32887b = eVar;
        this.f32892g = new a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void e(k kVar) {
        kVar.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f32891f.clear();
        notifyDataSetChanged();
    }

    private r3.b l() {
        int k10 = k();
        if (k10 < 0 || k10 >= getItemCount()) {
            return null;
        }
        return j(k10);
    }

    private boolean m(int i10) {
        return this.f32891f.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        if (this.f32886a.g2() == n.b.KeepWhileExecuting) {
            g0.f34458c.h(new Runnable() { // from class: q2.g
                @Override // java.lang.Runnable
                public final void run() {
                    k.this.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i10, Runnable runnable) {
        r3.b j10 = j(i10);
        if (j10 != null) {
            this.f32887b.M(j10, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(int i10, boolean z10, Runnable runnable) {
        if (this.f32886a.g2() != n.b.NoSelection && i10 >= 0 && i10 < getItemCount()) {
            r3.b j10 = j(i10);
            r3.b l10 = l();
            if (this.f32891f.contains(Integer.valueOf(i10))) {
                this.f32891f.remove(Integer.valueOf(i10));
            } else {
                if (!this.f32896k) {
                    this.f32891f.clear();
                }
                this.f32891f.add(Integer.valueOf(i10));
            }
            if (z10) {
                this.f32887b.s().s(this.f32887b.u(), "SelectionChanged", null, runnable);
            }
            if (this.f32896k || this.f32887b.D(j10) || this.f32887b.D(l10)) {
                notifyDataSetChanged();
            }
        }
    }

    @Override // com.simplecityapps.recyclerview_fastscroll.views.a.d
    public String a(int i10) {
        Object a10 = j(i10).a(this.f32893h);
        return (a10 == null || a10.toString().isEmpty()) ? "" : a10.toString().substring(0, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        ArrayList arrayList = this.f32889d;
        return (arrayList == null ? 0 : arrayList.size()) + (this.f32894i != null ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemViewType(int i10) {
        if (this.f32894i != null && i10 == this.f32889d.size()) {
            return -1;
        }
        k3.g0 y10 = this.f32887b.y(j(i10), i10 % 2 == 0, m(i10));
        for (int i11 = 0; i11 < this.f32890e.size(); i11++) {
            if (y10 == this.f32890e.get(i11)) {
                return i11;
            }
        }
        this.f32890e.add(y10);
        return this.f32890e.size() - 1;
    }

    public void i(int i10, boolean z10) {
        if (this.f32886a.g2() != n.b.NoSelection && i10 >= 0 && i10 < getItemCount()) {
            r3.b l10 = l();
            if (this.f32891f.contains(Integer.valueOf(i10))) {
                this.f32891f.remove(Integer.valueOf(i10));
                if (z10) {
                    this.f32887b.s().y(this.f32887b.u(), "SelectionChanged");
                }
                if (this.f32896k || this.f32887b.D(l10)) {
                    notifyDataSetChanged();
                }
            }
        }
    }

    public r3.b j(int i10) {
        if (this.f32888c != null) {
            return (r3.b) this.f32889d.get(i10);
        }
        return null;
    }

    public int k() {
        if (this.f32891f.size() == 1) {
            return ((Integer) this.f32891f.get(0)).intValue();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        if (i10 >= this.f32889d.size()) {
            return;
        }
        View view = bVar.itemView;
        this.f32887b.g(view, j(i10), this.f32888c, i10, this.f32896k);
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(m(i10));
        }
        this.f32887b.T(view, this.f32895j, j(i10), i10 > 0 ? j(i10 - 1) : null, i10 == getItemCount() - 1);
        this.f32895j = view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == -1) {
            return new b(this.f32894i);
        }
        View m10 = this.f32887b.m((k3.g0) this.f32890e.get(i10));
        m10.setOnClickListener(this.f32892g);
        return new b(m10);
    }

    public void r(int i10, boolean z10) {
        s(i10, z10, new Runnable() { // from class: q2.f
            @Override // java.lang.Runnable
            public final void run() {
                k.this.n();
            }
        });
    }

    public void t(o oVar) {
        this.f32888c = oVar;
        this.f32889d = oVar.f();
        this.f32887b.R(oVar);
        notifyDataSetChanged();
    }

    public void u(View view) {
        this.f32894i = view;
        notifyDataSetChanged();
    }

    public void v(int i10, boolean z10) {
        if (z10 && !this.f32891f.contains(Integer.valueOf(i10))) {
            this.f32891f.add(Integer.valueOf(i10));
        } else if (z10 || !this.f32891f.contains(Integer.valueOf(i10))) {
            return;
        } else {
            this.f32891f.remove(Integer.valueOf(i10));
        }
        notifyDataSetChanged();
    }

    public void w(String str) {
        this.f32893h = str;
    }

    public void x(boolean z10) {
        if (this.f32896k != z10) {
            this.f32896k = z10;
            if (z10) {
                this.f32891f.clear();
            }
            this.f32887b.W(z10 ? 70 : 0);
            notifyDataSetChanged();
        }
    }
}
