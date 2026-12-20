package com.genexus.android.core.controls.grids;

import android.content.Context;
import k3.m;
import k3.n;

/* loaded from: classes.dex */
public abstract class a extends com.genexus.android.core.controls.b {

    /* renamed from: b, reason: collision with root package name */
    private final n f6754b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f6755c;

    public a(Context context, n nVar) {
        super(nVar);
        this.f6755c = context;
        this.f6754b = nVar;
        f(nVar, nVar.W0());
    }

    public n e() {
        return (n) c();
    }

    protected abstract void f(n nVar, m mVar);
}
