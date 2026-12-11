package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class Z extends AbstractC1222d implements InterfaceC1217a0, RandomAccess {

    /* renamed from: T, reason: collision with root package name */
    public final List f8314T;

    static {
        new Z();
    }

    public Z(ArrayList arrayList) {
        super(true);
        this.f8314T = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        a();
        this.f8314T.add(i5, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f8314T.size(), collection);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f8314T.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        List list = this.f8314T;
        if (i5 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i5);
        arrayList.addAll(list);
        return new Z(arrayList);
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final void e(AbstractC1236k abstractC1236k) {
        a();
        this.f8314T.add(abstractC1236k);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        List list = this.f8314T;
        Object obj = list.get(i5);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1236k) {
            AbstractC1236k abstractC1236k = (AbstractC1236k) obj;
            String r6 = abstractC1236k.r();
            if (abstractC1236k.j()) {
                list.set(i5, r6);
            }
            return r6;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, V.f8300a);
        F0 f02 = U0.f8299a;
        if (U0.f8299a.t(bArr, 0, bArr.length)) {
            list.set(i5, str);
        }
        return str;
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final InterfaceC1217a0 h() {
        return this.f8334S ? new M0(this) : this;
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final Object m(int i5) {
        return this.f8314T.get(i5);
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final List n() {
        return Collections.unmodifiableList(this.f8314T);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        Object remove = this.f8314T.remove(i5);
        ((AbstractList) this).modCount++;
        return remove instanceof String ? (String) remove : remove instanceof AbstractC1236k ? ((AbstractC1236k) remove).r() : new String((byte[]) remove, V.f8300a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        a();
        Object obj2 = this.f8314T.set(i5, (String) obj);
        return obj2 instanceof String ? (String) obj2 : obj2 instanceof AbstractC1236k ? ((AbstractC1236k) obj2).r() : new String((byte[]) obj2, V.f8300a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8314T.size();
    }

    public Z() {
        super(false);
        this.f8314T = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        a();
        if (collection instanceof InterfaceC1217a0) {
            collection = ((InterfaceC1217a0) collection).n();
        }
        boolean addAll = this.f8314T.addAll(i5, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public Z(int i5) {
        this(new ArrayList(i5));
    }
}
