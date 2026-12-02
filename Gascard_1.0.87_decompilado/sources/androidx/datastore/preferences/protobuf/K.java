package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K {

    /* renamed from: b, reason: collision with root package name */
    public static final C0700x f5843b = new C0700x(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f5844a;

    public K(C0691n c0691n) {
        D.a("output", c0691n);
        this.f5844a = c0691n;
        c0691n.f5944a = this;
    }

    public void a(int i6, C0684g c0684g) {
        ((C0691n) this.f5844a).q(i6, c0684g);
    }

    public void b(int i6, Object obj, c0 c0Var) {
        C0691n c0691n = (C0691n) this.f5844a;
        c0691n.B(i6, 3);
        c0Var.e((AbstractC0678a) obj, c0691n.f5944a);
        c0691n.B(i6, 4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.J, java.lang.Object] */
    public K() {
        Q q6;
        Z z3 = Z.f5873c;
        try {
            q6 = (Q) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            q6 = f5843b;
        }
        Q[] qArr = {C0700x.f5971b, q6};
        ?? obj = new Object();
        obj.f5842a = qArr;
        Charset charset = D.f5836a;
        this.f5844a = obj;
    }
}
