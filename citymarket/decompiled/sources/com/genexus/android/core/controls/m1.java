package com.genexus.android.core.controls;

import android.view.View;
import android.widget.ListView;
import com.genexus.android.core.controls.LoadingIndicatorView;

/* loaded from: classes.dex */
public class m1 extends com.genexus.android.core.controls.grids.e {

    /* renamed from: w, reason: collision with root package name */
    private final ListView f6857w;

    /* renamed from: x, reason: collision with root package name */
    private LoadingIndicatorView f6858x;

    /* renamed from: y, reason: collision with root package name */
    private int f6859y;

    public m1(ListView listView, d5.c cVar, k3.n nVar) {
        super(listView, cVar, nVar);
        this.f6858x = null;
        this.f6857w = listView;
    }

    private void Z(View view) {
        if (t().l2()) {
            this.f6857w.addHeaderView(view, null, false);
        } else {
            this.f6857w.addFooterView(view, null, false);
        }
    }

    private void e0(View view) {
        if (t().l2()) {
            this.f6857w.removeHeaderView(view);
        } else {
            this.f6857w.removeFooterView(view);
        }
    }

    @Override // com.genexus.android.core.controls.grids.e
    protected boolean F() {
        return this.f6859y > 0;
    }

    public void a0() {
        this.f6859y++;
    }

    public void b0() {
        this.f6859y--;
    }

    boolean c0() {
        LoadingIndicatorView loadingIndicatorView = this.f6858x;
        return loadingIndicatorView != null && loadingIndicatorView.isShown();
    }

    public void d0() {
        if (c0()) {
            H();
        }
    }

    public void f0(boolean z10, String str, p3.j jVar) {
        if (z10) {
            e0(this.f6858x);
            LoadingIndicatorView loadingIndicatorView = new LoadingIndicatorView(this.f6857w.getContext());
            this.f6858x = loadingIndicatorView;
            loadingIndicatorView.setStyle(LoadingIndicatorView.c.SMALL);
            if (jVar != null) {
                this.f6858x.setThemeClass(jVar.a2());
            }
        } else {
            if (!u3.g0.f34473r.i(str)) {
                e0(this.f6858x);
                return;
            }
            e0(this.f6858x);
            LoadingIndicatorView loadingIndicatorView2 = new LoadingIndicatorView(this.f6857w.getContext());
            this.f6858x = loadingIndicatorView2;
            loadingIndicatorView2.setText(str);
        }
        Z(this.f6858x);
    }
}
