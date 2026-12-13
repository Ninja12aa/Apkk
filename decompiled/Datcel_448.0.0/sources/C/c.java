package C;

import B.k;
import B2.v;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public final d f480b;

    /* renamed from: c, reason: collision with root package name */
    public final int f481c;

    /* renamed from: d, reason: collision with root package name */
    public c f482d;

    /* renamed from: g, reason: collision with root package name */
    public k f485g;

    /* renamed from: a, reason: collision with root package name */
    public HashSet f479a = null;

    /* renamed from: e, reason: collision with root package name */
    public int f483e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f484f = -1;

    public c(d dVar, int i9) {
        this.f480b = dVar;
        this.f481c = i9;
    }

    public final void a(c cVar, int i9) {
        b(cVar, i9, -1, false);
    }

    public final boolean b(c cVar, int i9, int i10, boolean z8) {
        if (cVar == null) {
            h();
            return true;
        }
        if (!z8 && !g(cVar)) {
            return false;
        }
        this.f482d = cVar;
        if (cVar.f479a == null) {
            cVar.f479a = new HashSet();
        }
        this.f482d.f479a.add(this);
        if (i9 > 0) {
            this.f483e = i9;
        } else {
            this.f483e = 0;
        }
        this.f484f = i10;
        return true;
    }

    public final int c() {
        c cVar;
        if (this.f480b.f506V == 8) {
            return 0;
        }
        int i9 = this.f484f;
        return (i9 <= -1 || (cVar = this.f482d) == null || cVar.f480b.f506V != 8) ? this.f483e : i9;
    }

    public final c d() {
        int i9 = this.f481c;
        int d4 = B.j.d(i9);
        d dVar = this.f480b;
        switch (d4) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.f537z;
            case 2:
                return dVar.f486A;
            case 3:
                return dVar.f535x;
            case 4:
                return dVar.f536y;
            default:
                throw new AssertionError(v.q(i9));
        }
    }

    public final boolean e() {
        HashSet hashSet = this.f479a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f482d != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(c cVar) {
        if (cVar != null) {
            int i9 = this.f481c;
            d dVar = cVar.f480b;
            int i10 = cVar.f481c;
            if (i10 != i9) {
                switch (B.j.d(i9)) {
                    case 0:
                    case 5:
                    case 7:
                    case 8:
                        break;
                    case 1:
                    case 3:
                        boolean z8 = i10 == 2 || i10 == 4;
                        if (!(dVar instanceof h)) {
                            return z8;
                        }
                        if (z8 || i10 == 8) {
                        }
                        break;
                    case 2:
                    case 4:
                        boolean z9 = i10 == 3 || i10 == 5;
                        if (!(dVar instanceof h)) {
                            return z9;
                        }
                        if (z9 || i10 == 9) {
                        }
                        break;
                    case 6:
                        if (i10 == 6 || i10 == 8 || i10 == 9) {
                        }
                        break;
                    default:
                        throw new AssertionError(v.q(i9));
                }
            } else if (i9 != 6 || (dVar.f534w && this.f480b.f534w)) {
                return true;
            }
        }
        return false;
    }

    public final void h() {
        HashSet hashSet;
        c cVar = this.f482d;
        if (cVar != null && (hashSet = cVar.f479a) != null) {
            hashSet.remove(this);
        }
        this.f482d = null;
        this.f483e = 0;
        this.f484f = -1;
    }

    public final void i() {
        k kVar = this.f485g;
        if (kVar == null) {
            this.f485g = new k(1);
        } else {
            kVar.c();
        }
    }

    public final String toString() {
        return this.f480b.f507W + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + v.q(this.f481c);
    }
}
