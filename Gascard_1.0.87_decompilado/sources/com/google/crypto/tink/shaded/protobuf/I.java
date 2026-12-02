package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I extends AbstractC0874b implements J, RandomAccess {

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f6968L;

    static {
        new I(10).f7000H = false;
    }

    public I(int i6) {
        this(new ArrayList(i6));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final Object E(int i6) {
        return this.f6968L.get(i6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final List H() {
        return Collections.unmodifiableList(this.f6968L);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        d();
        this.f6968L.add(i6, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f6968L.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f6968L.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        String str;
        ArrayList arrayList = this.f6968L;
        Object obj = arrayList.get(i6);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0880h) {
            AbstractC0880h abstractC0880h = (AbstractC0880h) obj;
            Charset charset = F.f6965a;
            if (abstractC0880h.size() == 0) {
                str = "";
            } else {
                C0879g c0879g = (C0879g) abstractC0880h;
                str = new String(c0879g.f7012Q, c0879g.i(), c0879g.size(), charset);
            }
            C0879g c0879g2 = (C0879g) abstractC0880h;
            int i7 = c0879g2.i();
            if (x0.f7078a.c(c0879g2.f7012Q, i7, c0879g2.size() + i7)) {
                arrayList.set(i6, str);
            }
            return str;
        }
        byte[] bArr = (byte[]) obj;
        String str2 = new String(bArr, F.f6965a);
        if (x0.f7078a.c(bArr, 0, bArr.length)) {
            arrayList.set(i6, str2);
        }
        return str2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final E o(int i6) {
        ArrayList arrayList = this.f6968L;
        if (i6 >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i6);
            arrayList2.addAll(arrayList);
            return new I(arrayList2);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void q(AbstractC0880h abstractC0880h) {
        d();
        this.f6968L.add(abstractC0880h);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        Object remove = this.f6968L.remove(i6);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof AbstractC0880h) {
            AbstractC0880h abstractC0880h = (AbstractC0880h) remove;
            Charset charset = F.f6965a;
            if (abstractC0880h.size() == 0) {
                return "";
            }
            C0879g c0879g = (C0879g) abstractC0880h;
            return new String(c0879g.f7012Q, c0879g.i(), c0879g.size(), charset);
        }
        return new String((byte[]) remove, F.f6965a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        Object obj2 = this.f6968L.set(i6, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC0880h) {
            AbstractC0880h abstractC0880h = (AbstractC0880h) obj2;
            Charset charset = F.f6965a;
            if (abstractC0880h.size() == 0) {
                return "";
            }
            C0879g c0879g = (C0879g) abstractC0880h;
            return new String(c0879g.f7012Q, c0879g.i(), c0879g.size(), charset);
        }
        return new String((byte[]) obj2, F.f6965a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6968L.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final J t() {
        if (this.f7000H) {
            return new p0(this);
        }
        return this;
    }

    public I(ArrayList arrayList) {
        this.f6968L = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        d();
        if (collection instanceof J) {
            collection = ((J) collection).H();
        }
        boolean addAll = this.f6968L.addAll(i6, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
