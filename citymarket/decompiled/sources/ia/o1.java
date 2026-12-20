package ia;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class o1 {
    public static final void a(r9.g gVar, CancellationException cancellationException) {
        k1 k1Var = (k1) gVar.c(k1.U2);
        if (k1Var != null) {
            k1Var.V(cancellationException);
        }
    }

    public static /* synthetic */ void b(r9.g gVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        n1.a(gVar, cancellationException);
    }
}
