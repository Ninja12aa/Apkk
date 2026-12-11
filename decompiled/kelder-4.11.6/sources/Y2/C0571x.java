package Y2;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1164s3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1171t3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: Y2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0571x extends AbstractSequentialList implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4920S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final List f4921T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f4922U;

    public C0571x(C1171t3 c1171t3, InterfaceC1094j3 interfaceC1094j3) {
        c1171t3.getClass();
        this.f4921T = c1171t3;
        this.f4922U = interfaceC1094j3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.f4920S) {
            case 0:
                return this.f4921T.isEmpty();
            default:
                return ((C1171t3) this.f4921T).isEmpty();
        }
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        switch (this.f4920S) {
            case 0:
                return new C0553v(this, this.f4921T.listIterator(i5), 1);
            default:
                return new C1164s3(this, ((C1171t3) this.f4921T).listIterator(i5), 1);
        }
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        switch (this.f4920S) {
            case 0:
                this.f4921T.subList(i5, i6).clear();
                return;
            default:
                ((C1171t3) this.f4921T).subList(i5, i6).clear();
                throw null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f4920S) {
            case 0:
                return this.f4921T.size();
            default:
                return ((C1171t3) this.f4921T).f7962V;
        }
    }

    public C0571x(List list, Q7 q7) {
        list.getClass();
        this.f4921T = list;
        this.f4922U = q7;
    }
}
