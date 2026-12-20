package com.genexus.android.core.controls.grids;

import android.view.View;
import android.widget.CheckBox;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.layout.GxLayout;
import com.genexus.android.layout.s;
import i2.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x3.v;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private GridItemLayout f6802a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f6803b;

    /* renamed from: c, reason: collision with root package name */
    private f f6804c;

    /* renamed from: d, reason: collision with root package name */
    private r3.b f6805d;

    /* renamed from: e, reason: collision with root package name */
    private int f6806e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6807f;

    /* renamed from: g, reason: collision with root package name */
    private d5.i f6808g;

    /* renamed from: h, reason: collision with root package name */
    private GxLayout f6809h;

    /* renamed from: i, reason: collision with root package name */
    private GxTextView f6810i;

    /* renamed from: j, reason: collision with root package name */
    private CheckBox f6811j;

    public h(GridItemLayout gridItemLayout, f fVar, List list, GxLayout gxLayout, String str) {
        ArrayList arrayList = new ArrayList();
        this.f6803b = arrayList;
        this.f6802a = gridItemLayout;
        this.f6804c = fVar;
        arrayList.addAll(list);
        this.f6809h = gxLayout;
        this.f6810i = (GxTextView) gridItemLayout.findViewById(t.G);
        this.f6811j = (CheckBox) gridItemLayout.findViewById(t.E);
        String l10 = l(list, str);
        CheckBox checkBox = this.f6811j;
        if (checkBox == null || l10 == null) {
            return;
        }
        checkBox.setTag(s.f7724e, Boolean.TRUE);
        this.f6811j.setTag(l10);
    }

    static void b(View view) {
        view.setTag(t.f29107m0, null);
    }

    public static h c(View view) {
        if (view == null) {
            return null;
        }
        return (h) n5.d.a(h.class, view.getTag(t.f29107m0));
    }

    private String l(List list, String str) {
        String name;
        if (!v.d(str)) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if ((view instanceof com.genexus.android.core.controls.d) && (name = ((com.genexus.android.core.controls.d) view).getDefinition().getName()) != null && name.toLowerCase().contains(str.toLowerCase())) {
                return name;
            }
        }
        return null;
    }

    void a(View view) {
        view.setTag(t.f29107m0, this);
    }

    public List d() {
        return this.f6803b;
    }

    public CheckBox e() {
        return this.f6811j;
    }

    d5.i f() {
        return this.f6808g;
    }

    public r3.b g() {
        return this.f6805d;
    }

    public GxTextView h() {
        return this.f6810i;
    }

    public GxLayout i() {
        return this.f6809h;
    }

    public int j() {
        return this.f6806e;
    }

    public boolean k() {
        return this.f6807f;
    }

    public f m() {
        return this.f6804c;
    }

    public GridItemLayout n() {
        return this.f6802a;
    }

    void o(d5.i iVar) {
        this.f6808g = iVar;
    }

    void p(int i10, r3.b bVar, boolean z10) {
        this.f6805d = bVar;
        this.f6806e = i10;
        this.f6807f = z10;
        d5.i iVar = this.f6808g;
        if (iVar != null) {
            iVar.n(bVar);
        }
    }

    void q(View view, int i10, r3.b bVar, boolean z10) {
        p(i10, bVar, z10);
        this.f6802a.c(this, view, i10, bVar);
    }
}
