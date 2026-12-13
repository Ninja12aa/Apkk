package y7;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: y7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1545a extends kotlin.jvm.internal.a implements ListIterator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1547c f17848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1545a(AbstractC1547c abstractC1547c, int i9) {
        super(abstractC1547c);
        this.f17848d = abstractC1547c;
        int v9 = abstractC1547c.v();
        if (i9 < 0 || i9 > v9) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, v9, ", size: "));
        }
        this.f13720b = i9;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f13720b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f13720b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f13720b - 1;
        this.f13720b = i9;
        return this.f17848d.get(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f13720b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
