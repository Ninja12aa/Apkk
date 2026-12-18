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
    public static final int f12902f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f12903g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f12904h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f12905i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f12906j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f12907k;

    /* renamed from: l, reason: collision with root package name */
    public static final int f12908l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f12909m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f12910n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f12911o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f12912p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f12913q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f12914r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f12915s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f12916t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f12917u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ z6[] f12918v;

    /* renamed from: a, reason: collision with root package name */
    public final Map f12919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12920b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12921c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12922d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12923e;

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) f12918v.clone();
    }

    static {
        y6 y6Var = y6.SPLITERATOR;
        j$.time.format.r n6 = n(y6Var);
        y6 y6Var2 = y6.STREAM;
        n6.b(y6Var2);
        y6 y6Var3 = y6.OP;
        ((EnumMap) n6.f12243a).put((EnumMap) y6Var3, (y6) 3);
        z6 z6Var = new z6("DISTINCT", 0, 0, n6);
        DISTINCT = z6Var;
        j$.time.format.r n7 = n(y6Var);
        n7.b(y6Var2);
        ((EnumMap) n7.f12243a).put((EnumMap) y6Var3, (y6) 3);
        z6 z6Var2 = new z6("SORTED", 1, 1, n7);
        SORTED = z6Var2;
        j$.time.format.r n8 = n(y6Var);
        n8.b(y6Var2);
        ((EnumMap) n8.f12243a).put((EnumMap) y6Var3, (y6) 3);
        y6 y6Var4 = y6.TERMINAL_OP;
        ((EnumMap) n8.f12243a).put((EnumMap) y6Var4, (y6) 2);
        y6 y6Var5 = y6.UPSTREAM_TERMINAL_OP;
        ((EnumMap) n8.f12243a).put((EnumMap) y6Var5, (y6) 2);
        z6 z6Var3 = new z6("ORDERED", 2, 2, n8);
        ORDERED = z6Var3;
        j$.time.format.r n9 = n(y6Var);
        n9.b(y6Var2);
        ((EnumMap) n9.f12243a).put((EnumMap) y6Var3, (y6) 2);
        z6 z6Var4 = new z6("SIZED", 3, 3, n9);
        SIZED = z6Var4;
        j$.time.format.r n10 = n(y6Var3);
        n10.b(y6Var4);
        int i6 = 0;
        z6 z6Var5 = new z6("SHORT_CIRCUIT", 4, 12, n10);
        SHORT_CIRCUIT = z6Var5;
        f12918v = new z6[]{z6Var, z6Var2, z6Var3, z6Var4, z6Var5};
        f12902f = i(y6Var);
        f12903g = i(y6Var2);
        f12904h = i(y6Var3);
        i(y6Var4);
        i(y6Var5);
        for (z6 z6Var6 : values()) {
            i6 |= z6Var6.f12923e;
        }
        f12905i = i6;
        int i7 = f12903g;
        f12906j = i7;
        int i8 = i7 << 1;
        f12907k = i8;
        f12908l = i7 | i8;
        z6 z6Var7 = DISTINCT;
        f12909m = z6Var7.f12921c;
        f12910n = z6Var7.f12922d;
        z6 z6Var8 = SORTED;
        f12911o = z6Var8.f12921c;
        f12912p = z6Var8.f12922d;
        z6 z6Var9 = ORDERED;
        f12913q = z6Var9.f12921c;
        f12914r = z6Var9.f12922d;
        z6 z6Var10 = SIZED;
        f12915s = z6Var10.f12921c;
        f12916t = z6Var10.f12922d;
        f12917u = SHORT_CIRCUIT.f12921c;
    }

    public static j$.time.format.r n(y6 y6Var) {
        j$.time.format.r rVar = new j$.time.format.r(1, new EnumMap(y6.class));
        rVar.b(y6Var);
        return rVar;
    }

    public z6(String str, int i6, int i7, j$.time.format.r rVar) {
        for (y6 y6Var : y6.values()) {
            j$.util.c.x(rVar.f12243a, y6Var, 0);
        }
        this.f12919a = rVar.f12243a;
        int i8 = i7 * 2;
        this.f12920b = i8;
        this.f12921c = 1 << i8;
        this.f12922d = 2 << i8;
        this.f12923e = 3 << i8;
    }

    public final boolean k(int i6) {
        return (i6 & this.f12923e) == this.f12921c;
    }

    public static int i(y6 y6Var) {
        int i6 = 0;
        for (z6 z6Var : values()) {
            i6 |= ((Integer) z6Var.f12919a.get(y6Var)).intValue() << z6Var.f12920b;
        }
        return i6;
    }

    public static int h(int i6, int i7) {
        int i8;
        if (i6 == 0) {
            i8 = f12905i;
        } else {
            i8 = ~(((f12906j & i6) << 1) | i6 | ((f12907k & i6) >> 1));
        }
        return i6 | (i7 & i8);
    }

    public static int j(j$.util.i1 i1Var) {
        int characteristics = i1Var.characteristics();
        int i6 = characteristics & 4;
        int i7 = f12902f;
        return (i6 == 0 || i1Var.getComparator() == null) ? characteristics & i7 : characteristics & i7 & (-5);
    }
}
