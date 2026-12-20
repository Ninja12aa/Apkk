package D;

import androidx.camera.core.G;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.t;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureRequestOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0001\tB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"LD/f;", "Landroidx/camera/core/impl/t;", "Landroidx/camera/core/impl/Config;", "config", "", "unused", "<init>", "(Landroidx/camera/core/impl/Config;Z)V", "(Landroidx/camera/core/impl/Config;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class f implements t {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    @NotNull
    public final Config f1124P;

    /* JADX INFO: compiled from: CaptureRequestOptions.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LD/f$a;", "Landroidx/camera/core/G;", "LD/f;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements G<f> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0014a f1125b = new C0014a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final q f1126a;

        /* JADX INFO: renamed from: D.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CaptureRequestOptions.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LD/f$a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0014a {
            private C0014a() {
            }

            public /* synthetic */ C0014a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public static a a(@NotNull Config config) {
                Intrinsics.checkNotNullParameter(config, "config");
                a aVar = new a();
                config.h(new e(0, aVar, config));
                return aVar;
            }
        }

        public a() {
            q qVarW = q.W();
            Intrinsics.checkNotNullExpressionValue(qVarW, "create(...)");
            this.f1126a = qVarW;
        }

        @Override // androidx.camera.core.G
        @NotNull
        public final p b() {
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull Config config) {
        this(config, false);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    private f(Config config, boolean z10) {
        this.f1124P = config;
    }

    @Override // androidx.camera.core.impl.t
    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final Config getF1124P() {
        return this.f1124P;
    }
}
