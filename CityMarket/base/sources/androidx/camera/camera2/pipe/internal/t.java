package androidx.camera.camera2.pipe.internal;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OutputMatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u001b\b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/internal/t;", "", "", "initialOffset", "errorDelta", "<init>", "(JJ)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f13282c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final t f13283d = new t(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.e<Long> f13285b;

    /* JADX INFO: compiled from: OutputMatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/internal/t$a;", "", "<init>", "()V", "", "NS_PER_SECOND", "J", "ERROR_DETECTION_FPS", "DEFAULT_ERROR_NS", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public t(long j10, long j11) {
        this.f13284a = j11;
        this.f13285b = p300se.b.d(Long.valueOf(j10));
    }

    public /* synthetic */ t(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, j11);
    }

    public final boolean a(long j10, long j11) {
        long jLongValue = this.f13285b.value.longValue();
        long j12 = (j10 - j11) + jLongValue;
        if (j12 == 0) {
            return true;
        }
        long j13 = this.f13284a;
        if (j13 == 0 || j12 >= j13 || j12 <= (-j13)) {
            return false;
        }
        this.f13285b.a(Long.valueOf(jLongValue), Long.valueOf(jLongValue - j12));
        return true;
    }
}
