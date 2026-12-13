package x4;

import java.util.NoSuchElementException;

/* renamed from: x4.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464Z extends x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17523a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17524b;

    public C1464Z(Object obj) {
        this.f17523a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f17524b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f17524b) {
            throw new NoSuchElementException();
        }
        this.f17524b = true;
        return this.f17523a;
    }
}
