package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: b, reason: collision with root package name */
    public static final C0638v f5661b = new C0638v(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f5662a;

    public H(C0632o c0632o) {
        A.a(c0632o, "output");
        this.f5662a = c0632o;
        c0632o.f5773a = this;
    }

    public void a(int i5, Object obj, Y y6) {
        C0632o c0632o = (C0632o) this.f5662a;
        c0632o.B(i5, 3);
        y6.e((AbstractC0618a) obj, c0632o.f5773a);
        c0632o.B(i5, 4);
    }

    public H() {
        V v3 = V.f5691c;
        Object obj = f5661b;
        try {
            obj = (N) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        N[] nArr = {C0638v.f5808b, obj};
        G g2 = new G();
        g2.f5660a = nArr;
        Charset charset = A.f5644a;
        this.f5662a = g2;
    }
}
