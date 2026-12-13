package d5;

import g5.C0764g;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class l implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11457a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f11458b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterable f11459c;

    public l(C0764g c0764g) {
        this.f11459c = c0764g;
        this.f11458b = c0764g.f12194b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11457a) {
            case 0:
                if (this.f11458b >= 0) {
                }
                break;
            default:
                if (this.f11458b < ((C0764g) this.f11459c).f12195c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11457a) {
            case 0:
                int i9 = this.f11458b;
                h hVar = new h();
                Math.pow(2.0d, i9);
                this.f11458b--;
                return hVar;
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException("No more elements.");
                }
                o5.c[] cVarArr = ((C0764g) this.f11459c).f12193a;
                int i10 = this.f11458b;
                o5.c cVar = cVarArr[i10];
                this.f11458b = i10 + 1;
                return cVar;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f11457a) {
            case 0:
                return;
            default:
                throw new UnsupportedOperationException("Can't remove component from immutable Path!");
        }
    }

    public l(m mVar) {
        this.f11459c = mVar;
        this.f11458b = mVar.f11461b - 1;
    }

    private final void a() {
    }
}
