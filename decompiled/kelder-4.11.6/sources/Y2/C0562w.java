package Y2;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1164s3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1171t3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: Y2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0562w extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4913S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final List f4914T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f4915U;

    public C0562w(C1171t3 c1171t3, InterfaceC1094j3 interfaceC1094j3) {
        c1171t3.getClass();
        this.f4914T = c1171t3;
        this.f4915U = interfaceC1094j3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        switch (this.f4913S) {
            case 0:
                return ((Q7) this.f4915U).f(this.f4914T.get(i5));
            default:
                return ((InterfaceC1094j3) this.f4915U).c(((C1171t3) this.f4914T).get(i5));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.f4913S) {
            case 0:
                return this.f4914T.isEmpty();
            default:
                return ((C1171t3) this.f4914T).isEmpty();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.f4913S) {
        }
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        switch (this.f4913S) {
            case 0:
                return new C0553v(this, this.f4914T.listIterator(i5), 0);
            default:
                return new C1164s3(this, ((C1171t3) this.f4914T).listIterator(i5), 0);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        switch (this.f4913S) {
            case 0:
                return ((Q7) this.f4915U).f(this.f4914T.remove(i5));
            default:
                ((C1171t3) this.f4914T).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        switch (this.f4913S) {
            case 0:
                this.f4914T.subList(i5, i6).clear();
                return;
            default:
                ((C1171t3) this.f4914T).subList(i5, i6).clear();
                throw null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f4913S) {
            case 0:
                return this.f4914T.size();
            default:
                return ((C1171t3) this.f4914T).f7962V;
        }
    }

    public C0562w(List list, Q7 q7) {
        list.getClass();
        this.f4914T = list;
        this.f4915U = q7;
    }
}
