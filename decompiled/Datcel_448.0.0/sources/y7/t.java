package y7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class t implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public int f17862a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17863b;

    /* renamed from: c, reason: collision with root package name */
    public int f17864c;

    /* renamed from: d, reason: collision with root package name */
    public int f17865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f17866e;

    public t(u uVar) {
        this.f17866e = uVar;
        this.f17864c = uVar.f17870d;
        this.f17865d = uVar.f17869c;
    }

    public final boolean a() {
        this.f17862a = 3;
        int i9 = this.f17864c;
        if (i9 == 0) {
            this.f17862a = 2;
        } else {
            u uVar = this.f17866e;
            Object[] objArr = uVar.f17867a;
            int i10 = this.f17865d;
            this.f17863b = objArr[i10];
            this.f17862a = 1;
            this.f17865d = (i10 + 1) % uVar.f17868b;
            this.f17864c = i9 - 1;
        }
        return this.f17862a == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.f17862a;
        if (i9 == 0) {
            return a();
        }
        if (i9 == 1) {
            return true;
        }
        if (i9 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f17862a;
        if (i9 == 1) {
            this.f17862a = 0;
            return this.f17863b;
        }
        if (i9 == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.f17862a = 0;
        return this.f17863b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
