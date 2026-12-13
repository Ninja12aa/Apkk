package x4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: x4.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1462X extends x0 {

    /* renamed from: a, reason: collision with root package name */
    public int f17516a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17517b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17518c;

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f17519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17520e;

    public C1462X() {
        this.f17516a = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i9 = this.f17516a;
        if (i9 == 4) {
            throw new IllegalStateException();
        }
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            return true;
        }
        if (d4 == 2) {
            return false;
        }
        this.f17516a = 4;
        switch (this.f17518c) {
            case 0:
                do {
                    Iterator it = this.f17519d;
                    if (!it.hasNext()) {
                        this.f17516a = 3;
                        next = null;
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((w4.e) this.f17520e).apply(next));
            default:
                do {
                    Iterator it2 = this.f17519d;
                    if (!it2.hasNext()) {
                        this.f17516a = 3;
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                    }
                } while (!((r0) this.f17520e).f17595b.contains(next));
        }
        this.f17517b = next;
        if (this.f17516a == 3) {
            return false;
        }
        this.f17516a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f17516a = 2;
        Object obj = this.f17517b;
        this.f17517b = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1462X(Iterator it, w4.e eVar) {
        this();
        this.f17518c = 0;
        this.f17519d = it;
        this.f17520e = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1462X(r0 r0Var) {
        this();
        this.f17518c = 1;
        this.f17520e = r0Var;
        this.f17519d = r0Var.f17594a.iterator();
    }
}
