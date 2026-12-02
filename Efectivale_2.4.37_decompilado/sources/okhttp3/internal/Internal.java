package okhttp3.internal;

import a6.a0;
import a6.g;
import a6.i;
import a6.l;
import a6.t;
import a6.u;
import a6.v;
import a6.y;
import g5.k;
import g5.o;
import java.nio.charset.Charset;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okhttp3.a;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.ConnectionListener;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@JvmName
/* loaded from: classes.dex */
public final class Internal {
    @NotNull
    public static final t.a addHeaderLenient(@NotNull t.a aVar, @NotNull String str) {
        h.f(aVar, "builder");
        h.f(str, "line");
        return aVar.c(str);
    }

    public static final void applyConnectionSpec(@NotNull i iVar, @NotNull SSLSocket sSLSocket, boolean z6) {
        h.f(iVar, "connectionSpec");
        h.f(sSLSocket, "sslSocket");
        iVar.b(sSLSocket, z6);
    }

    @NotNull
    public static final a6.h buildConnectionPool(@NotNull ConnectionListener connectionListener, @NotNull TaskRunner taskRunner) {
        h.f(connectionListener, "connectionListener");
        h.f(taskRunner, "taskRunner");
        return new a6.h(0, 0L, null, taskRunner, connectionListener, 7, null);
    }

    @Nullable
    public static final a0 cacheGet(@NotNull a6.b bVar, @NotNull y yVar) {
        h.f(bVar, "cache");
        h.f(yVar, "request");
        return bVar.c(yVar);
    }

    @NotNull
    public static final Charset charsetOrUtf8(@Nullable v vVar) {
        Charset d6;
        if (vVar != null && (d6 = v.d(vVar, null, 1, null)) != null) {
            return d6;
        }
        return kotlin.text.d.f13351b;
    }

    @NotNull
    public static final k chooseCharset(@Nullable v vVar) {
        Charset charset = kotlin.text.d.f13351b;
        if (vVar != null) {
            Charset d6 = v.d(vVar, null, 1, null);
            if (d6 == null) {
                vVar = v.f359e.b(vVar + "; charset=utf-8");
            } else {
                charset = d6;
            }
        }
        return o.a(charset, vVar);
    }

    @NotNull
    public static final String cookieToString(@NotNull l lVar, boolean z6) {
        h.f(lVar, "cookie");
        return lVar.f(z6);
    }

    @NotNull
    public static final String[] effectiveCipherSuites(@NotNull i iVar, @NotNull String[] strArr) {
        h.f(iVar, "<this>");
        h.f(strArr, "socketEnabledCipherSuites");
        if (iVar.d() != null) {
            return _UtilCommonKt.intersect(iVar.d(), strArr, g.f212b.c());
        }
        return strArr;
    }

    @NotNull
    public static final RealConnection getConnection(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        Exchange R = a0Var.R();
        h.c(R);
        return R.getConnection$okhttp();
    }

    @Nullable
    public static final l parseCookie(long j6, @NotNull u uVar, @NotNull String str) {
        h.f(uVar, "url");
        h.f(str, "setCookie");
        return l.f297k.d(j6, uVar, str);
    }

    @NotNull
    public static final a.C0161a taskRunnerInternal(@NotNull a.C0161a c0161a, @NotNull TaskRunner taskRunner) {
        h.f(c0161a, "<this>");
        h.f(taskRunner, "taskRunner");
        return c0161a.P(taskRunner);
    }

    @NotNull
    public static final t.a addHeaderLenient(@NotNull t.a aVar, @NotNull String str, @NotNull String str2) {
        h.f(aVar, "builder");
        h.f(str, "name");
        h.f(str2, "value");
        return aVar.d(str, str2);
    }
}
