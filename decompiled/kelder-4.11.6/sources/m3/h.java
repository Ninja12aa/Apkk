package m3;

import X2.E4;
import i1.n;
import java.util.Iterator;
import java.util.NoSuchElementException;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class h implements Iterator {

    /* renamed from: T, reason: collision with root package name */
    public String f10927T;

    /* renamed from: U, reason: collision with root package name */
    public final String f10928U;

    /* renamed from: V, reason: collision with root package name */
    public final c f10929V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f10930W;

    /* renamed from: Y, reason: collision with root package name */
    public int f10932Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ n f10933Z;

    /* renamed from: S, reason: collision with root package name */
    public int f10926S = 2;

    /* renamed from: X, reason: collision with root package name */
    public int f10931X = 0;

    public h(n nVar, E2.j jVar, String str) {
        this.f10933Z = nVar;
        this.f10929V = (c) jVar.f1353d;
        this.f10930W = jVar.f1351b;
        this.f10932Y = jVar.f1352c;
        this.f10928U = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5;
        String str;
        String str2;
        c cVar;
        int i6 = this.f10926S;
        if (i6 == 4) {
            throw new IllegalStateException();
        }
        int j = AbstractC1781v.j(i6);
        if (j == 0) {
            return true;
        }
        if (j == 2) {
            return false;
        }
        this.f10926S = 4;
        int i7 = this.f10931X;
        while (true) {
            i5 = this.f10931X;
            if (i5 == -1) {
                this.f10926S = 3;
                str = null;
                break;
            }
            b bVar = (b) this.f10933Z.f9994T;
            String str3 = this.f10928U;
            int length = str3.length();
            E4.g(i5, length);
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                }
                if (str3.charAt(i5) == bVar.f10923a) {
                    break;
                }
                i5++;
            }
            str2 = this.f10928U;
            if (i5 == -1) {
                i5 = str2.length();
                this.f10931X = -1;
            } else {
                this.f10931X = i5 + 1;
            }
            int i8 = this.f10931X;
            if (i8 == i7) {
                int i9 = i8 + 1;
                this.f10931X = i9;
                if (i9 > str2.length()) {
                    this.f10931X = -1;
                }
            } else {
                cVar = this.f10929V;
                if (i7 < i5) {
                    str2.charAt(i7);
                    cVar.getClass();
                }
                if (i5 > i7) {
                    str2.charAt(i5 - 1);
                    cVar.getClass();
                }
                if (!this.f10930W || i7 != i5) {
                    break;
                }
                i7 = this.f10931X;
            }
        }
        int i10 = this.f10932Y;
        if (i10 == 1) {
            i5 = str2.length();
            this.f10931X = -1;
            if (i5 > i7) {
                str2.charAt(i5 - 1);
                cVar.getClass();
            }
        } else {
            this.f10932Y = i10 - 1;
        }
        str = str2.subSequence(i7, i5).toString();
        this.f10927T = str;
        if (this.f10926S == 3) {
            return false;
        }
        this.f10926S = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10926S = 2;
        String str = this.f10927T;
        this.f10927T = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
