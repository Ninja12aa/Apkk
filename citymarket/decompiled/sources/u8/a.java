package u8;

import aa.k;
import aa.l;
import d8.a;
import i8.c;
import k8.d;
import k8.e;
import n9.u;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: u8.a$a, reason: collision with other inner class name */
    static final class C0294a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f34527b;

        /* renamed from: u8.a$a$a, reason: collision with other inner class name */
        static final class C0295a extends l implements z9.a {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f34529c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0295a(e eVar) {
                super(0);
                this.f34529c = eVar;
            }

            public final void a() {
                C0294a.this.f34527b.k().h(this.f34529c);
            }

            @Override // z9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return u.f31761a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0294a(c cVar) {
            super(1);
            this.f34527b = cVar;
        }

        public final void a(e eVar) {
            k.g(eVar, "orientationState");
            this.f34527b.e().d(new a.C0189a(true, new C0295a(eVar)));
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((e) obj);
            return u.f31761a;
        }
    }

    public static final void a(c cVar, d dVar) {
        k.g(cVar, "receiver$0");
        k.g(dVar, "orientationSensor");
        dVar.e(new C0294a(cVar));
    }
}
