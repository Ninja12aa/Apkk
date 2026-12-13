package P7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f5359a;

    /* renamed from: b, reason: collision with root package name */
    public int f5360b;

    /* renamed from: c, reason: collision with root package name */
    public int f5361c;

    /* renamed from: d, reason: collision with root package name */
    public int f5362d;

    /* renamed from: e, reason: collision with root package name */
    public int f5363e;

    public d(String str) {
        this.f5359a = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9;
        int i10;
        int i11 = this.f5360b;
        if (i11 != 0) {
            return i11 == 1;
        }
        if (this.f5363e < 0) {
            this.f5360b = 2;
            return false;
        }
        String str = this.f5359a;
        int length = str.length();
        int length2 = str.length();
        for (int i12 = this.f5361c; i12 < length2; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '\n' || charAt == '\r') {
                i9 = (charAt == '\r' && (i10 = i12 + 1) < str.length() && str.charAt(i10) == '\n') ? 2 : 1;
                length = i12;
                this.f5360b = 1;
                this.f5363e = i9;
                this.f5362d = length;
                return true;
            }
        }
        i9 = -1;
        this.f5360b = 1;
        this.f5363e = i9;
        this.f5362d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5360b = 0;
        int i9 = this.f5362d;
        int i10 = this.f5361c;
        this.f5361c = this.f5363e + i9;
        return this.f5359a.subSequence(i10, i9).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
