package p364x;

import G.C0628f;
import G.g;
import G.w;
import O.C0954e;
import O.E;
import O.InterfaceC0968t;
import Q.e;
import S.l;
import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1328n;
import androidx.camera.camera2.pipe.h;
import androidx.camera.camera2.pipe.j;
import androidx.camera.core.B;
import androidx.camera.core.C1435w;
import androidx.camera.core.h0;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.utils.executor.SequentialExecutor;
import java.util.Arrays;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraFactoryProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lx/h;", "LO/t$b;", "Landroidx/camera/camera2/pipe/h;", "sharedCameraPipe", "Landroid/content/Context;", "sharedAppContext", "LO/E;", "sharedThreadConfig", "<init>", "(Landroidx/camera/camera2/pipe/h;Landroid/content/Context;LO/E;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3353h implements InterfaceC0968t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final h f37210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Context f37211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final E f37212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C1328n f37213d;

    public C3353h() {
        this(null, null, null, 7, null);
    }

    public C3353h(@Nullable h hVar, @Nullable Context context, @Nullable E e10) {
        this.f37210a = hVar;
        this.f37211b = context;
        this.f37212c = e10;
        this.f37213d = new C1328n();
    }

    public /* synthetic */ C3353h(h hVar, Context context, E e10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : hVar, (i10 & 2) != 0 ? null : context, (i10 & 4) != 0 ? null : e10);
    }

    @Override // O.InterfaceC0968t.b
    @NotNull
    public final C3351f a(@NotNull final Context context, @NotNull final C0954e threadConfig, @Nullable C1435w c1435w, long j10, @Nullable B b10, @NotNull l streamSpecsCalculator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        final g gVarA = j10 == -1 ? null : g.a(j10);
        SynchronizedLazyImpl synchronizedLazyImplB = m.b(new Function0() { // from class: x.g
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objA;
                Context context2 = context;
                C0954e c0954e = threadConfig;
                g gVar = gVarA;
                C3353h c3353h = this.f37206a;
                if (c3353h.f37210a != null) {
                    String str = C1306c.f12063a;
                    boolean zE = h0.e(3, "CXCP");
                    objA = c3353h.f37210a;
                    if (zE) {
                        Log.d(C1306c.f12063a, "Using shared a " + objA + " instance.");
                    }
                } else {
                    C0628f c0628f = C0628f.f2334a;
                    try {
                        Trace.beginSection("Create CameraPipe");
                        new w();
                        int i10 = G.B.f2310a;
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        Context contextA = e.a(context2);
                        Intrinsics.checkNotNullExpressionValue(contextA, "getPersistentApplicationContext(...)");
                        h.g gVar2 = new h.g(null, null, null, new SequentialExecutor(c0954e.f5338a), null, null, null, 119, null);
                        C1328n c1328n = c3353h.f37213d;
                        objA = j.a(new h.e(contextA, gVar2, null, null, new h.b(c1328n.f12276a, c1328n.f12277b, gVar, null), null, null, null, 236, null));
                        String str2 = C1306c.f12063a;
                        if (h0.e(3, "CXCP")) {
                            String str3 = C1306c.f12063a;
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                            int i11 = g.f2336b;
                            String str4 = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jElapsedRealtimeNanos2 / 1000000.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            Log.d(str3, "Created CameraPipe in ".concat(str4));
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
                return objA;
            }
        });
        Context context2 = this.f37211b;
        Context context3 = context2 == null ? context : context2;
        E e10 = this.f37212c;
        E e11 = e10 == null ? threadConfig : e10;
        if (b10 == null) {
            b10 = new B(r.V(new B.a().f13429a));
            Intrinsics.checkNotNullExpressionValue(b10, "build(...)");
        }
        return new C3351f(synchronizedLazyImplB, context3, e11, this.f37213d, c1435w, streamSpecsCalculator, b10);
    }
}
