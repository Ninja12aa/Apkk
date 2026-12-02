package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q extends B implements RandomAccess, S {

    /* renamed from: L, reason: collision with root package name */
    public final List f6575L;

    static {
        new Q();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(int i6) {
        super(true);
        ArrayList arrayList = new ArrayList(i6);
        this.f6575L = arrayList;
    }

    @Override // com.google.android.gms.internal.auth.S
    public final List N() {
        return Collections.unmodifiableList(this.f6575L);
    }

    @Override // com.google.android.gms.internal.auth.S
    public final S a() {
        if (this.f6551H) {
            return new r0(this);
        }
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i6, Object obj) {
        d();
        this.f6575L.add(i6, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        d();
        if (collection instanceof S) {
            collection = ((S) collection).N();
        }
        boolean addAll = this.f6575L.addAll(i6, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.auth.M
    public final M b(int i6) {
        List list = this.f6575L;
        if (i6 >= list.size()) {
            ArrayList arrayList = new ArrayList(i6);
            arrayList.addAll(list);
            return new Q(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f6575L.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String get(int i6) {
        String str;
        List list = this.f6575L;
        Object obj = list.get(i6);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof G) {
            G g6 = (G) obj;
            Charset charset = O.f6573a;
            if (g6.f() == 0) {
                str = "";
            } else {
                str = new String(g6.f6565L, 0, g6.f(), charset);
            }
            byte[] bArr = g6.f6565L;
            int f2 = g6.f();
            x0.f6680a.getClass();
            if (C0816x.b(bArr, 0, f2)) {
                list.set(i6, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, O.f6573a);
        C0816x c0816x = x0.f6680a;
        int length = bArr2.length;
        c0816x.getClass();
        if (C0816x.b(bArr2, 0, length)) {
            list.set(i6, str2);
        }
        return str2;
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        Object remove = this.f6575L.remove(i6);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof G) {
            G g6 = (G) remove;
            Charset charset = O.f6573a;
            if (g6.f() == 0) {
                return "";
            }
            return new String(g6.f6565L, 0, g6.f(), charset);
        }
        return new String((byte[]) remove, O.f6573a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        Object obj2 = this.f6575L.set(i6, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof G) {
            G g6 = (G) obj2;
            Charset charset = O.f6573a;
            if (g6.f() == 0) {
                return "";
            }
            return new String(g6.f6565L, 0, g6.f(), charset);
        }
        return new String((byte[]) obj2, O.f6573a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6575L.size();
    }

    public Q(ArrayList arrayList) {
        super(true);
        this.f6575L = arrayList;
    }

    public Q() {
        super(false);
        this.f6575L = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f6575L.size(), collection);
    }
}
