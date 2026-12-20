package p107gc;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class B4 implements InterfaceC2823u3 {
    public final byte[] b(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (str.equals("DER")) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new c5(byteArrayOutputStream).e(this);
        } else {
            if (!str.equals("DL")) {
                return d();
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            new C2797q0(byteArrayOutputStream).e(this);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final byte[] d() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new W4(byteArrayOutputStream).e(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC2823u3) {
            return c().equals(((InterfaceC2823u3) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return c().hashCode();
    }
}
