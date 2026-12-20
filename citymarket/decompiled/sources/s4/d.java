package s4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.j1;
import e3.h0;
import java.util.Collections;
import java.util.List;
import k3.v;
import s4.d;
import u3.g0;
import x2.f0;
import x2.h1;

/* loaded from: classes.dex */
public class d extends s4.a implements j {

    /* renamed from: e, reason: collision with root package name */
    private e3.g f33708e;

    /* renamed from: f, reason: collision with root package name */
    private f3.b f33709f;

    /* renamed from: g, reason: collision with root package name */
    private y2.b f33710g;

    /* renamed from: h, reason: collision with root package name */
    private r3.b f33711h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f33712i;

    /* renamed from: j, reason: collision with root package name */
    private View f33713j;

    /* renamed from: k, reason: collision with root package name */
    private AdapterView f33714k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f33715l;

    /* renamed from: m, reason: collision with root package name */
    private final f0.a f33716m = new a();

    class a implements f0.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            d.this.P();
        }

        @Override // x2.f0.a
        public void a(f0 f0Var, boolean z10) {
            d.this.f33712i = true;
            g0.f34458c.h(new Runnable() { // from class: s4.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.a.this.c();
                }
            });
        }
    }

    private void K() {
        GxLinearLayout gxLinearLayout = (GxLinearLayout) this.f33713j.findViewById(i2.t.f29092f);
        g0.f34462g.p(gxLinearLayout, this.f33708e.i());
        g0.f34462g.f(j1.a((ImageView) this.f33713j.findViewById(i2.t.f29086c)), this.f33708e.x());
        p3.j I = this.f33708e.I();
        if (gxLinearLayout == null || I == null) {
            return;
        }
        com.genexus.android.layout.m.b(gxLinearLayout, I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.f33714k.setVisibility(0);
        this.f33714k.setAdapter(this.f33710g);
        this.f33714k.setOnItemClickListener(this.f33710g);
    }

    private void Q() {
        if (!this.f33712i) {
            e3.a s10 = this.f33708e.s();
            if (s10 != null) {
                f0 a10 = x2.e.a(p(), s10, new x2.g(this.f33711h), s10.W0());
                a10.g0(this.f33716m);
                new x2.d(a10).C();
                return;
            }
            this.f33712i = true;
        }
        P();
    }

    @Override // s4.a
    public void A(t tVar) {
        r3.b a10 = tVar.a();
        if (a10 == null || a10.isEmpty()) {
            return;
        }
        this.f33712i = true;
        this.f33711h = a10;
    }

    @Override // s4.a
    public void C(t tVar) {
        if (this.f33712i) {
            tVar.d(this.f33711h);
        }
    }

    @Override // s4.j
    public short D() {
        return (short) 0;
    }

    @Override // s4.a, s4.j
    public void L(boolean z10) {
        this.f33715l = z10;
    }

    public void M(e3.g gVar, f3.b bVar) {
        this.f33708e = gVar;
        r3.b e10 = r3.d.e();
        this.f33711h = e10;
        e10.m(this.f33708e.E());
        this.f33709f = f3.b.e(bVar, gVar.h0());
    }

    @Override // s4.j
    public boolean N() {
        return this.f33712i;
    }

    @Override // s4.j
    public v O() {
        return null;
    }

    @Override // s4.j
    public h0 getDefinition() {
        return this.f33708e;
    }

    @Override // s4.j
    public boolean isActive() {
        return this.f33715l;
    }

    @Override // d5.a, s4.j
    public r3.b m() {
        return this.f33711h;
    }

    @Override // s4.j
    public d4.m n() {
        return null;
    }

    @Override // s4.j
    public void o(d4.n nVar) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.f33708e == null) {
            return null;
        }
        this.f33713j = layoutInflater.inflate(i2.u.f29140j, viewGroup, false);
        y2.b bVar = new y2.b(p(), this.f33711h);
        this.f33710g = bVar;
        bVar.b(this.f33708e);
        GridView gridView = (GridView) this.f33713j.findViewById(i2.t.f29084b);
        ListView listView = (ListView) this.f33713j.findViewById(i2.t.f29090e);
        gridView.setVisibility(8);
        listView.setVisibility(8);
        if (this.f33708e.k().equalsIgnoreCase("List")) {
            this.f33714k = listView;
        } else {
            this.f33714k = gridView;
        }
        K();
        Q();
        return this.f33713j;
    }

    @Override // s4.a, androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        g0.f34479x.e(getActivity(), this.f33708e);
    }

    @Override // s4.a, s4.j
    public h1 p() {
        return new h1(getActivity(), this, this.f33713j, this.f33709f);
    }

    @Override // s4.j
    public void q() {
    }

    @Override // s4.a
    public List t() {
        return Collections.emptyList();
    }

    @Override // s4.a
    public String y() {
        return this.f33708e.getName();
    }
}
