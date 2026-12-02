package j$.util.stream;

import java.util.EnumMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class z6 {
    public static final z6 DISTINCT;
    public static final z6 ORDERED;
    public static final z6 SHORT_CIRCUIT;
    public static final z6 SIZED;
    public static final z6 SORTED;

    /* renamed from: f, reason: collision with root package name */
    public static final int f12905f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f12906g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f12907h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f12908i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f12909j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f12910k;

    /* renamed from: l, reason: collision with root package name */
    public static final int f12911l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f12912m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f12913n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f12914o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f12915p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f12916q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f12917r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f12918s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f12919t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f12920u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ z6[] f12921v;

    /* renamed from: a, reason: collision with root package name */
    public final Map f12922a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12923b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12924c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12925d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12926e;

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) f12921v.clone();
    }

    static {
        y6 y6Var = y6.SPLITERATOR;
        j$.time.format.r n6 = n(y6Var);
        y6 y6Var2 = y6.STREAM;
        n6.b(y6Var2);
        y6 y6Var3 = y6.OP;
        ((EnumMap) n6.f12246a).put((EnumMap) y6Var3, (y6) 3);
        z6 z6Var = new z6("DISTINCT", 0, 0, n6);
        DISTINCT = z6Var;
        j$.time.format.r n7 = n(y6Var);
        n7.b(y6Var2);
        ((EnumMap) n7.f12246a).put((EnumMap) y6Var3, (y6) 3);
        z6 z6Var2 = new z6("SORTED", 1, 1, n7);
        SORTED = z6Var2;
        j$.time.format.r n8 = n(y6Var);
        n8.b(y6Var2);
        ((EnumMap) n8.f12246a).put((EnumMap) y6Var3, (y6) 3);
        y6 y6Var4 = y6.TERMINAL_OP;
        ((EnumMap) n8.f12246a).put((EnumMap) y6Var4, (y6) 2);
        y6 y6Var5 = y6.UPSTREAM_TERMINAL_OP;
        ((EnumMap) n8.f12246a).put((EnumMap) y6Var5, (y6) 2);
        z6 z6Var3 = new z6("ORDERED", 2, 2, n8);
        ORDERED = z6Var3;
        j$.time.format.r n9 = n(y6Var);
        n9.b(y6Var2);
        ((EnumMap) n9.f12246a).put((EnumMap) y6Var3, (y6) 2);
        z6 z6Var4 = new z6("SIZED", 3, 3, n9);
        SIZED = z6Var4;
        j$.time.format.r n10 = n(y6Var3);
        n10.b(y6Var4);
        int i6 = 0;
        z6 z6Var5 = new z6("SHORT_CIRCUIT", 4, 12, n10);
        SHORT_CIRCUIT = z6Var5;
        f12921v = new z6[]{z6Var, z6Var2, z6Var3, z6Var4, z6Var5};
        f12905f = i(y6Var);
        f12906g = i(y6Var2);
        f12907h = i(y6Var3);
        i(y6Var4);
        i(y6Var5);
        for (z6 z6Var6 : values()) {
            i6 |= z6Var6.f12926e;
        }
        f12908i = i6;
        int i7 = f12906g;
        f12909j = i7;
        int i8 = i7 << 1;
        f12910k = i8;
        f12911l = i7 | i8;
        z6 z6Var7 = DISTINCT;
        f12912m = z6Var7.f12924c;
        f12913n = z6Var7.f12925d;
        z6 z6Var8 = SORTED;
        f12914o = z6Var8.f12924c;
        f12915p = z6Var8.f12925d;
        z6 z6Var9 = ORDERED;
        f12916q = z6Var9.f12924c;
        f12917r = z6Var9.f12925d;
        z6 z6Var10 = SIZED;
        f12918s = z6Var10.f12924c;
        f12919t = z6Var10.f12925d;
        f12920u = SHORT_CIRCUIT.f12924c;
    }

    public static j$.time.format.r n(y6 y6Var) {
        j$.time.format.r rVar = new j$.time.format.r(1, new EnumMap(y6.class));
        rVar.b(y6Var);
        return rVar;
    }

    public z6(String str, int i6, int i7, j$.time.format.r rVar) {
        for (y6 y6Var : y6.values()) {
            j$.util.c.x(rVar.f12246a, y6Var, 0);
        }
        this.f12922a = rVar.f12246a;
        int i8 = i7 * 2;
        this.f12923b = i8;
        this.f12924c = 1 << i8;
        this.f12925d = 2 << i8;
        this.f12926e = 3 << i8;
    }

    public final boolean k(int i6) {
        return (i6 & this.f12926e) == this.f12924c;
    }

    public static int i(y6 y6Var) {
        int i6 = 0;
        for (z6 z6Var : values()) {
            i6 |= ((Integer) z6Var.f12922a.get(y6Var)).intValue() << z6Var.f12923b;
        }
        return i6;
    }

    public static int h(int i6, int i7) {
        int i8;
        if (i6 == 0) {
            i8 = f12908i;
        } else {
            i8 = ~(((f12909j & i6) << 1) | i6 | ((f12910k & i6) >> 1));
        }
        return i6 | (i7 & i8);
    }

    public static int j(j$.util.i1 i1Var) {
        int characteristics = i1Var.characteristics();
        int i6 = characteristics & 4;
        int i7 = f12905f;
        return (i6 == 0 || i1Var.getComparator() == null) ? characteristics & i7 : characteristics & i7 & (-5);
    }
}
