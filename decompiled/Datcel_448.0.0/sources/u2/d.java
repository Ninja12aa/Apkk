package u2;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static SensorManager f16496c;

    /* renamed from: d, reason: collision with root package name */
    public static k f16497d;

    /* renamed from: e, reason: collision with root package name */
    public static String f16498e;

    /* renamed from: h, reason: collision with root package name */
    public static volatile boolean f16501h;

    /* renamed from: a, reason: collision with root package name */
    public static final d f16494a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final l f16495b = new l();

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f16499f = new AtomicBoolean(true);

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f16500g = new AtomicBoolean(false);

    public static final String a() {
        if (O2.a.b(d.class)) {
            return null;
        }
        try {
            if (f16498e == null) {
                f16498e = UUID.randomUUID().toString();
            }
            String str = f16498e;
            kotlin.jvm.internal.k.d(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        } catch (Throwable th) {
            O2.a.a(th, d.class);
            return null;
        }
    }
}
