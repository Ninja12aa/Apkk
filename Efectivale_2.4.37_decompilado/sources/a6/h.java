package a6;

import java.util.concurrent.TimeUnit;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.ConnectionListener;
import okhttp3.internal.connection.RealConnectionPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final RealConnectionPool f281a;

    public h(RealConnectionPool realConnectionPool) {
        s5.h.f(realConnectionPool, "delegate");
        this.f281a = realConnectionPool;
    }

    public final RealConnectionPool a() {
        return this.f281a;
    }

    public /* synthetic */ h(int i6, long j6, TimeUnit timeUnit, TaskRunner taskRunner, ConnectionListener connectionListener, int i7, s5.f fVar) {
        this((i7 & 1) != 0 ? 5 : i6, (i7 & 2) != 0 ? 5L : j6, (i7 & 4) != 0 ? TimeUnit.MINUTES : timeUnit, (i7 & 8) != 0 ? TaskRunner.INSTANCE : taskRunner, (i7 & 16) != 0 ? ConnectionListener.Companion.getNONE() : connectionListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(int i6, long j6, TimeUnit timeUnit, TaskRunner taskRunner, ConnectionListener connectionListener) {
        this(new RealConnectionPool(taskRunner, i6, j6, timeUnit, connectionListener));
        s5.h.f(timeUnit, "timeUnit");
        s5.h.f(taskRunner, "taskRunner");
        s5.h.f(connectionListener, "connectionListener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(int i6, long j6, TimeUnit timeUnit) {
        this(i6, j6, timeUnit, TaskRunner.INSTANCE, ConnectionListener.Companion.getNONE());
        s5.h.f(timeUnit, "timeUnit");
    }

    public h() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
