package ga;

import java.util.Iterator;
import z9.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class h {

    public static final class a implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f28217a;

        public a(p pVar) {
            this.f28217a = pVar;
        }

        @Override // ga.d
        public Iterator iterator() {
            return h.a(this.f28217a);
        }
    }

    public static final Iterator a(p pVar) {
        r9.d a10;
        aa.k.f(pVar, "block");
        e eVar = new e();
        a10 = s9.c.a(pVar, eVar, eVar);
        eVar.d(a10);
        return eVar;
    }

    public static d b(p pVar) {
        aa.k.f(pVar, "block");
        return new a(pVar);
    }
}
