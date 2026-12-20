package r1;

import android.graphics.Paint;
import java.util.List;
import m1.t;

/* loaded from: classes.dex */
public class r implements r1.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33286a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.b f33287b;

    /* renamed from: c, reason: collision with root package name */
    private final List f33288c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.a f33289d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.d f33290e;

    /* renamed from: f, reason: collision with root package name */
    private final q1.b f33291f;

    /* renamed from: g, reason: collision with root package name */
    private final b f33292g;

    /* renamed from: h, reason: collision with root package name */
    private final c f33293h;

    /* renamed from: i, reason: collision with root package name */
    private final float f33294i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f33295j;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33296a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f33297b;

        static {
            int[] iArr = new int[c.values().length];
            f33297b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33297b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33297b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f33296a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33296a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33296a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap b() {
            int i10 = a.f33296a[ordinal()];
            return i10 != 1 ? i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join b() {
            int i10 = a.f33297b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public r(String str, q1.b bVar, List list, q1.a aVar, q1.d dVar, q1.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f33286a = str;
        this.f33287b = bVar;
        this.f33288c = list;
        this.f33289d = aVar;
        this.f33290e = dVar;
        this.f33291f = bVar2;
        this.f33292g = bVar3;
        this.f33293h = cVar;
        this.f33294i = f10;
        this.f33295j = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new t(oVar, bVar, this);
    }

    public b b() {
        return this.f33292g;
    }

    public q1.a c() {
        return this.f33289d;
    }

    public q1.b d() {
        return this.f33287b;
    }

    public c e() {
        return this.f33293h;
    }

    public List f() {
        return this.f33288c;
    }

    public float g() {
        return this.f33294i;
    }

    public String h() {
        return this.f33286a;
    }

    public q1.d i() {
        return this.f33290e;
    }

    public q1.b j() {
        return this.f33291f;
    }

    public boolean k() {
        return this.f33295j;
    }
}
