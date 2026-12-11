package a5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final String f5275S;

    /* renamed from: T, reason: collision with root package name */
    public int f5276T;

    /* renamed from: U, reason: collision with root package name */
    public int f5277U;

    /* renamed from: V, reason: collision with root package name */
    public int f5278V;

    /* renamed from: W, reason: collision with root package name */
    public int f5279W;

    public d(String string) {
        kotlin.jvm.internal.l.f(string, "string");
        this.f5275S = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5;
        int i6;
        int i7 = this.f5276T;
        if (i7 != 0) {
            return i7 == 1;
        }
        if (this.f5279W < 0) {
            this.f5276T = 2;
            return false;
        }
        String str = this.f5275S;
        int length = str.length();
        int length2 = str.length();
        for (int i8 = this.f5277U; i8 < length2; i8++) {
            char charAt = str.charAt(i8);
            if (charAt == '\n' || charAt == '\r') {
                i5 = (charAt == '\r' && (i6 = i8 + 1) < str.length() && str.charAt(i6) == '\n') ? 2 : 1;
                length = i8;
                this.f5276T = 1;
                this.f5279W = i5;
                this.f5278V = length;
                return true;
            }
        }
        i5 = -1;
        this.f5276T = 1;
        this.f5279W = i5;
        this.f5278V = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5276T = 0;
        int i5 = this.f5278V;
        int i6 = this.f5277U;
        this.f5277U = this.f5279W + i5;
        return this.f5275S.subSequence(i6, i5).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
