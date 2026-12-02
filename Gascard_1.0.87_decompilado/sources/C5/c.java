package C5;

import G5.i;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public String f728H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f729L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ d f730M;

    public c(d dVar) {
        this.f730M = dVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f728H == null && !this.f729L) {
            String readLine = ((BufferedReader) this.f730M.f732b).readLine();
            this.f728H = readLine;
            if (readLine == null) {
                this.f729L = true;
            }
        }
        if (this.f728H != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            String str = this.f728H;
            this.f728H = null;
            i.c(str);
            return str;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
