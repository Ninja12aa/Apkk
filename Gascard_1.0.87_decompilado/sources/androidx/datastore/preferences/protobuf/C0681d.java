package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.C0879g;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0681d implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f5886H = 0;

    /* renamed from: L, reason: collision with root package name */
    public int f5887L = 0;

    /* renamed from: M, reason: collision with root package name */
    public final int f5888M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f5889Q;

    public C0681d(com.google.android.gms.internal.auth.G g6) {
        this.f5889Q = g6;
        this.f5888M = g6.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5886H) {
            case 0:
                if (this.f5887L < this.f5888M) {
                    return true;
                }
                return false;
            case 1:
                if (this.f5887L < this.f5888M) {
                    return true;
                }
                return false;
            default:
                if (this.f5887L < this.f5888M) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5886H) {
            case 0:
                int i6 = this.f5887L;
                if (i6 < this.f5888M) {
                    this.f5887L = i6 + 1;
                    return Byte.valueOf(((C0684g) this.f5889Q).i(i6));
                }
                throw new NoSuchElementException();
            case 1:
                int i7 = this.f5887L;
                if (i7 < this.f5888M) {
                    this.f5887L = i7 + 1;
                    return Byte.valueOf(((com.google.android.gms.internal.auth.G) this.f5889Q).e(i7));
                }
                throw new NoSuchElementException();
            default:
                int i8 = this.f5887L;
                if (i8 < this.f5888M) {
                    this.f5887L = i8 + 1;
                    return Byte.valueOf(((C0879g) this.f5889Q).j(i8));
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5886H) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0681d(C0684g c0684g) {
        this.f5889Q = c0684g;
        this.f5888M = c0684g.size();
    }

    public C0681d(C0879g c0879g) {
        this.f5889Q = c0879g;
        this.f5888M = c0879g.size();
    }
}
