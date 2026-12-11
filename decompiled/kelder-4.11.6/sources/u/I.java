package u;

import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class I implements C.h {

    /* renamed from: a, reason: collision with root package name */
    public final G.k f11879a;

    /* renamed from: b, reason: collision with root package name */
    public final M f11880b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11881c;

    public I(M m6, G.k kVar, int i5) {
        this.f11880b = m6;
        this.f11879a = kVar;
        this.f11881c = i5;
    }

    @Override // C.h
    public final ListenableFuture a() {
        return K3.a(new k2.b(8, this));
    }

    @Override // C.h
    public final ListenableFuture b() {
        B5.a.b("Camera2CapturePipeline", "invokePreCapture");
        H.d a3 = H.d.a(this.f11880b.a(this.f11881c));
        B.Z z2 = new B.Z(3);
        a3.getClass();
        return H.l.j(a3, new J3.c(18, z2), this.f11879a);
    }
}
