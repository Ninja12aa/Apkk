package G4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class b implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1715S = 0;

    /* renamed from: T, reason: collision with root package name */
    public int f1716T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f1717U;

    public b(Object[] array) {
        kotlin.jvm.internal.l.f(array, "array");
        this.f1717U = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1715S) {
            case 0:
                if (this.f1716T < ((e) this.f1717U).a()) {
                }
                break;
            default:
                if (this.f1716T < ((Object[]) this.f1717U).length) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1715S) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i5 = this.f1716T;
                this.f1716T = i5 + 1;
                return ((e) this.f1717U).get(i5);
            default:
                try {
                    Object[] objArr = (Object[]) this.f1717U;
                    int i6 = this.f1716T;
                    this.f1716T = i6 + 1;
                    return objArr[i6];
                } catch (ArrayIndexOutOfBoundsException e6) {
                    this.f1716T--;
                    throw new NoSuchElementException(e6.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1715S) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(e eVar) {
        this.f1717U = eVar;
    }
}
