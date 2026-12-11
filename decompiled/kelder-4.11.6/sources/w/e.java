package w;

import B.E;
import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a, reason: collision with root package name */
    public static final i1.n f12262a = new i1.n(20, new e());

    /* renamed from: b, reason: collision with root package name */
    public static final Set f12263b = Collections.singleton(E.f71d);

    @Override // w.c
    public final Set a() {
        return f12263b;
    }

    @Override // w.c
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // w.c
    public final Set c(E e6) {
        v0.e.b(E.f71d.equals(e6), "DynamicRange is not supported: " + e6);
        return f12263b;
    }
}
