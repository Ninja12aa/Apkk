package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5;
import com.google.protobuf.AbstractC1232i;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0621d implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5721S = 0;

    /* renamed from: T, reason: collision with root package name */
    public int f5722T = 0;

    /* renamed from: U, reason: collision with root package name */
    public final int f5723U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f5724V;

    public C0621d(com.google.android.gms.internal.measurement.U u3) {
        this.f5724V = u3;
        this.f5723U = u3.b();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5721S) {
            case 0:
                if (this.f5722T < this.f5723U) {
                }
                break;
            case 1:
                if (this.f5722T < this.f5723U) {
                }
                break;
            case 2:
                if (this.f5722T < this.f5723U) {
                }
                break;
            default:
                if (this.f5722T < this.f5723U) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5721S) {
            case 0:
                int i5 = this.f5722T;
                if (i5 >= this.f5723U) {
                    throw new NoSuchElementException();
                }
                this.f5722T = i5 + 1;
                return Byte.valueOf(((AbstractC0624g) this.f5724V).i(i5));
            case 1:
                int i6 = this.f5722T;
                if (i6 >= this.f5723U) {
                    throw new NoSuchElementException();
                }
                this.f5722T = i6 + 1;
                return Byte.valueOf(((com.google.android.gms.internal.measurement.U) this.f5724V).a(i6));
            case 2:
                int i7 = this.f5722T;
                if (i7 >= this.f5723U) {
                    throw new NoSuchElementException();
                }
                this.f5722T = i7 + 1;
                return Byte.valueOf(((AbstractC1096j5) this.f5724V).b(i7));
            default:
                int i8 = this.f5722T;
                if (i8 >= this.f5723U) {
                    throw new NoSuchElementException();
                }
                this.f5722T = i8 + 1;
                return Byte.valueOf(((AbstractC1232i) this.f5724V).i(i8));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5721S) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0621d(AbstractC1096j5 abstractC1096j5) {
        this.f5724V = abstractC1096j5;
        this.f5723U = abstractC1096j5.c();
    }

    public C0621d(AbstractC1232i abstractC1232i) {
        this.f5724V = abstractC1232i;
        this.f5723U = abstractC1232i.size();
    }

    public C0621d(AbstractC0624g abstractC0624g) {
        this.f5724V = abstractC0624g;
        this.f5723U = abstractC0624g.size();
    }
}
