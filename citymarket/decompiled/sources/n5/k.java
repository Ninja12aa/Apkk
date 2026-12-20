package n5;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class k extends SparseArray {

    /* renamed from: a, reason: collision with root package name */
    private b f31570a = new b();

    private class b implements Iterable {
        private b() {
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new c();
        }
    }

    private class c implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private int f31572a;

        private c() {
            this.f31572a = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31572a < k.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            k kVar = k.this;
            int i10 = this.f31572a;
            this.f31572a = i10 + 1;
            return kVar.valueAt(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public Iterable a() {
        return this.f31570a;
    }
}
