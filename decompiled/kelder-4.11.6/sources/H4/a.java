package H4;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class a implements ListIterator, S4.a {

    /* renamed from: T, reason: collision with root package name */
    public int f2015T;

    /* renamed from: V, reason: collision with root package name */
    public int f2017V;

    /* renamed from: W, reason: collision with root package name */
    public final G4.f f2018W;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2014S = 0;

    /* renamed from: U, reason: collision with root package name */
    public int f2016U = -1;

    public a(c cVar, int i5) {
        int i6;
        this.f2018W = cVar;
        this.f2015T = i5;
        i6 = ((AbstractList) cVar).modCount;
        this.f2017V = i6;
    }

    public void a() {
        int i5;
        i5 = ((AbstractList) ((b) this.f2018W).f2023W).modCount;
        if (i5 != this.f2017V) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i5;
        int i6;
        switch (this.f2014S) {
            case 0:
                a();
                int i7 = this.f2015T;
                this.f2015T = i7 + 1;
                b bVar = (b) this.f2018W;
                bVar.add(i7, obj);
                this.f2016U = -1;
                i5 = ((AbstractList) bVar).modCount;
                this.f2017V = i5;
                break;
            default:
                b();
                int i8 = this.f2015T;
                this.f2015T = i8 + 1;
                c cVar = (c) this.f2018W;
                cVar.add(i8, obj);
                this.f2016U = -1;
                i6 = ((AbstractList) cVar).modCount;
                this.f2017V = i6;
                break;
        }
    }

    public void b() {
        int i5;
        i5 = ((AbstractList) ((c) this.f2018W)).modCount;
        if (i5 != this.f2017V) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2014S) {
            case 0:
                if (this.f2015T < ((b) this.f2018W).f2021U) {
                }
                break;
            default:
                if (this.f2015T < ((c) this.f2018W).f2026T) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f2014S) {
            case 0:
                if (this.f2015T > 0) {
                }
                break;
            default:
                if (this.f2015T > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f2014S) {
            case 0:
                a();
                int i5 = this.f2015T;
                b bVar = (b) this.f2018W;
                if (i5 >= bVar.f2021U) {
                    throw new NoSuchElementException();
                }
                this.f2015T = i5 + 1;
                this.f2016U = i5;
                return bVar.f2019S[bVar.f2020T + i5];
            default:
                b();
                int i6 = this.f2015T;
                c cVar = (c) this.f2018W;
                if (i6 >= cVar.f2026T) {
                    throw new NoSuchElementException();
                }
                this.f2015T = i6 + 1;
                this.f2016U = i6;
                return cVar.f2025S[i6];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f2014S) {
        }
        return this.f2015T;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f2014S) {
            case 0:
                a();
                int i5 = this.f2015T;
                if (i5 <= 0) {
                    throw new NoSuchElementException();
                }
                int i6 = i5 - 1;
                this.f2015T = i6;
                this.f2016U = i6;
                b bVar = (b) this.f2018W;
                return bVar.f2019S[bVar.f2020T + i6];
            default:
                b();
                int i7 = this.f2015T;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f2015T = i8;
                this.f2016U = i8;
                return ((c) this.f2018W).f2025S[i8];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f2014S) {
        }
        return this.f2015T - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i5;
        int i6;
        switch (this.f2014S) {
            case 0:
                a();
                int i7 = this.f2016U;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                b bVar = (b) this.f2018W;
                bVar.b(i7);
                this.f2015T = this.f2016U;
                this.f2016U = -1;
                i5 = ((AbstractList) bVar).modCount;
                this.f2017V = i5;
                return;
            default:
                b();
                int i8 = this.f2016U;
                if (i8 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c cVar = (c) this.f2018W;
                cVar.b(i8);
                this.f2015T = this.f2016U;
                this.f2016U = -1;
                i6 = ((AbstractList) cVar).modCount;
                this.f2017V = i6;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f2014S) {
            case 0:
                a();
                int i5 = this.f2016U;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((b) this.f2018W).set(i5, obj);
                return;
            default:
                b();
                int i6 = this.f2016U;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((c) this.f2018W).set(i6, obj);
                return;
        }
    }

    public a(b bVar, int i5) {
        int i6;
        this.f2018W = bVar;
        this.f2015T = i5;
        i6 = ((AbstractList) bVar).modCount;
        this.f2017V = i6;
    }
}
