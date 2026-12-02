package okio;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o0 implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final a f14208e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final String f14209f;

    /* renamed from: b, reason: collision with root package name */
    private final f f14210b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public static /* synthetic */ o0 d(a aVar, File file, boolean z6, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                z6 = false;
            }
            return aVar.a(file, z6);
        }

        public static /* synthetic */ o0 e(a aVar, String str, boolean z6, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                z6 = false;
            }
            return aVar.b(str, z6);
        }

        public static /* synthetic */ o0 f(a aVar, Path path, boolean z6, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                z6 = false;
            }
            return aVar.c(path, z6);
        }

        public final o0 a(File file, boolean z6) {
            s5.h.f(file, "<this>");
            String file2 = file.toString();
            s5.h.e(file2, "toString(...)");
            return b(file2, z6);
        }

        public final o0 b(String str, boolean z6) {
            s5.h.f(str, "<this>");
            return c6.e.k(str, z6);
        }

        public final o0 c(Path path, boolean z6) {
            s5.h.f(path, "<this>");
            return b(path.toString(), z6);
        }

        private a() {
        }
    }

    static {
        String str = File.separator;
        s5.h.e(str, "separator");
        f14209f = str;
    }

    public o0(f fVar) {
        s5.h.f(fVar, "bytes");
        this.f14210b = fVar;
    }

    public static /* synthetic */ o0 l(o0 o0Var, o0 o0Var2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return o0Var.k(o0Var2, z6);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o0 o0Var) {
        s5.h.f(o0Var, "other");
        return b().compareTo(o0Var.b());
    }

    public final f b() {
        return this.f14210b;
    }

    public final o0 c() {
        int o6;
        o6 = c6.e.o(this);
        if (o6 == -1) {
            return null;
        }
        return new o0(b().C(0, o6));
    }

    public final List d() {
        int o6;
        ArrayList arrayList = new ArrayList();
        o6 = c6.e.o(this);
        if (o6 == -1) {
            o6 = 0;
        } else if (o6 < b().z() && b().e(o6) == 92) {
            o6++;
        }
        int z6 = b().z();
        int i6 = o6;
        while (o6 < z6) {
            if (b().e(o6) == 47 || b().e(o6) == 92) {
                arrayList.add(b().C(i6, o6));
                i6 = o6 + 1;
            }
            o6++;
        }
        if (i6 < b().z()) {
            arrayList.add(b().C(i6, b().z()));
        }
        return arrayList;
    }

    public final String e() {
        return f().F();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof o0) && s5.h.a(((o0) obj).b(), b())) {
            return true;
        }
        return false;
    }

    public final f f() {
        int l6;
        l6 = c6.e.l(this);
        if (l6 != -1) {
            return f.D(b(), l6 + 1, 0, 2, null);
        }
        if (n() != null && b().z() == 2) {
            return f.f14178h;
        }
        return b();
    }

    public final o0 g() {
        f fVar;
        f fVar2;
        f fVar3;
        boolean n6;
        int l6;
        f fVar4;
        f fVar5;
        f b7 = b();
        fVar = c6.e.f5768d;
        if (!s5.h.a(b7, fVar)) {
            f b8 = b();
            fVar2 = c6.e.f5765a;
            if (!s5.h.a(b8, fVar2)) {
                f b9 = b();
                fVar3 = c6.e.f5766b;
                if (!s5.h.a(b9, fVar3)) {
                    n6 = c6.e.n(this);
                    if (!n6) {
                        l6 = c6.e.l(this);
                        if (l6 == 2 && n() != null) {
                            if (b().z() == 3) {
                                return null;
                            }
                            return new o0(f.D(b(), 0, 3, 1, null));
                        }
                        if (l6 == 1) {
                            f b10 = b();
                            fVar5 = c6.e.f5766b;
                            if (b10.A(fVar5)) {
                                return null;
                            }
                        }
                        if (l6 == -1 && n() != null) {
                            if (b().z() == 2) {
                                return null;
                            }
                            return new o0(f.D(b(), 0, 2, 1, null));
                        }
                        if (l6 == -1) {
                            fVar4 = c6.e.f5768d;
                            return new o0(fVar4);
                        }
                        if (l6 == 0) {
                            return new o0(f.D(b(), 0, 1, 1, null));
                        }
                        return new o0(f.D(b(), 0, l6, 1, null));
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
    
        r9 = c6.e.m(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o0 h(o0 o0Var) {
        f fVar;
        f fVar2;
        f m6;
        f fVar3;
        s5.h.f(o0Var, "other");
        if (s5.h.a(c(), o0Var.c())) {
            List d6 = d();
            List d7 = o0Var.d();
            int min = Math.min(d6.size(), d7.size());
            int i6 = 0;
            while (i6 < min && s5.h.a(d6.get(i6), d7.get(i6))) {
                i6++;
            }
            if (i6 == min && b().z() == o0Var.b().z()) {
                return a.e(f14208e, ".", false, 1, null);
            }
            List subList = d7.subList(i6, d7.size());
            fVar = c6.e.f5769e;
            if (subList.indexOf(fVar) == -1) {
                f b7 = o0Var.b();
                fVar2 = c6.e.f5768d;
                if (s5.h.a(b7, fVar2)) {
                    return this;
                }
                e eVar = new e();
                m6 = c6.e.m(o0Var);
                if (m6 == null && m6 == null) {
                    m6 = c6.e.s(f14209f);
                }
                int size = d7.size();
                for (int i7 = i6; i7 < size; i7++) {
                    fVar3 = c6.e.f5769e;
                    eVar.e0(fVar3);
                    eVar.e0(m6);
                }
                int size2 = d6.size();
                while (i6 < size2) {
                    eVar.e0((f) d6.get(i6));
                    eVar.e0(m6);
                    i6++;
                }
                return c6.e.q(eVar, false);
            }
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + o0Var).toString());
        }
        throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + o0Var).toString());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public final o0 i(String str) {
        s5.h.f(str, "child");
        return c6.e.j(this, c6.e.q(new e().H(str), false), false);
    }

    public final boolean isAbsolute() {
        int o6;
        o6 = c6.e.o(this);
        if (o6 != -1) {
            return true;
        }
        return false;
    }

    public final o0 j(o0 o0Var) {
        s5.h.f(o0Var, "child");
        return c6.e.j(this, o0Var, false);
    }

    public final o0 k(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "child");
        return c6.e.j(this, o0Var, z6);
    }

    public final Path m() {
        Path path = Paths.get(toString(), new String[0]);
        s5.h.e(path, "get(...)");
        return path;
    }

    public final Character n() {
        f fVar;
        f b7 = b();
        fVar = c6.e.f5765a;
        if (f.m(b7, fVar, 0, 2, null) != -1 || b().z() < 2 || b().e(1) != 58) {
            return null;
        }
        char e6 = (char) b().e(0);
        if (('a' > e6 || e6 >= '{') && ('A' > e6 || e6 >= '[')) {
            return null;
        }
        return Character.valueOf(e6);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return b().F();
    }
}
