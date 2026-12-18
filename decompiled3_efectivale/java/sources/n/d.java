package n;

import androidx.constraintlayout.core.f;
import androidx.constraintlayout.core.widgets.analyzer.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    private int f13749b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13750c;

    /* renamed from: d, reason: collision with root package name */
    public final e f13751d;

    /* renamed from: e, reason: collision with root package name */
    public final b f13752e;

    /* renamed from: f, reason: collision with root package name */
    public d f13753f;

    /* renamed from: i, reason: collision with root package name */
    androidx.constraintlayout.core.f f13756i;

    /* renamed from: a, reason: collision with root package name */
    private HashSet f13748a = null;

    /* renamed from: g, reason: collision with root package name */
    public int f13754g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f13755h = Integer.MIN_VALUE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13757a;

        static {
            int[] iArr = new int[b.values().length];
            f13757a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13757a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13757a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13757a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13757a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13757a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13757a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13757a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13757a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        this.f13751d = eVar;
        this.f13752e = bVar;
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
        this.f13753f = dVar;
        if (dVar.f13748a == null) {
            dVar.f13748a = new HashSet();
        }
        HashSet hashSet = this.f13753f.f13748a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f13754g = i6;
        this.f13755h = i7;
        return true;
    }

    public void c(int i6, ArrayList arrayList, m mVar) {
        HashSet hashSet = this.f13748a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.g.a(((d) it.next()).f13751d, i6, arrayList, mVar);
            }
        }
    }

    public HashSet d() {
        return this.f13748a;
    }

    public int e() {
        if (!this.f13750c) {
            return 0;
        }
        return this.f13749b;
    }

    public int f() {
        d dVar;
        if (this.f13751d.V() == 8) {
            return 0;
        }
        if (this.f13755h != Integer.MIN_VALUE && (dVar = this.f13753f) != null && dVar.f13751d.V() == 8) {
            return this.f13755h;
        }
        return this.f13754g;
    }

    public final d g() {
        switch (a.f13757a[this.f13752e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f13751d.Q;
            case 3:
                return this.f13751d.O;
            case 4:
                return this.f13751d.R;
            case 5:
                return this.f13751d.P;
            default:
                throw new AssertionError(this.f13752e.name());
        }
    }

    public e h() {
        return this.f13751d;
    }

    public androidx.constraintlayout.core.f i() {
        return this.f13756i;
    }

    public d j() {
        return this.f13753f;
    }

    public b k() {
        return this.f13752e;
    }

    public boolean l() {
        HashSet hashSet = this.f13748a;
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
        HashSet hashSet = this.f13748a;
        if (hashSet == null || hashSet.size() <= 0) {
            return false;
        }
        return true;
    }

    public boolean n() {
        return this.f13750c;
    }

    public boolean o() {
        if (this.f13753f != null) {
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
        b bVar = this.f13752e;
        if (k6 == bVar) {
            if (bVar == b.BASELINE && (!dVar.h().Z() || !h().Z())) {
                return false;
            }
            return true;
        }
        switch (a.f13757a[bVar.ordinal()]) {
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
                throw new AssertionError(this.f13752e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        d dVar = this.f13753f;
        if (dVar != null && (hashSet = dVar.f13748a) != null) {
            hashSet.remove(this);
            if (this.f13753f.f13748a.size() == 0) {
                this.f13753f.f13748a = null;
            }
        }
        this.f13748a = null;
        this.f13753f = null;
        this.f13754g = 0;
        this.f13755h = Integer.MIN_VALUE;
        this.f13750c = false;
        this.f13749b = 0;
    }

    public void r() {
        this.f13750c = false;
        this.f13749b = 0;
    }

    public void s(androidx.constraintlayout.core.b bVar) {
        androidx.constraintlayout.core.f fVar = this.f13756i;
        if (fVar == null) {
            this.f13756i = new androidx.constraintlayout.core.f(f.a.UNRESTRICTED, null);
        } else {
            fVar.e();
        }
    }

    public void t(int i6) {
        this.f13749b = i6;
        this.f13750c = true;
    }

    public String toString() {
        return this.f13751d.t() + ":" + this.f13752e.toString();
    }

    public void u(int i6) {
        if (o()) {
            this.f13755h = i6;
        }
    }
}
