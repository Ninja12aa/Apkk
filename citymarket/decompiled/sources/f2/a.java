package f2;

import ae.o;
import be.m2;
import fe.g0;
import fe.z;
import g2.c;
import java.io.InputStream;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    o f27778a = new m2(new b());

    private static class b implements z {

        /* renamed from: f2.a$b$a, reason: collision with other inner class name */
        public static class C0210a implements g0 {
            @Override // fe.g0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public g2.a a(String str) {
                return new g2.a(str);
            }
        }

        /* renamed from: f2.a$b$b, reason: collision with other inner class name */
        public static class C0211b implements g0 {
            @Override // fe.g0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public g2.b a(String str) {
                return new g2.b(str);
            }
        }

        private b() {
        }

        @Override // fe.z
        public g0 a(Class cls) {
            if (cls.equals(g2.a.class)) {
                return new C0210a();
            }
            if (cls.equals(g2.b.class)) {
                return new C0211b();
            }
            return null;
        }
    }

    public c a(InputStream inputStream) {
        android.support.v4.media.session.b.a(this.f27778a.a(c.class, inputStream, false));
        return null;
    }
}
