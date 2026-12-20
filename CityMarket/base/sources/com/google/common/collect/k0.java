package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: TreeMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public class k0 implements Iterator<J.a<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TreeMultiset.c<Object> f20858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j0 f20859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset f20860c;

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public k0(TreeMultiset treeMultiset) {
        TreeMultiset.c<Object> cVarE;
        this.f20860c = treeMultiset;
        TreeMultiset.c cVar = treeMultiset.f20786e.f20802a;
        if (cVar != null) {
            C2393q<E> c2393q = treeMultiset.f20787f;
            boolean z10 = c2393q.f20869e;
            TreeMultiset.c<Object> cVar2 = treeMultiset.f20788g;
            if (z10) {
                Comparator<? super E> comparator = treeMultiset.f20848c;
                T t10 = c2393q.f20870f;
                cVarE = cVar.e(comparator, t10);
                if (cVarE != null) {
                    if (c2393q.f20871g == BoundType.OPEN && comparator.compare((Object) t10, (Object) cVarE.f20793a) == 0) {
                        cVarE = cVarE.f20800h;
                        Objects.requireNonNull(cVarE);
                    }
                }
            } else {
                cVarE = cVar2.f20800h;
                Objects.requireNonNull(cVarE);
            }
            cVarE = (cVarE == cVar2 || !c2393q.b((E) cVarE.f20793a)) ? null : cVarE;
        }
        this.f20858a = cVarE;
        this.f20859b = null;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        TreeMultiset.c<Object> cVar = this.f20858a;
        if (cVar == null) {
            return false;
        }
        if (!this.f20860c.f20787f.f((E) cVar.f20793a)) {
            return true;
        }
        this.f20858a = null;
        return false;
    }

    @Override // java.util.Iterator
    public final J.a<Object> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Objects.requireNonNull(this.f20858a);
        TreeMultiset.c<Object> cVar = this.f20858a;
        int i10 = TreeMultiset.f20785h;
        TreeMultiset treeMultiset = this.f20860c;
        treeMultiset.getClass();
        j0 j0Var = new j0(treeMultiset, cVar);
        this.f20859b = j0Var;
        TreeMultiset.c<Object> cVar2 = this.f20858a.f20800h;
        Objects.requireNonNull(cVar2);
        if (cVar2 == treeMultiset.f20788g) {
            this.f20858a = null;
        } else {
            TreeMultiset.c<Object> cVar3 = this.f20858a.f20800h;
            Objects.requireNonNull(cVar3);
            this.f20858a = cVar3;
        }
        return j0Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20859b != null);
        this.f20860c.Z0(this.f20859b.f20855a.f20793a);
        this.f20859b = null;
    }
}
