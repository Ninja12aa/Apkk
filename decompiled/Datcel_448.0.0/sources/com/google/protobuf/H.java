package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class H extends AbstractC0615b implements I, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final List f11305b;

    static {
        new H();
    }

    public H(ArrayList arrayList) {
        super(true);
        this.f11305b = arrayList;
    }

    @Override // com.google.protobuf.C
    public final C a(int i9) {
        List list = this.f11305b;
        if (i9 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i9);
        arrayList.addAll(list);
        return new H(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        i();
        this.f11305b.add(i9, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f11305b.size(), collection);
    }

    @Override // com.google.protobuf.I
    public final I b() {
        return this.f11335a ? new q0(this) : this;
    }

    @Override // com.google.protobuf.I
    public final Object c(int i9) {
        return this.f11305b.get(i9);
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        this.f11305b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.I
    public final List d() {
        return Collections.unmodifiableList(this.f11305b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        String str;
        List list = this.f11305b;
        Object obj = list.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof AbstractC0626i)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, D.f11274a);
            j0 j0Var = y0.f11412a;
            if (y0.f11412a.q(bArr, 0, bArr.length)) {
                list.set(i9, str2);
            }
            return str2;
        }
        AbstractC0626i abstractC0626i = (AbstractC0626i) obj;
        abstractC0626i.getClass();
        Charset charset = D.f11274a;
        if (abstractC0626i.size() == 0) {
            str = StringUtils.EMPTY;
        } else {
            C0625h c0625h = (C0625h) abstractC0626i;
            str = new String(c0625h.f11358d, c0625h.y(), c0625h.size(), charset);
        }
        C0625h c0625h2 = (C0625h) abstractC0626i;
        int y8 = c0625h2.y();
        if (y0.f11412a.q(c0625h2.f11358d, y8, c0625h2.size() + y8)) {
            list.set(i9, str);
        }
        return str;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        i();
        Object remove = this.f11305b.remove(i9);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof AbstractC0626i)) {
            return new String((byte[]) remove, D.f11274a);
        }
        AbstractC0626i abstractC0626i = (AbstractC0626i) remove;
        abstractC0626i.getClass();
        Charset charset = D.f11274a;
        if (abstractC0626i.size() == 0) {
            return StringUtils.EMPTY;
        }
        C0625h c0625h = (C0625h) abstractC0626i;
        return new String(c0625h.f11358d, c0625h.y(), c0625h.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        i();
        Object obj2 = this.f11305b.set(i9, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC0626i)) {
            return new String((byte[]) obj2, D.f11274a);
        }
        AbstractC0626i abstractC0626i = (AbstractC0626i) obj2;
        abstractC0626i.getClass();
        Charset charset = D.f11274a;
        if (abstractC0626i.size() == 0) {
            return StringUtils.EMPTY;
        }
        C0625h c0625h = (C0625h) abstractC0626i;
        return new String(c0625h.f11358d, c0625h.y(), c0625h.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11305b.size();
    }

    public H() {
        super(false);
        this.f11305b = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        i();
        if (collection instanceof I) {
            collection = ((I) collection).d();
        }
        boolean addAll = this.f11305b.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public H(int i9) {
        this(new ArrayList(i9));
    }
}
