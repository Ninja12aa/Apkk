package n;

import androidx.constraintlayout.core.f;
import androidx.constraintlayout.core.widgets.analyzer.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    private int f13752b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13753c;

    /* renamed from: d, reason: collision with root package name */
    public final e f13754d;

    /* renamed from: e, reason: collision with root package name */
    public final b f13755e;

    /* renamed from: f, reason: collision with root package name */
    public d f13756f;

    /* renamed from: i, reason: collision with root package name */
    androidx.constraintlayout.core.f f13759i;

    /* renamed from: a, reason: collision with root package name */
    private HashSet f13751a = null;

    /* renamed from: g, reason: collision with root package name */
    public int f13757g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f13758h = Integer.MIN_VALUE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13760a;

        static {
            int[] iArr = new int[b.values().length];
            f13760a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13760a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13760a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13760a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13760a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13760a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13760a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13760a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13760a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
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
        this.f13754d = eVar;
        this.f13755e = bVar;
    }

    public boolean a(d dVar, int i6) {
        return b(dVar, i6, Integer.MIN_VALUE, false);
    }

    public boolean b(d dVar, int i6, int i7, boolean z6) {
        if (dVar == null) {
            q();
            return true;
        }
        if (!z6 && !p(dVar)) {
            return false;
        }
        this.f13756f = dVar;
        if (dVar.f13751a == null) {
            dVar.f13751a = new HashSet();
        }
        HashSet hashSet = this.f13756f.f13751a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f13757g = i6;
        this.f13758h = i7;
        return true;
    }

    public void c(int i6, ArrayList arrayList, m mVar) {
        HashSet hashSet = this.f13751a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.g.a(((d) it.next()).f13754d, i6, arrayList, mVar);
            }
        }
    }

    public HashSet d() {
        return this.f13751a;
    }

    public int e() {
        if (!this.f13753c) {
            return 0;
        }
        return this.f13752b;
    }

    public int f() {
        d dVar;
        if (this.f13754d.V() == 8) {
            return 0;
        }
        if (this.f13758h != Integer.MIN_VALUE && (dVar = this.f13756f) != null && dVar.f13754d.V() == 8) {
            return this.f13758h;
        }
        return this.f13757g;
    }

    public final d g() {
        switch (a.f13760a[this.f13755e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f13754d.Q;
            case 3:
                return this.f13754d.O;
            case 4:
                return this.f13754d.R;
            case 5:
                return this.f13754d.P;
            default:
                throw new AssertionError(this.f13755e.name());
        }
    }

    public e h() {
        return this.f13754d;
    }

    public androidx.constraintlayout.core.f i() {
        return this.f13759i;
    }

    public d j() {
        return this.f13756f;
    }

    public b k() {
        return this.f13755e;
    }

    public boolean l() {
        HashSet hashSet = this.f13751a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet hashSet = this.f13751a;
        if (hashSet == null || hashSet.size() <= 0) {
            return false;
        }
        return true;
    }

    public boolean n() {
        return this.f13753c;
    }

    public boolean o() {
        if (this.f13756f != null) {
            return true;
        }
        return false;
    }

    public boolean p(d dVar) {
        boolean z6;
        boolean z7;
        if (dVar == null) {
            return false;
        }
        b k6 = dVar.k();
        b bVar = this.f13755e;
        if (k6 == bVar) {
            if (bVar == b.BASELINE && (!dVar.h().Z() || !h().Z())) {
                return false;
            }
            return true;
        }
        switch (a.f13760a[bVar.ordinal()]) {
            case 1:
                if (k6 == b.BASELINE || k6 == b.CENTER_X || k6 == b.CENTER_Y) {
                    return false;
                }
                return true;
            case 2:
            case 3:
                if (k6 != b.LEFT && k6 != b.RIGHT) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (dVar.h() instanceof h) {
                    if (!z6 && k6 != b.CENTER_X) {
                        return false;
                    }
                    return true;
                }
                return z6;
            case 4:
            case 5:
                if (k6 != b.TOP && k6 != b.BOTTOM) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (dVar.h() instanceof h) {
                    if (!z7 && k6 != b.CENTER_Y) {
                        return false;
                    }
                    return true;
                }
                return z7;
            case 6:
                if (k6 == b.LEFT || k6 == b.RIGHT) {
                    return false;
                }
                return true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f13755e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        d dVar = this.f13756f;
        if (dVar != null && (hashSet = dVar.f13751a) != null) {
            hashSet.remove(this);
            if (this.f13756f.f13751a.size() == 0) {
                this.f13756f.f13751a = null;
            }
        }
        this.f13751a = null;
        this.f13756f = null;
        this.f13757g = 0;
        this.f13758h = Integer.MIN_VALUE;
        this.f13753c = false;
        this.f13752b = 0;
    }

    public void r() {
        this.f13753c = false;
        this.f13752b = 0;
    }

    public void s(androidx.constraintlayout.core.b bVar) {
        androidx.constraintlayout.core.f fVar = this.f13759i;
        if (fVar == null) {
            this.f13759i = new androidx.constraintlayout.core.f(f.a.UNRESTRICTED, null);
        } else {
            fVar.e();
        }
    }

    public void t(int i6) {
        this.f13752b = i6;
        this.f13753c = true;
    }

    public String toString() {
        return this.f13754d.t() + ":" + this.f13755e.toString();
    }

    public void u(int i6) {
        if (o()) {
            this.f13758h = i6;
        }
    }
}
