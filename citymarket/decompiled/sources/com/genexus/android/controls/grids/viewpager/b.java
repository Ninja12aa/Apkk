package com.genexus.android.controls.grids.viewpager;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.genexus.android.core.controls.grids.GridItemLayout;
import com.genexus.android.core.controls.grids.e;
import com.genexus.android.core.controls.grids.i;
import d4.o;
import k3.n;
import r3.f;

/* loaded from: classes.dex */
class b extends androidx.viewpager.widget.a implements i {

    /* renamed from: c, reason: collision with root package name */
    private final com.genexus.android.controls.grids.viewpager.a f6467c;

    /* renamed from: d, reason: collision with root package name */
    private final e f6468d;

    /* renamed from: e, reason: collision with root package name */
    private final n f6469e;

    /* renamed from: f, reason: collision with root package name */
    private o f6470f;

    /* renamed from: g, reason: collision with root package name */
    private f f6471g;

    /* renamed from: i, reason: collision with root package name */
    private View.OnClickListener f6473i = new a();

    /* renamed from: h, reason: collision with root package name */
    private int f6472h = -1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.f6467c.M(view);
        }
    }

    b(Context context, com.genexus.android.controls.grids.viewpager.a aVar, e eVar, n nVar) {
        this.f6467c = aVar;
        this.f6468d = eVar;
        this.f6469e = nVar;
    }

    private r3.b y() {
        int i10 = this.f6472h;
        if (i10 < 0 || i10 >= f()) {
            return null;
        }
        return a(this.f6472h);
    }

    void A(int i10) {
        f fVar = this.f6471g;
        if (fVar == null || i10 < 0 || i10 >= fVar.size()) {
            return;
        }
        f fVar2 = this.f6471g;
        fVar2.y((r3.b) fVar2.get(i10));
    }

    void B(o oVar) {
        this.f6470f = oVar;
        this.f6471g = oVar.f();
        m();
    }

    @Override // com.genexus.android.core.controls.grids.i
    public r3.b a(int i10) {
        f fVar = this.f6471g;
        if (fVar != null) {
            return (r3.b) fVar.get(i10);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void b(View view, int i10, Object obj) {
        View view2 = (View) obj;
        this.f6468d.o(view2);
        ((androidx.viewpager.widget.b) view).removeView(view2);
    }

    @Override // androidx.viewpager.widget.a
    public int f() {
        f fVar = this.f6471g;
        if (fVar != null) {
            return fVar.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.a
    public int g(Object obj) {
        return -2;
    }

    @Override // com.genexus.android.core.controls.grids.i
    public o getData() {
        return this.f6470f;
    }

    @Override // androidx.viewpager.widget.a
    public Object j(View view, int i10) {
        GridItemLayout n10 = this.f6468d.w(this, i10, null, false, false).n();
        ((androidx.viewpager.widget.b) view).addView(n10, 0);
        n10.setOnClickListener(this.f6473i);
        return n10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean l(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.a
    public void o(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable p() {
        return null;
    }

    public int x() {
        return this.f6472h;
    }

    public void z(int i10, boolean z10) {
        if (this.f6469e.g2() != n.b.NoSelection && i10 >= 0 && i10 < f()) {
            r3.b a10 = a(i10);
            r3.b y10 = y();
            if (a10 != y10) {
                if (!this.f6469e.o2()) {
                    this.f6472h = i10;
                }
                if (z10) {
                    this.f6468d.s().y(this.f6468d.u(), "SelectionChanged");
                }
            } else if (this.f6469e.g2() != n.b.KeepUntilNewSelection) {
                return;
            } else {
                this.f6472h = -1;
            }
            if (this.f6468d.D(a10) || this.f6468d.D(y10)) {
                m();
            }
        }
    }
}
