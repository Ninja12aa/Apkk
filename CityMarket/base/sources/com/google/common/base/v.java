package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements x.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2366c f20540a;

    public v(AbstractC2366c abstractC2366c) {
        this.f20540a = abstractC2366c;
    }

    @Override // com.google.common.base.x.b
    public final Iterator a(x xVar, CharSequence charSequence) {
        return new u(this, xVar, charSequence);
    }
}
