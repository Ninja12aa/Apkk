package i2;

import com.google.firebase.encoders.ValueEncoderContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class v implements ValueEncoderContext {

    /* renamed from: a, reason: collision with root package name */
    private boolean f12021a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12022b = false;

    /* renamed from: c, reason: collision with root package name */
    private com.google.firebase.encoders.b f12023c;

    /* renamed from: d, reason: collision with root package name */
    private final r f12024d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(r rVar) {
        this.f12024d = rVar;
    }

    private final void b() {
        if (!this.f12021a) {
            this.f12021a = true;
            return;
        }
        throw new com.google.firebase.encoders.a("Cannot encode a second value in the ValueEncoderContext");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(com.google.firebase.encoders.b bVar, boolean z6) {
        this.f12021a = false;
        this.f12023c = bVar;
        this.f12022b = z6;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext d(String str) {
        b();
        this.f12024d.g(this.f12023c, str, this.f12022b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext e(boolean z6) {
        b();
        this.f12024d.h(this.f12023c, z6 ? 1 : 0, this.f12022b);
        return this;
    }
}
