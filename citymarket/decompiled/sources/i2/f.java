package i2;

import java.io.IOException;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static double f29000a = 0.0d;

    /* renamed from: b, reason: collision with root package name */
    private static int f29001b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static double f29002c = 0.0d;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f29003d = false;

    /* renamed from: e, reason: collision with root package name */
    private static Random f29004e = new Random();

    public static boolean a() {
        if (f29003d) {
            u3.g0.f34465j.b("DebugService: Reporting network as offline");
        }
        return f29003d;
    }

    public static void b() {
        if (f29000a > 0.0d && f29001b > 0) {
            try {
                if (f29004e.nextDouble() < f29000a) {
                    Thread.sleep(f29001b);
                }
            } catch (InterruptedException unused) {
            }
        }
        if (f29002c > 0.0d && f29004e.nextDouble() < f29002c) {
            throw new IOException("DebugService: Random exception forced on network request.");
        }
    }
}
