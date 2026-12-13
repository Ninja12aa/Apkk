package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class F extends AbstractC0586b implements G, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10807b;

    static {
        new F(10).f10841a = false;
    }

    public F(int i9) {
        this(new ArrayList(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final A a(int i9) {
        ArrayList arrayList = this.f10807b;
        if (i9 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i9);
        arrayList2.addAll(arrayList);
        return new F(arrayList2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        i();
        this.f10807b.add(i9, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f10807b.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final G b() {
        return this.f10841a ? new k0(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final Object c(int i9) {
        return this.f10807b.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        this.f10807b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final List d() {
        return Collections.unmodifiableList(this.f10807b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        String str;
        ArrayList arrayList = this.f10807b;
        Object obj = arrayList.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof AbstractC0593i)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, B.f10792a);
            android.support.v4.media.session.b bVar = s0.f10915a;
            if (s0.f10915a.x(bArr, 0, bArr.length)) {
                arrayList.set(i9, str2);
            }
            return str2;
        }
        AbstractC0593i abstractC0593i = (AbstractC0593i) obj;
        abstractC0593i.getClass();
        Charset charset = B.f10792a;
        if (abstractC0593i.size() == 0) {
            str = StringUtils.EMPTY;
        } else {
            C0592h c0592h = (C0592h) abstractC0593i;
            str = new String(c0592h.f10867d, c0592h.z(), c0592h.size(), charset);
        }
        C0592h c0592h2 = (C0592h) abstractC0593i;
        int z8 = c0592h2.z();
        if (s0.f10915a.x(c0592h2.f10867d, z8, c0592h2.size() + z8)) {
            arrayList.set(i9, str);
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final void p(AbstractC0593i abstractC0593i) {
        i();
        this.f10807b.add(abstractC0593i);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        i();
        Object remove = this.f10807b.remove(i9);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof AbstractC0593i)) {
            return new String((byte[]) remove, B.f10792a);
        }
        AbstractC0593i abstractC0593i = (AbstractC0593i) remove;
        abstractC0593i.getClass();
        Charset charset = B.f10792a;
        if (abstractC0593i.size() == 0) {
            return StringUtils.EMPTY;
        }
        C0592h c0592h = (C0592h) abstractC0593i;
        return new String(c0592h.f10867d, c0592h.z(), c0592h.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        i();
        Object obj2 = this.f10807b.set(i9, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC0593i)) {
            return new String((byte[]) obj2, B.f10792a);
        }
        AbstractC0593i abstractC0593i = (AbstractC0593i) obj2;
        abstractC0593i.getClass();
        Charset charset = B.f10792a;
        if (abstractC0593i.size() == 0) {
            return StringUtils.EMPTY;
        }
        C0592h c0592h = (C0592h) abstractC0593i;
        return new String(c0592h.f10867d, c0592h.z(), c0592h.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10807b.size();
    }

    public F(ArrayList arrayList) {
        this.f10807b = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        i();
        if (collection instanceof G) {
            collection = ((G) collection).d();
        }
        boolean addAll = this.f10807b.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
