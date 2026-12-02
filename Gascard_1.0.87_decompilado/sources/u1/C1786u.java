package u1;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1786u implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f13466H;

    public C1786u(HashMap hashMap) {
        G5.i.f("proxyEvents", hashMap);
        this.f13466H = hashMap;
    }

    private final Object readResolve() {
        return new C1787v(this.f13466H);
    }
}
