package m2;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.util.concurrent.Executors;
import o2.InterfaceC1662b;
import p2.C1675a;
import p2.C1676b;
import p2.C1678d;
import p2.C1679e;
import p2.C1680f;
import p2.C1681g;

/* loaded from: classes.dex */
public final class h implements Configurator, InterfaceC1662b {

    /* renamed from: S, reason: collision with root package name */
    public static final h f10885S = new h();

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(n.class, e.f10878a);
        encoderConfig.registerEncoder(C1675a.class, C1580a.f10865a);
        encoderConfig.registerEncoder(C1681g.class, g.f10882a);
        encoderConfig.registerEncoder(C1679e.class, d.f10875a);
        encoderConfig.registerEncoder(C1678d.class, c.f10872a);
        encoderConfig.registerEncoder(C1676b.class, b.f10870a);
        encoderConfig.registerEncoder(C1680f.class, f.f10879a);
    }

    @Override // E4.a
    public Object get() {
        return new G.g(Executors.newSingleThreadExecutor());
    }
}
