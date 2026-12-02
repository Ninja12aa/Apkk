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
/* renamed from: j$.util.stream.u3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC1324u3 {
    public static final EnumC1324u3 DISTINCT;
    public static final EnumC1324u3 ORDERED;
    public static final EnumC1324u3 SHORT_CIRCUIT;
    public static final EnumC1324u3 SIZED;
    public static final EnumC1324u3 SORTED;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11282f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f11283g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f11284h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f11285i;
    public static final int j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f11286k;

    /* renamed from: l, reason: collision with root package name */
    public static final int f11287l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f11288m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f11289n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f11290o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f11291p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f11292q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f11293r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f11294s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f11295t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f11296u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ EnumC1324u3[] f11297v;

    /* renamed from: a, reason: collision with root package name */
    public final Map f11298a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11299b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11300c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11301d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11302e;

    public static EnumC1324u3 valueOf(String str) {
        return (EnumC1324u3) Enum.valueOf(EnumC1324u3.class, str);
    }

    public static EnumC1324u3[] values() {
        return (EnumC1324u3[]) f11297v.clone();
    }

    static {
        EnumC1319t3 enumC1319t3 = EnumC1319t3.SPLITERATOR;
        C1314s3 P6 = P(enumC1319t3);
        EnumC1319t3 enumC1319t32 = EnumC1319t3.STREAM;
        P6.a(enumC1319t32);
        EnumC1319t3 enumC1319t33 = EnumC1319t3.OP;
        ((EnumMap) P6.f11266a).put((EnumMap) enumC1319t33, (EnumC1319t3) 3);
        EnumC1324u3 enumC1324u3 = new EnumC1324u3("DISTINCT", 0, 0, P6);
        DISTINCT = enumC1324u3;
        C1314s3 P7 = P(enumC1319t3);
        P7.a(enumC1319t32);
        ((EnumMap) P7.f11266a).put((EnumMap) enumC1319t33, (EnumC1319t3) 3);
        EnumC1324u3 enumC1324u32 = new EnumC1324u3("SORTED", 1, 1, P7);
        SORTED = enumC1324u32;
        C1314s3 P8 = P(enumC1319t3);
        P8.a(enumC1319t32);
        ((EnumMap) P8.f11266a).put((EnumMap) enumC1319t33, (EnumC1319t3) 3);
        EnumC1319t3 enumC1319t34 = EnumC1319t3.TERMINAL_OP;
        ((EnumMap) P8.f11266a).put((EnumMap) enumC1319t34, (EnumC1319t3) 2);
        EnumC1319t3 enumC1319t35 = EnumC1319t3.UPSTREAM_TERMINAL_OP;
        ((EnumMap) P8.f11266a).put((EnumMap) enumC1319t35, (EnumC1319t3) 2);
        EnumC1324u3 enumC1324u33 = new EnumC1324u3("ORDERED", 2, 2, P8);
        ORDERED = enumC1324u33;
        C1314s3 P9 = P(enumC1319t3);
        P9.a(enumC1319t32);
        ((EnumMap) P9.f11266a).put((EnumMap) enumC1319t33, (EnumC1319t3) 2);
        EnumC1324u3 enumC1324u34 = new EnumC1324u3("SIZED", 3, 3, P9);
        SIZED = enumC1324u34;
        C1314s3 P10 = P(enumC1319t33);
        P10.a(enumC1319t34);
        EnumC1324u3 enumC1324u35 = new EnumC1324u3("SHORT_CIRCUIT", 4, 12, P10);
        SHORT_CIRCUIT = enumC1324u35;
        f11297v = new EnumC1324u3[]{enumC1324u3, enumC1324u32, enumC1324u33, enumC1324u34, enumC1324u35};
        f11282f = A(enumC1319t3);
        f11283g = A(enumC1319t32);
        f11284h = A(enumC1319t33);
        A(enumC1319t34);
        A(enumC1319t35);
        int i6 = 0;
        for (EnumC1324u3 enumC1324u36 : values()) {
            i6 |= enumC1324u36.f11302e;
        }
        f11285i = i6;
        int i7 = f11283g;
        j = i7;
        int i8 = i7 << 1;
        f11286k = i8;
        f11287l = i7 | i8;
        EnumC1324u3 enumC1324u37 = DISTINCT;
        f11288m = enumC1324u37.f11300c;
        f11289n = enumC1324u37.f11301d;
        EnumC1324u3 enumC1324u38 = SORTED;
        f11290o = enumC1324u38.f11300c;
        f11291p = enumC1324u38.f11301d;
        EnumC1324u3 enumC1324u39 = ORDERED;
        f11292q = enumC1324u39.f11300c;
        f11293r = enumC1324u39.f11301d;
        EnumC1324u3 enumC1324u310 = SIZED;
        f11294s = enumC1324u310.f11300c;
        f11295t = enumC1324u310.f11301d;
        f11296u = SHORT_CIRCUIT.f11300c;
    }

    public static C1314s3 P(EnumC1319t3 enumC1319t3) {
        C1314s3 c1314s3 = new C1314s3(new EnumMap(EnumC1319t3.class));
        c1314s3.a(enumC1319t3);
        return c1314s3;
    }

    public EnumC1324u3(String str, int i6, int i7, C1314s3 c1314s3) {
        for (EnumC1319t3 enumC1319t3 : EnumC1319t3.values()) {
            c1314s3.f11266a.putIfAbsent(enumC1319t3, 0);
        }
        this.f11298a = c1314s3.f11266a;
        int i8 = i7 * 2;
        this.f11299b = i8;
        this.f11300c = 1 << i8;
        this.f11301d = 2 << i8;
        this.f11302e = 3 << i8;
    }

    public final boolean I(int i6) {
        return (i6 & this.f11302e) == this.f11300c;
    }

    public static int A(EnumC1319t3 enumC1319t3) {
        int i6 = 0;
        for (EnumC1324u3 enumC1324u3 : values()) {
            i6 |= ((Integer) enumC1324u3.f11298a.get(enumC1319t3)).intValue() << enumC1324u3.f11299b;
        }
        return i6;
    }

    public static int s(int i6, int i7) {
        int i8;
        if (i6 == 0) {
            i8 = f11285i;
        } else {
            i8 = ~(((j & i6) << 1) | i6 | ((f11286k & i6) >> 1));
        }
        return i6 | (i7 & i8);
    }

    public static int F(j$.util.E e5) {
        int characteristics = e5.characteristics();
        int i6 = characteristics & 4;
        int i7 = f11282f;
        return (i6 == 0 || e5.getComparator() == null) ? characteristics & i7 : characteristics & i7 & (-5);
    }
}
