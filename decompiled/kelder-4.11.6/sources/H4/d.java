package H4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d extends f implements Iterator, S4.a {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f2028W;

    public d(g map, int i5) {
        this.f2028W = i5;
        kotlin.jvm.internal.l.f(map, "map");
        this.f2035V = map;
        this.f2033T = -1;
        this.f2034U = map.f2044Z;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2028W) {
            case 0:
                b();
                int i5 = this.f2032S;
                g gVar = (g) this.f2035V;
                if (i5 >= gVar.f2042X) {
                    throw new NoSuchElementException();
                }
                this.f2032S = i5 + 1;
                this.f2033T = i5;
                e eVar = new e(gVar, i5);
                e();
                return eVar;
            case 1:
                b();
                int i6 = this.f2032S;
                g gVar2 = (g) this.f2035V;
                if (i6 >= gVar2.f2042X) {
                    throw new NoSuchElementException();
                }
                this.f2032S = i6 + 1;
                this.f2033T = i6;
                Object obj = gVar2.f2037S[i6];
                e();
                return obj;
            default:
                b();
                int i7 = this.f2032S;
                g gVar3 = (g) this.f2035V;
                if (i7 >= gVar3.f2042X) {
                    throw new NoSuchElementException();
                }
                this.f2032S = i7 + 1;
                this.f2033T = i7;
                Object[] objArr = gVar3.f2038T;
                kotlin.jvm.internal.l.c(objArr);
                Object obj2 = objArr[this.f2033T];
                e();
                return obj2;
        }
    }
}
