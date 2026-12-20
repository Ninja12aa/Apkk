package y3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class w1 implements u3.x {

    /* renamed from: b, reason: collision with root package name */
    public static final a f36359b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final String f36360c = "gx-image://";

    /* renamed from: a, reason: collision with root package name */
    private final u3.d f36361a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final String a() {
            return w1.f36360c;
        }

        public final String b(String str) {
            String x10;
            aa.k.f(str, "imageUrl");
            x10 = ha.q.x(str, a(), "", false, 4, null);
            return x10;
        }
    }

    static final class b extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f36362b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f36362b = str;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer j(String str) {
            aa.k.f(str, "it");
            return Integer.valueOf(u3.g0.f34471p.f(str, this.f36362b));
        }
    }

    static final class c extends t9.k implements z9.p {

        /* renamed from: c, reason: collision with root package name */
        Object f36363c;

        /* renamed from: d, reason: collision with root package name */
        int f36364d;

        /* renamed from: e, reason: collision with root package name */
        int f36365e;

        /* renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f36366f;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f36368h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, r9.d dVar) {
            super(2, dVar);
            this.f36368h = str;
        }

        @Override // t9.a
        public final r9.d a(Object obj, r9.d dVar) {
            c cVar = w1.this.new c(this.f36368h, dVar);
            cVar.f36366f = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[RETURN] */
        @Override // t9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object f(Object obj) {
            Object c10;
            ga.f fVar;
            int X;
            String x10;
            String str;
            String substring;
            c10 = s9.d.c();
            int i10 = this.f36365e;
            if (i10 == 0) {
                n9.o.b(obj);
                fVar = (ga.f) this.f36366f;
                String o10 = w1.this.o(this.f36368h);
                if (o10 != null && (X = ha.r.X(o10, ".", 0, false, 6, null)) > 0) {
                    x10 = ha.q.x(o10, ".", "_", false, 4, null);
                    String lowerCase = x10.toLowerCase(Locale.ROOT);
                    aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    this.f36366f = fVar;
                    this.f36363c = o10;
                    this.f36364d = X;
                    this.f36365e = 1;
                    if (fVar.a(lowerCase, this) == c10) {
                        return c10;
                    }
                    str = o10;
                    substring = str.substring(0, X);
                    aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    this.f36366f = null;
                    this.f36363c = null;
                    this.f36365e = 2;
                    if (fVar.a(substring, this) == c10) {
                    }
                }
            } else if (i10 == 1) {
                X = this.f36364d;
                str = (String) this.f36363c;
                fVar = (ga.f) this.f36366f;
                n9.o.b(obj);
                substring = str.substring(0, X);
                aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                this.f36366f = null;
                this.f36363c = null;
                this.f36365e = 2;
                if (fVar.a(substring, this) == c10) {
                    return c10;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n9.o.b(obj);
            }
            return n9.u.f31761a;
        }

        @Override // z9.p
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object n(ga.f fVar, r9.d dVar) {
            return ((c) a(fVar, dVar)).f(n9.u.f31761a);
        }
    }

    public w1(u3.d dVar) {
        aa.k.f(dVar, "application");
        this.f36361a = dVar;
    }

    private final Drawable m(Context context, String str, int i10) {
        Drawable drawable;
        int b10 = y4.b.b(context, str, i10);
        if (b10 == 0 || (drawable = androidx.core.content.a.getDrawable(context, b10)) == null) {
            return null;
        }
        if (y4.b.e(str)) {
            drawable.setAutoMirrored(true);
        }
        return drawable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = ha.r.T(r7, new char[]{'.', org.apache.commons.codec.language.Soundex.SILENT_MARKER}, 0, false, 6, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String n(String str) {
        int T;
        String o10 = o(str);
        if (o10 == null || T < 0) {
            return null;
        }
        String substring = o10.substring(0, T);
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        r0 = ha.r.Z(r12, new char[]{org.apache.commons.io.IOUtils.DIR_SEPARATOR_WINDOWS, '/'}, 0, false, 6, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o(String str) {
        boolean G;
        int Z;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (!ha.q.B(lowerCase, "http://", false, 2, null) && !ha.q.B(lowerCase, "https://", false, 2, null)) {
            G = ha.r.G(lowerCase, "resources", false, 2, null);
            if (G && Z > 0) {
                String substring = str.substring(Z + 1);
                aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
                return substring;
            }
        }
        return null;
    }

    private final ga.d p(String str) {
        ga.d b10;
        b10 = ga.h.b(new c(str, null));
        return b10;
    }

    @Override // u3.x
    public int a(String str) {
        String o10;
        aa.k.f(str, "imageUri");
        if (ha.q.B(str, f36360c, false, 2, null)) {
            return f(f36359b.b(str), "drawable");
        }
        int i10 = i(str, "drawable");
        if (i10 <= 0 || (o10 = o(str)) == null) {
            return i10;
        }
        int W = ha.r.W(o10, '.', 0, false, 6, null);
        if (W > 0) {
            o10 = o10.substring(0, W);
            aa.k.e(o10, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        int e10 = e(o10, "drawable", false);
        return e10 > 0 ? e10 : i10;
    }

    @Override // u3.x
    public i3.c b(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageName");
        return this.f36361a.getDefinition().o().d(str, context.getResources().getDisplayMetrics().density);
    }

    @Override // u3.x
    public Drawable c(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageName");
        int f10 = f(str, "drawable");
        if (f10 == 0) {
            return null;
        }
        try {
            Drawable drawable = androidx.core.content.a.getDrawable(context, f10);
            if (drawable == null) {
                return null;
            }
            i3.c b10 = b(context, str);
            if (b10 != null) {
                drawable.setAutoMirrored(b10.f());
            }
            return drawable;
        } catch (OutOfMemoryError e10) {
            x0.f();
            u3.g0.f34465j.a("Out of memory loading resource '" + str + "'.", e10);
            return new ColorDrawable(0);
        }
    }

    @Override // u3.x
    public Drawable d(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "action");
        return m(context, str, 2);
    }

    @Override // u3.x
    public int e(String str, String str2, boolean z10) {
        String str3;
        u3.q qVar;
        String str4;
        aa.k.f(str, "imageName");
        aa.k.f(str2, "defType");
        i3.c d10 = this.f36361a.getDefinition().o().d(str, Float.NaN);
        if (d10 == null || (str3 = d10.d()) == null) {
            str3 = str;
        }
        if (str3.length() > 0) {
            int identifier = this.f36361a.l().getResources().getIdentifier(str3, str2, this.f36361a.i().getPackageName());
            if (identifier != 0 && (!x3.v.e(str3) || l(identifier))) {
                return identifier;
            }
            if (u3.g0.f34456a.n()) {
                return 0;
            }
            qVar = u3.g0.f34465j;
            if (!z10) {
                qVar.g("Image not found in " + str2 + " : " + str3);
                return 0;
            }
            str4 = "Image not found: " + str3;
        } else {
            if (d10 != null) {
                u3.g0.f34465j.c("Image resource name not found: " + str);
                return 0;
            }
            qVar = u3.g0.f34465j;
            str4 = "Image requested is null";
        }
        qVar.c(str4);
        return 0;
    }

    @Override // u3.x
    public int f(String str, String str2) {
        aa.k.f(str, "imageName");
        aa.k.f(str2, "defType");
        return e(str, str2, true);
    }

    @Override // u3.x
    public i3.c g(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageUri");
        String n10 = n(str);
        if (n10 != null) {
            return b(context, n10);
        }
        return null;
    }

    @Override // u3.x
    public Drawable h(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "action");
        return m(context, str, 1);
    }

    @Override // u3.x
    public int i(String str, String str2) {
        ga.d j10;
        Object obj;
        aa.k.f(str, "imageUri");
        aa.k.f(str2, "defType");
        j10 = ga.l.j(p(str), new b(str2));
        Iterator it = j10.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Number) obj).intValue() > 0) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public boolean l(int i10) {
        try {
            this.f36361a.l().getResources().getResourceName(i10);
            return true;
        } catch (Resources.NotFoundException e10) {
            u3.g0.f34465j.w(e10);
            return false;
        }
    }
}
