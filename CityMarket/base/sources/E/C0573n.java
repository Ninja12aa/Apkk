package E;

import android.hardware.camera2.CameraAccessException;
import android.os.Build;
import android.util.Log;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/n;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0573n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1426b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1427c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1428d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1429e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1430f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1431g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1432h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1433i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1434j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1435k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1436l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1437m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1438n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1439o = 13;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1440a;

    /* JADX INFO: renamed from: E.n$a */
    /* JADX INFO: compiled from: CameraError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/n$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static int a(@NotNull CameraAccessException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            int reason = exception.getReason();
            if (reason == 1) {
                return C0573n.f1429e;
            }
            if (reason == 2) {
                return C0573n.f1432h;
            }
            if (reason == 3) {
                a aVar = C0573n.f1426b;
                return 0;
            }
            if (reason == 4) {
                return C0573n.f1427c;
            }
            if (reason == 5) {
                return C0573n.f1428d;
            }
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Unexpected CameraAccessException: " + exception);
            }
            return C0573n.f1437m;
        }

        public static int b(@NotNull Exception throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (throwable instanceof CameraAccessException) {
                return a((CameraAccessException) throwable);
            }
            if (throwable instanceof IllegalArgumentException) {
                return C0573n.f1433i;
            }
            if (throwable instanceof SecurityException) {
                return C0573n.f1434j;
            }
            if (c(throwable)) {
                return C0573n.f1436l;
            }
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Unexpected throwable: " + throwable);
            }
            return C0573n.f1437m;
        }

        public static boolean c(@NotNull Throwable throwable) {
            boolean zA;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            if (throwable instanceof RuntimeException) {
                StackTraceElement[] stackTrace = ((RuntimeException) throwable).getStackTrace();
                Intrinsics.c(stackTrace);
                zA = Intrinsics.a(stackTrace.length == 0 ? null : stackTrace[0].getMethodName(), "_enableShutterSound");
            } else {
                zA = false;
            }
            return zA;
        }
    }

    private /* synthetic */ C0573n(int i10) {
        this.f1440a = i10;
    }

    public static final /* synthetic */ C0573n a(int i10) {
        return new C0573n(i10);
    }

    public static final boolean b(int i10, int i11) {
        return i10 == i11;
    }

    @NotNull
    public static String c(int i10) {
        String str;
        StringBuilder sb2 = new StringBuilder("CameraError(");
        if (b(i10, 0)) {
            str = "ERROR_UNDETERMINED";
        } else if (b(i10, f1427c)) {
            str = "ERROR_CAMERA_IN_USE";
        } else if (b(i10, f1428d)) {
            str = "ERROR_CAMERA_LIMIT_EXCEEDED";
        } else if (b(i10, f1429e)) {
            str = "ERROR_CAMERA_DISABLED";
        } else if (b(i10, f1430f)) {
            str = "ERROR_CAMERA_DEVICE";
        } else if (b(i10, f1431g)) {
            str = "ERROR_CAMERA_SERVICE";
        } else if (b(i10, f1432h)) {
            str = "ERROR_CAMERA_DISCONNECTED";
        } else if (b(i10, f1433i)) {
            str = "ERROR_ILLEGAL_ARGUMENT_EXCEPTION";
        } else if (b(i10, f1434j)) {
            str = "ERROR_SECURITY_EXCEPTION";
        } else if (b(i10, f1435k)) {
            str = "ERROR_GRAPH_CONFIG";
        } else if (b(i10, f1436l)) {
            str = "ERROR_DO_NOT_DISTURB_ENABLED";
        } else if (b(i10, f1437m)) {
            str = "ERROR_UNKNOWN_EXCEPTION";
        } else if (b(i10, f1438n)) {
            str = "ERROR_CAMERA_OPENER";
        } else {
            str = b(i10, f1439o) ? "ERROR_CAMERA_OPEN_TIMEOUT" : "ERROR_UNKNOWN";
        }
        return p183l7.h.h(sb2, str, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0573n) {
            return this.f1440a == ((C0573n) obj).f1440a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1440a);
    }

    @NotNull
    public final String toString() {
        return c(this.f1440a);
    }
}
