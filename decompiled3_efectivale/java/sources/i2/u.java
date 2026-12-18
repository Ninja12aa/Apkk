package i2;

import com.google.firebase.encoders.ObjectEncoder;
import java.io.OutputStream;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final Map f12018a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f12019b;

    /* renamed from: c, reason: collision with root package name */
    private final ObjectEncoder f12020c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Map map, Map map2, ObjectEncoder objectEncoder) {
        this.f12018a = map;
        this.f12019b = map2;
        this.f12020c = objectEncoder;
    }

    public final void a(Object obj, OutputStream outputStream) {
        new r(outputStream, this.f12018a, this.f12019b, this.f12020c).j(obj);
    }
}
