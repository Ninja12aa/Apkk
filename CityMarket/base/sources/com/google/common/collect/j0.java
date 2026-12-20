package com.google.common.collect;

/* JADX INFO: compiled from: TreeMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public class j0 extends L<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset.c f20855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset f20856b;

    public j0(TreeMultiset treeMultiset, TreeMultiset.c cVar) {
        this.f20856b = treeMultiset;
        this.f20855a = cVar;
    }

    @Override // com.google.common.collect.J.a
    public final Object a() {
        return this.f20855a.f20793a;
    }

    @Override // com.google.common.collect.J.a
    public final int getCount() {
        TreeMultiset.c cVar = this.f20855a;
        int i10 = cVar.f20794b;
        if (i10 != 0) {
            return i10;
        }
        return this.f20856b.f0(cVar.f20793a);
    }
}
