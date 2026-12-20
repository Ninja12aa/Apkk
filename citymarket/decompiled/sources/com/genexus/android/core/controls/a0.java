package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import y3.n2;

/* loaded from: classes.dex */
public class a0 extends z implements c1, d3.g {

    /* renamed from: g, reason: collision with root package name */
    private final k3.w f6705g;

    /* renamed from: h, reason: collision with root package name */
    private String f6706h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6707i;

    /* renamed from: j, reason: collision with root package name */
    private p3.j f6708j;

    /* renamed from: k, reason: collision with root package name */
    private ProgressBar f6709k;

    /* renamed from: l, reason: collision with root package name */
    private String f6710l;

    public a0(Context context, k3.w wVar) {
        super(context, null, wVar);
        this.f6705g = wVar;
        this.f6706h = wVar.Y0();
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f6708j = jVar;
        setImagePropertiesFromThemeClass(jVar);
    }

    public String getControlType() {
        return this.f6705g.X0();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        setEditable(true);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return this.f6706h;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f6710l;
    }

    public String getLabel() {
        return this.f6705g.getCaption();
    }

    public int getMaximumUploadSizeMode() {
        return this.f6705g.q1();
    }

    @Override // com.genexus.android.core.controls.z, g4.k, com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6708j;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setEditable(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return this.f6707i;
    }

    public void setEditable(boolean z10) {
        this.f6707i = z10;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        this.f6706h = str;
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (x3.v.d(str) && x3.v.d(this.f6710l) && str.equals(this.f6710l) && G() && n2.k(this.f6710l)) {
            u3.g0.f34465j.b("not loading image, already loaded.");
            return;
        }
        this.f6710l = str;
        if (str != null) {
            u3.g0.f34462g.m(getContext(), this, str, o(), false);
        }
    }

    public void setLoading(boolean z10) {
        if (this.f6709k == null && z10) {
            ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyle);
            this.f6709k = progressBar;
            progressBar.setIndeterminate(true);
            addView(this.f6709k, new FrameLayout.LayoutParams(-2, -2, 17));
        }
        ProgressBar progressBar2 = this.f6709k;
        if (progressBar2 != null) {
            progressBar2.setVisibility(z10 ? 0 : 4);
        }
        setImageViewVisibility(z10 ? 4 : 0);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
