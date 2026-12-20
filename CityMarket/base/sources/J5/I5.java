package J5;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I5 extends E5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient D5 f3466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient C5 f3467d;

    public I5(D5 d10, C5 c10) {
        this.f3466c = d10;
        this.f3467d = c10;
    }

    @Override // J5.C4
    public final int b(Object[] objArr) {
        return this.f3467d.b(objArr);
    }

    @Override // J5.C4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3466c.get(obj) != null;
    }

    @Override // J5.C4
    /* JADX INFO: renamed from: e */
    public final A5 iterator() {
        return this.f3467d.listIterator(0);
    }

    @Override // J5.E5, J5.C4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f3467d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3466c.size();
    }
}
