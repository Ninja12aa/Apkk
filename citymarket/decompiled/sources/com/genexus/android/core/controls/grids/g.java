package com.genexus.android.core.controls.grids;

import android.view.View;
import com.genexus.android.core.controls.b1;
import g3.q;
import java.util.List;
import x2.h1;
import y3.a0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends h1 {

    /* renamed from: h, reason: collision with root package name */
    private final e f6797h;

    /* renamed from: i, reason: collision with root package name */
    private final com.genexus.android.layout.d f6798i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6799j;

    private class a implements b1 {

        /* renamed from: a, reason: collision with root package name */
        private final b1 f6800a;

        public a(b1 b1Var) {
            this.f6800a = b1Var;
        }

        @Override // d3.d
        public void B(String str, q.b bVar) {
            if (g.this.f6799j) {
                g.this.f6798i.h(getName(), str, bVar);
            }
            this.f6800a.B(str, bVar);
        }

        @Override // com.genexus.android.core.controls.b1
        public String getCaption() {
            return this.f6800a.getCaption();
        }

        @Override // com.genexus.android.core.controls.b1
        public String getName() {
            return this.f6800a.getName();
        }

        @Override // com.genexus.android.core.controls.b1
        public p3.j getThemeClass() {
            return this.f6800a.getThemeClass();
        }

        @Override // com.genexus.android.core.controls.b1
        public View getView() {
            return this.f6800a.getView();
        }

        @Override // com.genexus.android.core.controls.b1
        public boolean isEnabled() {
            return this.f6800a.isEnabled();
        }

        @Override // com.genexus.android.core.controls.b1
        public boolean isVisible() {
            return this.f6800a.isVisible();
        }

        @Override // d3.d
        public q.b r(String str) {
            return this.f6800a.r(str);
        }

        @Override // com.genexus.android.core.controls.b1
        public void requestLayout() {
            this.f6800a.requestLayout();
        }

        @Override // com.genexus.android.core.controls.b1
        public void setCaption(String str) {
            if (g.this.f6799j) {
                g.this.f6798i.h(getName(), "Caption", q.b.G(str));
            }
            this.f6800a.setCaption(str);
        }

        @Override // com.genexus.android.core.controls.b1
        public void setEnabled(boolean z10) {
            if (g.this.f6799j) {
                g.this.f6798i.h(getName(), "Enabled", q.b.t(z10));
            }
            this.f6800a.setEnabled(z10);
        }

        @Override // d3.e
        public void setExecutionContext(a0 a0Var) {
            this.f6800a.setExecutionContext(a0Var);
        }

        @Override // com.genexus.android.core.controls.b1
        public void setFocus(boolean z10) {
            this.f6800a.setFocus(z10);
        }

        @Override // com.genexus.android.core.controls.b1
        public void setThemeClass(p3.j jVar) {
            if (jVar != null) {
                if (g.this.f6799j) {
                    g.this.f6798i.h(getName(), "Class", q.b.G(jVar.getName()));
                }
                this.f6800a.setThemeClass(jVar);
            }
        }

        @Override // com.genexus.android.core.controls.b1
        public void setVisible(boolean z10) {
            if (g.this.f6799j) {
                g.this.f6798i.h(getName(), "Visible", q.b.t(z10));
            }
            this.f6800a.setVisible(z10);
        }

        @Override // com.genexus.android.core.controls.b1
        public Object y(Class cls) {
            return this.f6800a.y(cls);
        }

        @Override // d3.d
        public q.b z(String str, List list) {
            if (g.this.f6799j) {
                g.this.f6797h.n();
            }
            return this.f6800a.z(str, list);
        }
    }

    public g(h1 h1Var, e eVar) {
        super(h1Var.e(), h1Var.i(), null, h1Var.h());
        p(h1Var);
        this.f6798i = new com.genexus.android.layout.d();
        this.f6797h = eVar;
        this.f6799j = true;
    }

    @Override // x2.h1
    public b1 c(String str) {
        b1 c10 = super.c(str);
        if (c10 != null) {
            return new a(c10);
        }
        return null;
    }

    public com.genexus.android.layout.d v() {
        return this.f6798i;
    }

    public void w(boolean z10) {
        this.f6799j = z10;
    }

    void x(h hVar) {
        q(hVar.n());
    }
}
