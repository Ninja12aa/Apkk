package i2;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements Configurator {

    /* renamed from: a, reason: collision with root package name */
    public static final Configurator f11985a = new d();

    private d() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public final void a(EncoderConfig encoderConfig) {
        encoderConfig.a(e.class, c.f11983a);
        encoderConfig.a(g4.b.class, b.f11981a);
        encoderConfig.a(g4.a.class, a.f11965a);
    }
}
