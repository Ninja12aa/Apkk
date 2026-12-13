package p0;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* renamed from: p0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1053a {

    /* renamed from: a, reason: collision with root package name */
    public final C1054b f14892a = new C1054b();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f14893b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f14894c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f14895d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e9) {
                throw new RuntimeException(e9);
            }
        }
    }
}
