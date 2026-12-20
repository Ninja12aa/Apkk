package p107gc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class c5 extends W4 {
    public c5(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p107gc.W4
    public final c5 a() {
        return this;
    }

    @Override // p107gc.W4
    public final void e(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == null) {
            throw new IOException("null object detected");
        }
        interfaceC2823u3.c().p().f(this);
    }

    @Override // p107gc.W4
    public final W4 f() {
        return this;
    }
}
