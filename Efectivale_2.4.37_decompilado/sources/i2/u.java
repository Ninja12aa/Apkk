package i2;

import com.google.firebase.encoders.ObjectEncoder;
import java.io.OutputStream;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final Map f12021a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f12022b;

    /* renamed from: c, reason: collision with root package name */
    private final ObjectEncoder f12023c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Map map, Map map2, ObjectEncoder objectEncoder) {
        this.f12021a = map;
        this.f12022b = map2;
        this.f12023c = objectEncoder;
    }

    public final void a(Object obj, OutputStream outputStream) {
        new r(outputStream, this.f12021a, this.f12022b, this.f12023c).j(obj);
    }
}
