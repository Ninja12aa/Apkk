package v6;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class h0 implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    private j f34726a;

    /* renamed from: b, reason: collision with root package name */
    private int f34727b = 0;

    h0(j jVar) {
        this.f34726a = jVar;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f34727b < this.f34726a.f34741b;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        int i10 = this.f34727b;
        j jVar = this.f34726a;
        if (i10 >= jVar.f34741b) {
            throw new NoSuchElementException("VectorEnumerator");
        }
        Object[] objArr = jVar.f34740a;
        this.f34727b = i10 + 1;
        return objArr[i10];
    }
}
