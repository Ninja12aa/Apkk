package com.genexus.android.layout;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
import com.genexus.android.core.controls.g1;

/* loaded from: classes.dex */
public class z extends NestedScrollView implements g1 {
    private p3.j E;

    public z(Context context) {
        super(context);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        n5.t.J(this, jVar, n5.a.f31544d);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.E;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.E = jVar;
        A(jVar);
    }
}
