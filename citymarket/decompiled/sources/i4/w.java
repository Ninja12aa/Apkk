package i4;

import android.content.Context;
import android.graphics.Bitmap;
import h4.b;
import u3.g0;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private final Context f29276a;

    /* renamed from: b, reason: collision with root package name */
    private final h4.b f29277b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Integer f29278a;

        /* renamed from: b, reason: collision with root package name */
        public final Bitmap f29279b;

        public a(int i10) {
            this.f29278a = Integer.valueOf(i10);
            this.f29279b = null;
        }

        boolean a() {
            return this.f29278a == null && this.f29279b == null;
        }

        public a(Bitmap bitmap) {
            this.f29279b = bitmap;
            this.f29278a = null;
        }
    }

    public w(Context context, h4.b bVar) {
        this.f29276a = context;
        this.f29277b = bVar;
    }

    private a a(a aVar) {
        Bitmap d10;
        if (aVar.a()) {
            return aVar;
        }
        b.C0222b A = this.f29277b.A();
        if (A.f28666b == 0 || A.f28667c == 0 || A.f28665a == null) {
            return aVar;
        }
        Bitmap bitmap = aVar.f29279b;
        if (bitmap == null) {
            bitmap = n5.c.c(androidx.core.content.a.getDrawable(this.f29276a, aVar.f29278a.intValue()));
        }
        return (bitmap == null || (d10 = n5.c.d(this.f29276a.getResources(), bitmap, A.f28666b, A.f28667c, A.f28665a)) == null) ? aVar : new a(d10);
    }

    private a c(r3.b bVar) {
        if (x3.v.d(this.f29277b.z())) {
            String str = (String) n5.d.a(String.class, bVar.a(this.f29277b.z()));
            if (x3.v.d(str)) {
                int a10 = g0.f34471p.a(str);
                if (a10 != 0) {
                    return new a(a10);
                }
                Bitmap l10 = g0.f34462g.l(this.f29276a, str);
                if (l10 != null) {
                    return new a(l10);
                }
            }
        }
        int B = this.f29277b.B();
        return B != 0 ? new a(B) : new a((Bitmap) null);
    }

    public a b(r3.b bVar) {
        return a(c(bVar));
    }
}
