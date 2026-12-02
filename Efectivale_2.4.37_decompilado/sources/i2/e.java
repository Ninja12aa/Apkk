package i2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final u f11989a;

    static {
        t tVar = new t();
        d.f11988a.a(tVar);
        f11989a = tVar.b();
    }

    public static byte[] a(Object obj) {
        u uVar = f11989a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            uVar.a(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
