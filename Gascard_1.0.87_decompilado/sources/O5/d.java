package O5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final String f3312H;

    /* renamed from: L, reason: collision with root package name */
    public int f3313L;

    /* renamed from: M, reason: collision with root package name */
    public int f3314M;

    /* renamed from: Q, reason: collision with root package name */
    public int f3315Q;

    /* renamed from: X, reason: collision with root package name */
    public int f3316X;

    public d(String str) {
        this.f3312H = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i6;
        int i7 = this.f3313L;
        if (i7 != 0) {
            if (i7 != 1) {
                return false;
            }
            return true;
        }
        int i8 = 2;
        if (this.f3316X < 0) {
            this.f3313L = 2;
            return false;
        }
        String str = this.f3312H;
        int length = str.length();
        int length2 = str.length();
        for (int i9 = this.f3314M; i9 < length2; i9++) {
            char charAt = str.charAt(i9);
            if (charAt == '\n' || charAt == '\r') {
                if (charAt != '\r' || (i6 = i9 + 1) >= str.length() || str.charAt(i6) != '\n') {
                    i8 = 1;
                }
                length = i9;
                this.f3313L = 1;
                this.f3316X = i8;
                this.f3315Q = length;
                return true;
            }
        }
        i8 = -1;
        this.f3313L = 1;
        this.f3316X = i8;
        this.f3315Q = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f3313L = 0;
            int i6 = this.f3315Q;
            int i7 = this.f3314M;
            this.f3314M = this.f3316X + i6;
            return this.f3312H.subSequence(i7, i6).toString();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
