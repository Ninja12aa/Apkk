package x9;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
final class n implements ga.d {

    /* renamed from: a, reason: collision with root package name */
    private final BufferedReader f36171a;

    public static final class a implements Iterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private String f36172a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f36173b;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f36172a;
            this.f36172a = null;
            aa.k.c(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36172a == null && !this.f36173b) {
                String readLine = n.this.f36171a.readLine();
                this.f36172a = readLine;
                if (readLine == null) {
                    this.f36173b = true;
                }
            }
            return this.f36172a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n(BufferedReader bufferedReader) {
        aa.k.f(bufferedReader, "reader");
        this.f36171a = bufferedReader;
    }

    @Override // ga.d
    public Iterator iterator() {
        return new a();
    }
}
