package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: b, reason: collision with root package name */
    public static final C0384u f8880b = new C0384u(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f8881a;

    public G(C0378n c0378n) {
        AbstractC0389z.a(c0378n, "output");
        this.f8881a = c0378n;
        c0378n.f8990e = this;
    }

    public void a(int i9, Object obj, X x8) {
        C0378n c0378n = (C0378n) this.f8881a;
        c0378n.e0(i9, 3);
        x8.d((AbstractC0365a) obj, c0378n.f8990e);
        c0378n.e0(i9, 4);
    }

    public G() {
        U u6 = U.f8909c;
        Object obj = f8880b;
        try {
            obj = (M) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        M[] mArr = {C0384u.f9026b, obj};
        F f9 = new F();
        f9.f8879a = mArr;
        Charset charset = AbstractC0389z.f9030a;
        this.f8881a = f9;
    }
}
