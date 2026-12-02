package O2;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0314q extends C0274m implements ListIterator {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ r f3035X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314q(r rVar) {
        super(rVar);
        this.f3035X = rVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        r rVar = this.f3035X;
        boolean isEmpty = rVar.isEmpty();
        a();
        ((ListIterator) this.f2993L).add(obj);
        rVar.f3051Y.f3083X++;
        if (isEmpty) {
            rVar.d();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f2993L).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f2993L).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f2993L).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f2993L).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f2993L).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314q(r rVar, int i6) {
        super(rVar, ((List) rVar.f3047L).listIterator(i6));
        this.f3035X = rVar;
    }
}
