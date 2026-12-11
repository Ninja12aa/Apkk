package l2;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* loaded from: classes.dex */
public final class l implements Configurator {

    /* renamed from: S, reason: collision with root package name */
    public static final l f10658S = new l();

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig encoderConfig) {
        C1524c c1524c = C1524c.f10623a;
        encoderConfig.registerEncoder(x.class, c1524c);
        encoderConfig.registerEncoder(n.class, c1524c);
        C1531j c1531j = C1531j.f10647a;
        encoderConfig.registerEncoder(AbstractC1521G.class, c1531j);
        encoderConfig.registerEncoder(u.class, c1531j);
        C1525d c1525d = C1525d.f10625a;
        encoderConfig.registerEncoder(z.class, c1525d);
        encoderConfig.registerEncoder(o.class, c1525d);
        C1523b c1523b = C1523b.f10611a;
        encoderConfig.registerEncoder(AbstractC1522a.class, c1523b);
        encoderConfig.registerEncoder(m.class, c1523b);
        C1530i c1530i = C1530i.f10638a;
        encoderConfig.registerEncoder(AbstractC1520F.class, c1530i);
        encoderConfig.registerEncoder(t.class, c1530i);
        C1526e c1526e = C1526e.f10628a;
        encoderConfig.registerEncoder(AbstractC1516B.class, c1526e);
        encoderConfig.registerEncoder(p.class, c1526e);
        C1529h c1529h = C1529h.f10636a;
        encoderConfig.registerEncoder(AbstractC1519E.class, c1529h);
        encoderConfig.registerEncoder(s.class, c1529h);
        C1528g c1528g = C1528g.f10634a;
        encoderConfig.registerEncoder(AbstractC1518D.class, c1528g);
        encoderConfig.registerEncoder(r.class, c1528g);
        C1532k c1532k = C1532k.f10655a;
        encoderConfig.registerEncoder(J.class, c1532k);
        encoderConfig.registerEncoder(w.class, c1532k);
        C1527f c1527f = C1527f.f10631a;
        encoderConfig.registerEncoder(AbstractC1517C.class, c1527f);
        encoderConfig.registerEncoder(q.class, c1527f);
    }
}
