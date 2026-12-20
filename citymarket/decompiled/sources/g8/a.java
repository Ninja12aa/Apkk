package g8;

import aa.k;
import aa.l;
import android.os.Looper;
import i8.e;
import n9.u;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: g8.a$a, reason: collision with other inner class name */
    static final class C0217a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.l f28205b;

        /* renamed from: g8.a$a$a, reason: collision with other inner class name */
        static final class C0218a extends l implements z9.a {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ h8.a f28207c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0218a(h8.a aVar) {
                super(0);
                this.f28207c = aVar;
            }

            public final void a() {
                C0217a.this.f28205b.j(this.f28207c);
            }

            @Override // z9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return u.f31761a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0217a(z9.l lVar) {
            super(1);
            this.f28205b = lVar;
        }

        public final void a(h8.a aVar) {
            k.g(aVar, "cameraException");
            if (k.a(Looper.myLooper(), Looper.getMainLooper())) {
                this.f28205b.j(aVar);
            } else {
                e.a(new C0218a(aVar));
            }
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((h8.a) obj);
            return u.f31761a;
        }
    }

    public static final z9.l a(z9.l lVar) {
        k.g(lVar, "receiver$0");
        return new C0217a(lVar);
    }
}
