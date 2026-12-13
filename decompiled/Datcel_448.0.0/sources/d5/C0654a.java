package d5;

import java.util.AbstractMap;
import java.util.Iterator;

/* renamed from: d5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0654a implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f11440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11441b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0655b f11442c;

    public C0654a(C0655b c0655b, int i9, boolean z8) {
        this.f11442c = c0655b;
        this.f11441b = z8;
        this.f11440a = i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11441b ? this.f11440a >= 0 : this.f11440a < this.f11442c.f11443a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0655b c0655b = this.f11442c;
        Object[] objArr = c0655b.f11443a;
        int i9 = this.f11440a;
        Object obj = objArr[i9];
        Object obj2 = c0655b.f11444b[i9];
        this.f11440a = this.f11441b ? i9 - 1 : i9 + 1;
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
    }
}
