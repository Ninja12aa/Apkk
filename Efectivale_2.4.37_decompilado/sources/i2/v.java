package i2;

import com.google.firebase.encoders.ValueEncoderContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v implements ValueEncoderContext {

    /* renamed from: a, reason: collision with root package name */
    private boolean f12024a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12025b = false;

    /* renamed from: c, reason: collision with root package name */
    private com.google.firebase.encoders.b f12026c;

    /* renamed from: d, reason: collision with root package name */
    private final r f12027d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(r rVar) {
        this.f12027d = rVar;
    }

    private final void b() {
        if (!this.f12024a) {
            this.f12024a = true;
            return;
        }
        throw new com.google.firebase.encoders.a("Cannot encode a second value in the ValueEncoderContext");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(com.google.firebase.encoders.b bVar, boolean z6) {
        this.f12024a = false;
        this.f12026c = bVar;
        this.f12025b = z6;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext d(String str) {
        b();
        this.f12027d.g(this.f12026c, str, this.f12025b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext e(boolean z6) {
        b();
        this.f12027d.h(this.f12026c, z6 ? 1 : 0, this.f12025b);
        return this;
    }
}
