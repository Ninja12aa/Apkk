package b4;

import aa.k;
import java.io.EOFException;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5237a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a(kb.f fVar) {
            long d10;
            k.f(fVar, "buffer");
            try {
                kb.f fVar2 = new kb.f();
                d10 = ea.g.d(fVar.N(), 64L);
                fVar.e(fVar2, 0L, d10);
                for (int i10 = 0; i10 < 16; i10++) {
                    if (fVar2.K()) {
                        return true;
                    }
                    int J = fVar2.J();
                    if (Character.isISOControl(J) && !Character.isWhitespace(J)) {
                        return false;
                    }
                }
                return true;
            } catch (EOFException unused) {
                return false;
            }
        }
    }
}
