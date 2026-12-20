package androidx.camera.camera2.pipe.internal;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: CameraPipeLifetime.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;", "", "Lte/r0;", "cameraPipeJob", "<init>", "(Lte/r0;)V", "ShutdownType", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraPipeLifetime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3301r0 f13163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f13164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f13165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f13166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f13167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f13168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f13169g;

    /* JADX INFO: compiled from: CameraPipeLifetime.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime$ShutdownType;", "", "<init>", "(Ljava/lang/String;I)V", "CAMERA", "SCOPE", "THREAD", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ShutdownType {
        CAMERA,
        SCOPE,
        THREAD;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<ShutdownType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CameraPipeLifetime.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime$a;", "", "<init>", "()V", "", "CAMERA_PIPE_JOB_CANCEL_TIMEOUT_MS", "J", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CameraPipeLifetime.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13170a;

        static {
            int[] iArr = new int[ShutdownType.values().length];
            try {
                iArr[ShutdownType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShutdownType.SCOPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShutdownType.THREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13170a = iArr;
        }
    }

    static {
        new a(null);
    }

    public CameraPipeLifetime(@NotNull InterfaceC3301r0 cameraPipeJob) {
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        this.f13163a = cameraPipeJob;
        this.f13164b = new Object();
        this.f13165c = new ArrayList();
        this.f13166d = new Object();
        this.f13167e = new ArrayList();
        this.f13168f = new Object();
        this.f13169g = new ArrayList();
    }

    public final void a(@NotNull ShutdownType shutdownType, @NotNull Runnable shutdownAction) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(shutdownType, "shutdownType");
        Intrinsics.checkNotNullParameter(shutdownAction, "shutdownAction");
        int i10 = b.f13170a[shutdownType.ordinal()];
        if (i10 == 1) {
            synchronized (this.f13164b) {
                zAdd = this.f13165c.add(shutdownAction);
            }
        } else if (i10 == 2) {
            synchronized (this.f13166d) {
                zAdd = this.f13167e.add(shutdownAction);
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            synchronized (this.f13168f) {
                zAdd = this.f13169g.add(shutdownAction);
            }
        }
        if (zAdd) {
            return;
        }
        G.i.f2339a.getClass();
        if (G.i.f2343e) {
            Log.e("CXCP", "CameraPipeLifetime already shut down. This is unexpected. Executing " + shutdownType + " shutdown action immediately...");
        }
        shutdownAction.run();
    }

    public final void b() {
        synchronized (this.f13164b) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Shutting down cameras...");
                }
                Iterator it = this.f13165c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f13166d) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Shutting down scopes...");
                }
                Iterator it2 = this.f13167e.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f13168f) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Shutting down threads...");
                }
                Iterator it3 = this.f13169g.iterator();
                while (it3.hasNext()) {
                    ((Runnable) it3.next()).run();
                }
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
