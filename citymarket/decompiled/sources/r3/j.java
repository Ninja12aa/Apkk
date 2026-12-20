package r3;

import g3.q;

/* loaded from: classes.dex */
public final class j extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Void o(t3.a aVar, int i10, short s10) {
        return null;
    }

    public /* bridge */ int B() {
        return super.size();
    }

    public /* bridge */ int D(com.genexus.android.core.externalapi.h hVar) {
        return super.indexOf(hVar);
    }

    public /* bridge */ int E(com.genexus.android.core.externalapi.h hVar) {
        return super.lastIndexOf(hVar);
    }

    public /* bridge */ boolean H(com.genexus.android.core.externalapi.h hVar) {
        return super.remove(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void x(t3.a aVar, com.genexus.android.core.externalapi.h hVar, short s10) {
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null || (obj instanceof com.genexus.android.core.externalapi.h)) {
            return z((com.genexus.android.core.externalapi.h) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null || (obj instanceof com.genexus.android.core.externalapi.h)) {
            return D((com.genexus.android.core.externalapi.h) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null || (obj instanceof com.genexus.android.core.externalapi.h)) {
            return E((com.genexus.android.core.externalapi.h) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null || (obj instanceof com.genexus.android.core.externalapi.h)) {
            return H((com.genexus.android.core.externalapi.h) obj);
        }
        return false;
    }

    @Override // r3.a
    public q.a s() {
        return q.a.EXTERNAL_OBJECT;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return B();
    }

    public /* bridge */ boolean z(com.genexus.android.core.externalapi.h hVar) {
        return super.contains(hVar);
    }
}
