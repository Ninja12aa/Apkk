package w;

import B.E;
import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final c f13854a = new c((b) new Object());

    /* renamed from: b, reason: collision with root package name */
    public static final Set f13855b = Collections.singleton(E.f107d);

    @Override // w.b
    public final Set a() {
        return f13855b;
    }

    @Override // w.b
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // w.b
    public final Set c(E e5) {
        AbstractC1394c.a("DynamicRange is not supported: " + e5, E.f107d.equals(e5));
        return f13855b;
    }
}
