package u6;

import com.genexus.GxSilentTrnSdt;
import h2.o0;
import l6.t;

/* loaded from: classes.dex */
public class h implements l6.g {

    class a implements t {

        /* renamed from: a, reason: collision with root package name */
        c2.a f34509a;

        a() {
        }

        @Override // l6.t
        public void a(Object obj, Object obj2) {
            c2.a aVar = new c2.a();
            this.f34509a = aVar;
            aVar.b((GxSilentTrnSdt) obj, (o0) obj2);
        }

        @Override // l6.t
        public void b(Object obj, Object obj2) {
            c2.a aVar = this.f34509a;
            if (aVar != null) {
                aVar.a((GxSilentTrnSdt) obj, (o0) obj2);
            }
        }
    }

    @Override // l6.g
    public t a() {
        return new a();
    }
}
