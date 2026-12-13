package O4;

import java.security.SecureRandom;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final E4.b f5040a = new E4.b(7);

    public static byte[] a(int i9) {
        byte[] bArr = new byte[i9];
        ((SecureRandom) f5040a.get()).nextBytes(bArr);
        return bArr;
    }
}
