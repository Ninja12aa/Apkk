package S9;

import Ca.i;
import android.util.Log;
import com.onesignal.common.threading.F;
import com.onesignal.debug.LogLevel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.h;
import p215n9.e;
import p316te.C3279g;
import p316te.H;
import p316te.X;
import p395ye.C3391d;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LS9/a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static e f7867b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile i f7869d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f7866a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final CopyOnWriteArraySet<P9.a> f7868c = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static volatile Lambda f7870e = b.f7875a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final C3391d f7871f = H.a(CoroutineContext.Element.a.c(X.f36277a, C3279g.c()));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static LogLevel f7872g = LogLevel.WARN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static LogLevel f7873h = LogLevel.NONE;

    /* JADX INFO: renamed from: S9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Logging.kt */
    public /* synthetic */ class C0107a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7874a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LogLevel.FATAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f7874a = iArr;
        }
    }

    /* JADX INFO: compiled from: Logging.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/onesignal/debug/LogLevel;", "invoke", "(Lcom/onesignal/debug/LogLevel;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function1<LogLevel, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f7875a = new b();

        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(LogLevel logLevel) {
            LogLevel it = logLevel;
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    private a() {
    }

    public static final boolean a(@NotNull LogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return level.compareTo(f7873h) < 1 || level.compareTo(f7872g) < 1;
    }

    public static void b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        g(LogLevel.DEBUG, message, null);
    }

    public static final void c(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        g(LogLevel.ERROR, message, th);
    }

    public static final void d(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        g(LogLevel.INFO, message, th);
    }

    public static final void f(@NotNull LogLevel level, @NotNull String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        g(level, message, null);
    }

    /* JADX WARN: Type inference failed for: r10v18, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.s] */
    public static final void g(@NotNull LogLevel level, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        String str = "[" + Thread.currentThread().getName() + "] " + message;
        f7866a.getClass();
        if (level.compareTo(f7872g) < 1) {
            switch (C0107a.f7874a[level.ordinal()]) {
                case 1:
                    Log.v("OneSignal", str, th);
                    break;
                case 2:
                    Log.d("OneSignal", str, th);
                    break;
                case 3:
                    Log.i("OneSignal", str, th);
                    break;
                case 4:
                    Log.w("OneSignal", str, th);
                    break;
                case 5:
                case 6:
                    Log.e("OneSignal", str, th);
                    break;
            }
        }
        if (level.compareTo(f7873h) < 1) {
            try {
                String strB = h.b(str + '\n');
                if (th != null) {
                    String str2 = strB + th.getMessage();
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    strB = str2 + stringWriter;
                }
                F.h(new c(level, strB, null));
            } catch (Throwable th2) {
                Log.e("OneSignal", "Error showing logging message.", th2);
            }
        }
        f7866a.getClass();
        CopyOnWriteArraySet<P9.a> copyOnWriteArraySet = f7868c;
        if (!copyOnWriteArraySet.isEmpty()) {
            String str3 = th != null ? str + '\n' + Log.getStackTraceString(th) : str;
            for (P9.a aVar : copyOnWriteArraySet) {
                new P9.b(level, str3);
                aVar.a();
            }
        }
        f7866a.getClass();
        i iVar = f7869d;
        if (iVar == null || level == LogLevel.NONE || !((Boolean) f7870e.invoke(level)).booleanValue()) {
            return;
        }
        C3279g.e(f7871f, null, null, new S9.b(iVar, level, str, th, null), 3);
    }

    public static void h(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        g(LogLevel.VERBOSE, message, null);
    }

    public static final void i(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        g(LogLevel.WARN, message, th);
    }
}
