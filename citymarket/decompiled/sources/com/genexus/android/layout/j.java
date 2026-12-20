package com.genexus.android.layout;

import android.content.Context;
import k3.g0;

/* loaded from: classes.dex */
public class j extends GxLayout {

    /* renamed from: n, reason: collision with root package name */
    private boolean f7705n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7706o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7707p;

    public j(Context context, g0 g0Var, d5.c cVar) {
        super(context, g0Var, cVar);
        this.f7707p = true;
    }

    public boolean F() {
        return this.f7706o;
    }

    public boolean G() {
        return this.f7707p;
    }

    public boolean getHasScroll() {
        return this.f7705n;
    }

    public void setHasScroll(boolean z10) {
        this.f7705n = z10;
    }

    public void setIsActiveTab(boolean z10) {
        this.f7706o = z10;
    }

    public void setIsVisibleTab(boolean z10) {
        this.f7707p = z10;
    }
}
