package w4;

import D0.k;
import java.util.Iterator;
import java.util.NoSuchElementException;
import u1.C1279b;

/* loaded from: classes.dex */
public final class g implements Iterator {

    /* renamed from: b, reason: collision with root package name */
    public String f17296b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f17297c;

    /* renamed from: d, reason: collision with root package name */
    public final c f17298d;

    /* renamed from: f, reason: collision with root package name */
    public int f17300f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1279b f17301t;

    /* renamed from: a, reason: collision with root package name */
    public int f17295a = 2;

    /* renamed from: e, reason: collision with root package name */
    public int f17299e = 0;

    public g(C1279b c1279b, k kVar, CharSequence charSequence) {
        this.f17301t = c1279b;
        this.f17298d = (c) kVar.f1285b;
        this.f17300f = kVar.f1284a;
        this.f17297c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i9 = this.f17295a;
        if (i9 == 4) {
            throw new IllegalStateException();
        }
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            return true;
        }
        if (d4 == 2) {
            return false;
        }
        this.f17295a = 4;
        int i10 = this.f17299e;
        while (true) {
            int i11 = this.f17299e;
            if (i11 == -1) {
                this.f17295a = 3;
                str = null;
                break;
            }
            C1419b c1419b = (C1419b) this.f17301t.f16337a;
            CharSequence charSequence = this.f17297c;
            int length = charSequence.length();
            u2.i.k(i11, length);
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                }
                if (c1419b.a(charSequence.charAt(i11))) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                i11 = charSequence.length();
                this.f17299e = -1;
            } else {
                this.f17299e = i11 + 1;
            }
            int i12 = this.f17299e;
            if (i12 == i10) {
                int i13 = i12 + 1;
                this.f17299e = i13;
                if (i13 > charSequence.length()) {
                    this.f17299e = -1;
                }
            } else {
                c cVar = this.f17298d;
                if (i10 < i11) {
                    charSequence.charAt(i10);
                    cVar.getClass();
                }
                if (i11 > i10) {
                    charSequence.charAt(i11 - 1);
                    cVar.getClass();
                }
                int i14 = this.f17300f;
                if (i14 == 1) {
                    i11 = charSequence.length();
                    this.f17299e = -1;
                    if (i11 > i10) {
                        charSequence.charAt(i11 - 1);
                        cVar.getClass();
                    }
                } else {
                    this.f17300f = i14 - 1;
                }
                str = charSequence.subSequence(i10, i11).toString();
            }
        }
        this.f17296b = str;
        if (this.f17295a == 3) {
            return false;
        }
        this.f17295a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f17295a = 2;
        String str = this.f17296b;
        this.f17296b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
