package O2;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0373w implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public int f3104H;

    /* renamed from: L, reason: collision with root package name */
    public int f3105L;

    /* renamed from: M, reason: collision with root package name */
    public int f3106M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ A f3107Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f3108X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ A f3109Y;

    public C0373w(A a6, int i6) {
        int i7;
        this.f3108X = i6;
        this.f3109Y = a6;
        this.f3107Q = a6;
        this.f3104H = a6.f2300X;
        if (a6.isEmpty()) {
            i7 = -1;
        } else {
            i7 = 0;
        }
        this.f3105L = i7;
        this.f3106M = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3105L >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        A a6 = this.f3107Q;
        if (a6.f2300X == this.f3104H) {
            if (hasNext()) {
                int i6 = this.f3105L;
                this.f3106M = i6;
                int i7 = this.f3108X;
                A a7 = this.f3109Y;
                switch (i7) {
                    case 0:
                        Object obj2 = A.f2295c0;
                        obj = a7.b()[i6];
                        break;
                    case 1:
                        obj = new C0403z(a7, i6);
                        break;
                    default:
                        Object obj3 = A.f2295c0;
                        obj = a7.c()[i6];
                        break;
                }
                int i8 = this.f3105L + 1;
                if (i8 >= a6.f2301Y) {
                    i8 = -1;
                }
                this.f3105L = i8;
                return obj;
            }
            throw new NoSuchElementException();
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z3;
        A a6 = this.f3107Q;
        if (a6.f2300X == this.f3104H) {
            if (this.f3106M >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0236i1.c("no calls to next() since the last call to remove()", z3);
            this.f3104H += 32;
            a6.remove(a6.b()[this.f3106M]);
            this.f3105L--;
            this.f3106M = -1;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
