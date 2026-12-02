package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p0 extends AbstractList implements J, RandomAccess {

    /* renamed from: H, reason: collision with root package name */
    public final I f7059H;

    public p0(I i6) {
        this.f7059H = i6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final Object E(int i6) {
        return this.f7059H.f6968L.get(i6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final List H() {
        return Collections.unmodifiableList(this.f7059H.f6968L);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        return (String) this.f7059H.get(i6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.o0, java.util.Iterator, java.lang.Object] */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ?? obj = new Object();
        obj.f7056H = this.f7059H.iterator();
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.n0, java.util.ListIterator, java.lang.Object] */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        ?? obj = new Object();
        obj.f7054H = this.f7059H.listIterator(i6);
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void q(AbstractC0880h abstractC0880h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7059H.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final J t() {
        return this;
    }
}
