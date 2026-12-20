package g3;

import g3.q;
import java.util.Locale;
import x2.h1;

/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f28039b = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public i(t3.b bVar) {
        super(bVar);
    }

    private final String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int R = ha.r.R(lowerCase, "/resources/", 0, false, 6, null);
        if (R < 0) {
            return null;
        }
        String substring = str.substring(R + 1);
        aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        q.b D;
        String str;
        aa.k.f(c0Var, "context");
        String a10 = a();
        if (a10 != null) {
            u3.x xVar = u3.g0.f34471p;
            h1 context = c0Var.getAction().getContext();
            aa.k.e(context, "context.action.context");
            i3.c b10 = xVar.b(context, a10);
            if (b10 != null) {
                String e10 = b10.e();
                aa.k.e(e10, "imageFile.uri");
                String b11 = b(e10);
                if (b11 != null) {
                    D = q.b.D(b11);
                    str = "newImage(it)";
                    aa.k.e(D, str);
                    return D;
                }
            }
        }
        u3.g0.f34465j.d("Image not found in constant image expression '" + a() + "'.");
        D = q.b.D("");
        str = "newImage(\"\")";
        aa.k.e(D, str);
        return D;
    }
}
