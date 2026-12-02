package x1;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static SensorManager f14012c;

    /* renamed from: d, reason: collision with root package name */
    public static j f14013d;

    /* renamed from: e, reason: collision with root package name */
    public static String f14014e;

    /* renamed from: h, reason: collision with root package name */
    public static volatile boolean f14017h;

    /* renamed from: a, reason: collision with root package name */
    public static final d f14010a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k f14011b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f14015f = new AtomicBoolean(true);

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f14016g = new AtomicBoolean(false);

    public static final String a() {
        if (R1.a.b(d.class)) {
            return null;
        }
        try {
            if (f14014e == null) {
                f14014e = UUID.randomUUID().toString();
            }
            String str = f14014e;
            G5.i.d("null cannot be cast to non-null type kotlin.String", str);
            return str;
        } catch (Throwable th) {
            R1.a.a(th, d.class);
            return null;
        }
    }
}
