package androidx.camera.camera2.impl;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/D0;", "Landroidx/camera/camera2/pipe/t$a;", "", "timeLimitNs", "Lkotlin/Function1;", "LE/x;", "", "checker", "<init>", "(JLkotlin/jvm/functions/Function1;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D0 implements androidx.camera.camera2.pipe.t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<E.x, Boolean> f11734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C3304t f11735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile Long f11736d;

    /* JADX WARN: Multi-variable type inference failed */
    public D0(long j10, @NotNull Function1<? super E.x, Boolean> checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        this.f11733a = j10;
        this.f11734b = checker;
        this.f11735c = C3279g.b();
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void u(@NotNull E.L requestMetadata, long j10, @NotNull C1386n totalCaptureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        if (this.f11735c.B0() || this.f11735c.isCancelled()) {
            return;
        }
        C1388o c1388o = totalCaptureResult.f13001c;
        CaptureResult.Key SENSOR_TIMESTAMP = CaptureResult.SENSOR_TIMESTAMP;
        Intrinsics.checkNotNullExpressionValue(SENSOR_TIMESTAMP, "SENSOR_TIMESTAMP");
        Long l9 = (Long) c1388o.f0(SENSOR_TIMESTAMP);
        if (l9 != null && this.f11736d == null) {
            this.f11736d = l9;
        }
        Long l10 = this.f11736d;
        if (this.f11733a == 0 || l10 == null || l9 == null || l9.longValue() - l10.longValue() <= this.f11733a) {
            if (this.f11734b.invoke(totalCaptureResult).booleanValue()) {
                this.f11735c.W(totalCaptureResult);
                return;
            }
            return;
        }
        this.f11735c.W(null);
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Wait for capture result timeout, current: " + l9.longValue() + " first: " + l10.longValue());
        }
    }
}
