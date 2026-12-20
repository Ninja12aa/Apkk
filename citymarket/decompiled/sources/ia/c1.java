package ia;

import java.io.Closeable;
import r9.g;

/* loaded from: classes3.dex */
public abstract class c1 extends d0 implements Closeable {

    /* renamed from: c, reason: collision with root package name */
    public static final a f29379c = new a(null);

    public static final class a extends r9.b {

        /* renamed from: ia.c1$a$a, reason: collision with other inner class name */
        static final class C0233a extends aa.l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            public static final C0233a f29380b = new C0233a();

            C0233a() {
                super(1);
            }

            @Override // z9.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c1 j(g.b bVar) {
                if (bVar instanceof c1) {
                    return (c1) bVar;
                }
                return null;
            }
        }

        private a() {
            super(d0.f29383b, C0233a.f29380b);
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }
}
