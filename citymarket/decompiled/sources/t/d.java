package t;

import java.util.HashSet;
import java.util.Iterator;
import s.i;

/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public final e f34123b;

    /* renamed from: c, reason: collision with root package name */
    public final b f34124c;

    /* renamed from: d, reason: collision with root package name */
    public d f34125d;

    /* renamed from: g, reason: collision with root package name */
    s.i f34128g;

    /* renamed from: a, reason: collision with root package name */
    private HashSet f34122a = null;

    /* renamed from: e, reason: collision with root package name */
    public int f34126e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f34127f = -1;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34129a;

        static {
            int[] iArr = new int[b.values().length];
            f34129a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34129a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34129a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34129a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34129a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34129a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34129a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34129a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34129a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f34123b = eVar;
        this.f34124c = bVar;
    }

    public boolean a(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            k();
            return true;
        }
        if (!z10 && !j(dVar)) {
            return false;
        }
        this.f34125d = dVar;
        if (dVar.f34122a == null) {
            dVar.f34122a = new HashSet();
        }
        this.f34125d.f34122a.add(this);
        if (i10 > 0) {
            this.f34126e = i10;
        } else {
            this.f34126e = 0;
        }
        this.f34127f = i11;
        return true;
    }

    public int b() {
        d dVar;
        if (this.f34123b.M() == 8) {
            return 0;
        }
        return (this.f34127f <= -1 || (dVar = this.f34125d) == null || dVar.f34123b.M() != 8) ? this.f34126e : this.f34127f;
    }

    public final d c() {
        switch (a.f34129a[this.f34124c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f34123b.D;
            case 3:
                return this.f34123b.B;
            case 4:
                return this.f34123b.E;
            case 5:
                return this.f34123b.C;
            default:
                throw new AssertionError(this.f34124c.name());
        }
    }

    public e d() {
        return this.f34123b;
    }

    public s.i e() {
        return this.f34128g;
    }

    public d f() {
        return this.f34125d;
    }

    public b g() {
        return this.f34124c;
    }

    public boolean h() {
        HashSet hashSet = this.f34122a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).c().i()) {
                return true;
            }
        }
        return false;
    }

    public boolean i() {
        return this.f34125d != null;
    }

    public boolean j(d dVar) {
        if (dVar == null) {
            return false;
        }
        b g10 = dVar.g();
        b bVar = this.f34124c;
        if (g10 == bVar) {
            return bVar != b.BASELINE || (dVar.d().Q() && d().Q());
        }
        switch (a.f34129a[bVar.ordinal()]) {
            case 1:
                return (g10 == b.BASELINE || g10 == b.CENTER_X || g10 == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = g10 == b.LEFT || g10 == b.RIGHT;
                if (dVar.d() instanceof g) {
                    return z10 || g10 == b.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = g10 == b.TOP || g10 == b.BOTTOM;
                if (dVar.d() instanceof g) {
                    return z11 || g10 == b.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f34124c.name());
        }
    }

    public void k() {
        HashSet hashSet;
        d dVar = this.f34125d;
        if (dVar != null && (hashSet = dVar.f34122a) != null) {
            hashSet.remove(this);
        }
        this.f34125d = null;
        this.f34126e = 0;
        this.f34127f = -1;
    }

    public void l(s.c cVar) {
        s.i iVar = this.f34128g;
        if (iVar == null) {
            this.f34128g = new s.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public String toString() {
        return this.f34123b.p() + ":" + this.f34124c.toString();
    }
}
