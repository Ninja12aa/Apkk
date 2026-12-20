package com.genexus.android.core.controls;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import d3.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n5.p;

/* loaded from: classes.dex */
public class g extends u1 implements d1, AdapterView.OnItemSelectedListener, d3.a {

    /* renamed from: n, reason: collision with root package name */
    private final b f6734n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6735o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6736p;

    /* renamed from: q, reason: collision with root package name */
    private String f6737q;

    /* renamed from: r, reason: collision with root package name */
    private d f6738r;

    private static class b extends g4.b {
        public b(k3.w wVar) {
            super(wVar, "");
        }
    }

    private class c implements u3.d0 {

        /* renamed from: a, reason: collision with root package name */
        private g4.c f6739a;

        /* renamed from: b, reason: collision with root package name */
        private String f6740b;

        private c() {
        }

        @Override // u3.d0
        public CharSequence a(String str) {
            d dVar = g.this.new d(null);
            String obj = dVar.m().toString();
            if (this.f6739a == null || !this.f6740b.equalsIgnoreCase(obj)) {
                dVar.i();
                this.f6739a = dVar.d();
                this.f6740b = obj;
            }
            return this.f6739a.c(str);
        }

        @Override // u3.d0
        public boolean b() {
            return true;
        }
    }

    private class d extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private Map f6742b;

        /* renamed from: c, reason: collision with root package name */
        private String f6743c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6744d = false;

        public d(String str) {
            if (str != null) {
                this.f6743c = str;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public LinkedHashMap m() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : g.this.f6734n.f28111c) {
                linkedHashMap.put(str, g.this.f7028j.r(str));
            }
            return linkedHashMap;
        }

        @Override // n5.p.a
        public void i() {
            this.f6742b = m();
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public g4.c d() {
            return new g4.c(u3.g0.f34456a.s(g.this.f7028j.p().h()).j(g.this.f6734n.f28110b, this.f6742b));
        }

        public boolean l() {
            return this.f6744d;
        }

        @Override // n5.p.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void h(g4.c cVar) {
            this.f6744d = true;
            g gVar = g.this;
            Context context = g.this.getContext();
            g gVar2 = g.this;
            gVar.f7031m = new g4.l(context, cVar, gVar2.f7030l, gVar2.f6734n.f28109a);
            g gVar3 = g.this;
            gVar3.setAdapter((SpinnerAdapter) gVar3.f7031m);
            String str = this.f6743c;
            if (str != null) {
                this.f6743c = null;
                g.this.setGxValue(str);
            }
        }
    }

    private static class e implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private final d5.c f6746a;

        /* renamed from: b, reason: collision with root package name */
        private final c1 f6747b;

        public e(d5.c cVar, c1 c1Var) {
            this.f6746a = cVar;
            this.f6747b = c1Var;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            u3.g0.f34465j.b(" DynamicSpinnerControl onTouch");
            g.q(this.f6746a);
            return false;
        }
    }

    public g(Context context, d5.c cVar, k3.w wVar) {
        super(context, cVar, wVar);
        this.f6734n = new b(wVar);
        this.f6736p = false;
        g4.g.a(this, wVar);
        setOnItemSelectedListener(this);
        m();
        setOnTouchListener(new e(this.f7028j, this));
    }

    private void m() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }

    private void n(String str) {
        if (this.f6735o) {
            d dVar = this.f6738r;
            if (dVar != null && !dVar.l()) {
                this.f6738r.c();
            }
            d dVar2 = new d(str);
            this.f6738r = dVar2;
            n5.p.f(dVar2);
        }
    }

    public static void q(d5.c cVar) {
        if (cVar.p().e() != null) {
            View currentFocus = cVar.p().e().getCurrentFocus();
            d3.f fVar = (d3.f) n5.d.a(d3.f.class, currentFocus);
            if (fVar != null) {
                fVar.F();
                currentFocus.clearFocus();
            }
        }
    }

    @Override // com.genexus.android.core.controls.d1
    public List<String> getDependencies() {
        return this.f6734n.f28111c;
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        this.f6735o = true;
        return this;
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public String getGxValue() {
        if (this.f7031m == null || getSelectedItemPosition() == -1) {
            return null;
        }
        return ((g4.r) this.f7031m.getItem(getSelectedItemPosition())).f28146a;
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f7028j, this.f7029k, new c());
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
        String gxValue = getGxValue();
        if (!x3.v.a(gxValue, this.f6737q)) {
            this.f6737q = gxValue;
            d5.c cVar = this.f7028j;
            if (cVar != null) {
                cVar.x(this, this.f6736p);
            }
        }
        this.f6736p = true;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        if (enumC0187a != a.EnumC0187a.REFRESH || this.f7031m == null) {
            return;
        }
        n(getGxValue());
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (this.f7031m == null) {
            n(str);
            return;
        }
        if (getCount() > 0) {
            int selectedItemPosition = getSelectedItemPosition();
            int j10 = j(str);
            if (j10 == -1) {
                j10 = 0;
            }
            if (j10 == selectedItemPosition) {
                return;
            }
            this.f6736p = false;
            setSelection(j10);
        }
    }

    @Override // com.genexus.android.core.controls.d1
    public void v(String str, Object obj) {
        n(this.f7031m != null ? getGxValue() : null);
    }
}
