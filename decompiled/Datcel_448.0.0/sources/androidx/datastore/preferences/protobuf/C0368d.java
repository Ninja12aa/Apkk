package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.protobuf.AbstractC0624g;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0368d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8941a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f8942b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final int f8943c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8944d;

    public C0368d(AbstractC0624g abstractC0624g) {
        this.f8944d = abstractC0624g;
        this.f8943c = abstractC0624g.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8941a) {
            case 0:
                if (this.f8942b < this.f8943c) {
                }
                break;
            case 1:
                if (this.f8942b < this.f8943c) {
                }
                break;
            default:
                if (this.f8942b < this.f8943c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8941a) {
            case 0:
                int i9 = this.f8942b;
                if (i9 >= this.f8943c) {
                    throw new NoSuchElementException();
                }
                this.f8942b = i9 + 1;
                return Byte.valueOf(((AbstractC0371g) this.f8944d).y(i9));
            case 1:
                int i10 = this.f8942b;
                if (i10 >= this.f8943c) {
                    throw new NoSuchElementException();
                }
                this.f8942b = i10 + 1;
                return Byte.valueOf(((C0592h) this.f8944d).A(i10));
            default:
                int i11 = this.f8942b;
                if (i11 >= this.f8943c) {
                    throw new NoSuchElementException();
                }
                this.f8942b = i11 + 1;
                return Byte.valueOf(((AbstractC0624g) this.f8944d).x(i11));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8941a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0368d(AbstractC0371g abstractC0371g) {
        this.f8944d = abstractC0371g;
        this.f8943c = abstractC0371g.size();
    }

    public C0368d(C0592h c0592h) {
        this.f8944d = c0592h;
        this.f8943c = c0592h.size();
    }
}
