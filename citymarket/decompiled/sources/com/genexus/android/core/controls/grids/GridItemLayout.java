package com.genexus.android.core.controls.grids;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.LinearLayout;
import com.genexus.android.core.controls.o0;

/* loaded from: classes.dex */
public class GridItemLayout extends LinearLayout implements Checkable {

    /* renamed from: a, reason: collision with root package name */
    private View f6748a;

    /* renamed from: b, reason: collision with root package name */
    private h f6749b;

    /* renamed from: c, reason: collision with root package name */
    private int f6750c;

    /* renamed from: d, reason: collision with root package name */
    private r3.b f6751d;

    /* renamed from: e, reason: collision with root package name */
    private View.OnClickListener f6752e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((l) GridItemLayout.this.f6748a).k(GridItemLayout.this.f6750c, !GridItemLayout.this.isChecked());
        }
    }

    public GridItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6752e = new a();
    }

    void c(h hVar, View view, int i10, r3.b bVar) {
        this.f6749b = hVar;
        this.f6748a = view;
        this.f6750c = i10;
        this.f6751d = bVar;
        if (!(view instanceof l) || hVar == null || hVar.e() == null) {
            return;
        }
        this.f6749b.e().setOnClickListener(this.f6752e);
    }

    public r3.b getEntity() {
        return this.f6751d;
    }

    h getItemInfo() {
        return this.f6749b;
    }

    public View getParentGrid() {
        return this.f6748a;
    }

    public int getPosition() {
        return this.f6750c;
    }

    @Override // android.view.View
    public boolean hasFocusable() {
        if ((getParent() instanceof o0) && ((o0) getParent()).O(this)) {
            return false;
        }
        return super.hasFocusable();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        r3.b bVar = this.f6751d;
        if (bVar != null) {
            return bVar.S();
        }
        return false;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        r3.b bVar = this.f6751d;
        if (bVar != null && z10 != bVar.S()) {
            this.f6751d.O(z10);
        }
        h hVar = this.f6749b;
        if (hVar != null && hVar.e() != null) {
            this.f6749b.e().setChecked(z10);
        }
        setSelected(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }
}
