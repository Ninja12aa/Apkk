package androidx.camera.core;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.camera.camera2.impl.RunnableC1314g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RotationProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\f"}, d2 = {"Landroidx/camera/core/p0;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "ignoreCanDetectForTest", "(Landroid/content/Context;Z)V", "c", "d", "b", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f13908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f13909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f13911d;

    /* JADX INFO: compiled from: RotationProvider.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/core/p0$a", "Landroid/view/OrientationEventListener;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends OrientationEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0 f13912a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, p0 p0Var) {
            super(context);
            this.f13912a = p0Var;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0014  */
        /* JADX WARN: Code duplicated, block: B:14:0x001c  */
        /* JADX WARN: Code duplicated, block: B:22:0x002b  */
        @Override // android.view.OrientationEventListener
        public final void onOrientationChanged(int i10) {
            List<d> listI0;
            int i11 = 1;
            if (i10 == -1) {
                return;
            }
            p0 p0Var = this.f13912a;
            int i12 = 2;
            if (p0Var.f13911d == -1) {
                if (i10 >= 0 && i10 < 45) {
                    i12 = 0;
                } else if (45 <= i10 && i10 < 135) {
                    i12 = 3;
                } else if (135 > i10 || i10 >= 225) {
                    if (225 > i10 || i10 >= 315) {
                        i12 = 0;
                    } else {
                        i12 = 1;
                    }
                }
            } else if ((i10 >= 0 && i10 < 40) || (320 <= i10 && i10 < 360)) {
                i12 = 0;
            } else if (50 <= i10 && i10 < 130) {
                i12 = 3;
            } else if (140 > i10 || i10 >= 220) {
                if (230 > i10 || i10 >= 310) {
                    i12 = p0Var.f13911d;
                } else {
                    i12 = 1;
                }
            }
            p0 p0Var2 = this.f13912a;
            if (p0Var2.f13911d != i12) {
                p0Var2.f13911d = i12;
                synchronized (p0Var2.f13908a) {
                    listI0 = CollectionsKt.i0(p0Var2.f13910c.values());
                    Unit unit = Unit.f31176a;
                }
                for (d dVar : listI0) {
                    if (dVar.f13915c.get()) {
                        try {
                            dVar.f13914b.execute(new RunnableC1314g(dVar, i12, i11));
                        } catch (RejectedExecutionException unused) {
                            h0.f("RotationProvider", "Failed to execute the command. Maybe the executor has been shutdown.");
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: RotationProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/core/p0$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RotationProvider.kt */
    public interface c {
    }

    /* JADX INFO: compiled from: RotationProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/core/p0$d;", "", "Landroidx/camera/core/p0$c;", "listener", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Landroidx/camera/core/p0$c;Ljava/util/concurrent/Executor;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final c f13913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Executor f13914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final AtomicBoolean f13915c;

        public d(@NotNull c listener, @NotNull Executor executor) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.f13913a = listener;
            this.f13914b = executor;
            this.f13915c = new AtomicBoolean(true);
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull Context appContext) {
        this(appContext, false);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public p0(@NotNull Context appContext, boolean z10) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f13908a = new Object();
        this.f13910c = new LinkedHashMap();
        this.f13911d = -1;
        this.f13909b = new a(appContext, this);
    }

    public /* synthetic */ p0(Context context, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? false : z10);
    }
}
