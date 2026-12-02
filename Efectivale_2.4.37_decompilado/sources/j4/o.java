package j4;

import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends o {
        a() {
        }

        @Override // j4.o
        public Object b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return o.this.b(aVar);
        }

        @Override // j4.o
        public void d(q4.c cVar, Object obj) {
            if (obj == null) {
                cVar.f0();
            } else {
                o.this.d(cVar, obj);
            }
        }
    }

    public final o a() {
        return new a();
    }

    public abstract Object b(q4.a aVar);

    public final f c(Object obj) {
        try {
            l4.f fVar = new l4.f();
            d(fVar, obj);
            return fVar.H0();
        } catch (IOException e6) {
            throw new g(e6);
        }
    }

    public abstract void d(q4.c cVar, Object obj);
}
