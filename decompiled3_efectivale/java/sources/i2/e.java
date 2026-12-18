package i2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final u f11986a;

    static {
        t tVar = new t();
        d.f11985a.a(tVar);
        f11986a = tVar.b();
    }

    public static byte[] a(Object obj) {
        u uVar = f11986a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            uVar.a(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
