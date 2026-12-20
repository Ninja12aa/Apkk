package p107gc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: gc.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2797q0 extends W4 {
    public C2797q0(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p107gc.W4
    public final void e(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == null) {
            throw new IOException("null object detected");
        }
        interfaceC2823u3.c().q().f(this);
    }
}
