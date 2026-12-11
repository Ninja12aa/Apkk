package n3;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class q extends T2.g {

    /* renamed from: T, reason: collision with root package name */
    public final Object f11373T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f11374U;

    public q(Object obj) {
        super(6);
        this.f11373T = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f11374U;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f11374U) {
            throw new NoSuchElementException();
        }
        this.f11374U = true;
        return this.f11373T;
    }
}
