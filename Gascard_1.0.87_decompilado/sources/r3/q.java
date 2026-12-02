package r3;

import java.security.SecureRandom;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final G2.j f12578a = new G2.j(10);

    public static byte[] a(int i6) {
        byte[] bArr = new byte[i6];
        ((SecureRandom) f12578a.get()).nextBytes(bArr);
        return bArr;
    }
}
