package com.google.common.base;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends x.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f20539h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, x xVar, CharSequence charSequence) {
        super(xVar, charSequence);
        this.f20539h = vVar;
    }

    @Override // com.google.common.base.x.a
    public final int b(int i10) {
        return i10 + 1;
    }

    @Override // com.google.common.base.x.a
    public final int d(int i10) {
        return this.f20539h.f20540a.b(i10, this.f20547c);
    }
}
