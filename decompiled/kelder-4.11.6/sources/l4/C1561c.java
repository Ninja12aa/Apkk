package l4;

import android.app.Application;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import m4.e;
import m4.l;

/* renamed from: l4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C1561c f10722a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f10723b = false;

    /* renamed from: c, reason: collision with root package name */
    public static e f10724c;

    /* renamed from: i, reason: collision with root package name */
    public static AtomicBoolean f10730i;

    /* renamed from: m, reason: collision with root package name */
    public static C1560b f10733m;

    /* renamed from: n, reason: collision with root package name */
    public static c4.a f10734n;

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f10725d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f10726e = Boolean.TRUE;

    /* renamed from: f, reason: collision with root package name */
    public static String f10727f = "v1.2";

    /* renamed from: g, reason: collision with root package name */
    public static String f10728g = "analytics.us.tiktok.com";

    /* renamed from: h, reason: collision with root package name */
    public static int f10729h = 2;
    public static final AtomicBoolean j = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicBoolean f10731k = new AtomicBoolean(false);

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicBoolean f10732l = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public static final String f10735o = UUID.randomUUID().toString();

    public static e a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) Arrays.copyOfRange(stackTrace, 3, stackTrace.length);
        c4.a aVar = l.f10983a;
        if (stackTraceElementArr == null) {
            return null;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement.getClassName().startsWith("com.tiktok")) {
                return f10724c;
            }
        }
        return null;
    }

    public static String b() {
        C1560b c1560b = f10733m;
        return c1560b == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : c1560b.f10713b;
    }

    public static Application c() {
        if (f10722a == null) {
            return null;
        }
        return f10733m.f10712a;
    }

    public static boolean d() {
        if (f10734n == null) {
            return false;
        }
        Boolean bool = f10726e;
        if (!bool.booleanValue()) {
            f10734n.d("Global switch is off, ignore all operations", new Object[0]);
        }
        return bool.booleanValue();
    }
}
