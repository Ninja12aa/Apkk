package com.genexus.android.controls.grids.magazineviewer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import k3.d0;

/* loaded from: classes.dex */
public class a implements f {

    /* renamed from: a, reason: collision with root package name */
    private c f6392a;

    /* renamed from: b, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.c f6393b;

    /* renamed from: d, reason: collision with root package name */
    private Context f6395d;

    /* renamed from: e, reason: collision with root package name */
    private i f6396e;

    /* renamed from: g, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f6398g;

    /* renamed from: c, reason: collision with root package name */
    private int f6394c = -1;

    /* renamed from: f, reason: collision with root package name */
    private HashMap f6397f = new LinkedHashMap();

    public a(Context context, c cVar, com.genexus.android.core.controls.grids.c cVar2, com.genexus.android.core.controls.grids.e eVar) {
        this.f6392a = cVar;
        this.f6393b = cVar2;
        this.f6395d = context;
        this.f6396e = new i(cVar2);
        this.f6398g = eVar;
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.f
    public void a() {
        this.f6394c = -1;
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.f
    public void b(int i10, View view) {
        h hVar = (h) n5.d.a(h.class, view);
        if (hVar != null) {
            Iterator<View> it = hVar.getPageItems().iterator();
            while (it.hasNext()) {
                this.f6398g.o(it.next());
            }
        }
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.f
    public int c() {
        if (this.f6394c <= 0) {
            this.f6394c = 0;
            int count = this.f6393b.getCount();
            if (count > 0) {
                this.f6394c = count / this.f6392a.e();
                if (count % this.f6392a.e() != 0) {
                    this.f6394c++;
                }
            }
        }
        return this.f6394c;
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.f
    public View d(int i10, d0 d0Var) {
        ArrayList f10;
        if (i10 < 0) {
            return null;
        }
        if (this.f6397f.containsKey(Integer.valueOf(i10))) {
            f10 = (ArrayList) this.f6397f.get(Integer.valueOf(i10));
        } else {
            f10 = this.f6392a.f();
            this.f6397f.put(Integer.valueOf(i10), f10);
        }
        ArrayList arrayList = f10;
        h hVar = new h(this.f6395d, this.f6392a.h(), arrayList, this.f6396e, d0Var, this.f6393b, i10 * this.f6392a.e(), this.f6398g);
        hVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return hVar;
    }
}
