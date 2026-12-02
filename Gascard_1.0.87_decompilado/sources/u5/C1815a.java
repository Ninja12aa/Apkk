package u5;

import G5.i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import n0.AbstractC1470q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1815a extends AbstractC1470q implements Iterator, H5.a {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f13620X;

    public C1815a(C1817c c1817c, int i6) {
        this.f13620X = i6;
        i.f("map", c1817c);
        this.f12100Q = c1817c;
        this.f12098L = -1;
        this.f12099M = c1817c.f13632a0;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f13620X) {
            case 0:
                b();
                int i6 = this.f12097H;
                C1817c c1817c = (C1817c) this.f12100Q;
                if (i6 < c1817c.f13630Y) {
                    this.f12097H = i6 + 1;
                    this.f12098L = i6;
                    C1816b c1816b = new C1816b(c1817c, i6);
                    e();
                    return c1816b;
                }
                throw new NoSuchElementException();
            case 1:
                b();
                int i7 = this.f12097H;
                C1817c c1817c2 = (C1817c) this.f12100Q;
                if (i7 < c1817c2.f13630Y) {
                    this.f12097H = i7 + 1;
                    this.f12098L = i7;
                    Object obj = c1817c2.f13625H[i7];
                    e();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                b();
                int i8 = this.f12097H;
                C1817c c1817c3 = (C1817c) this.f12100Q;
                if (i8 < c1817c3.f13630Y) {
                    this.f12097H = i8 + 1;
                    this.f12098L = i8;
                    Object[] objArr = c1817c3.f13626L;
                    i.c(objArr);
                    Object obj2 = objArr[this.f12098L];
                    e();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }
}
