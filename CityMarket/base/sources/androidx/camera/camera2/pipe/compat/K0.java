package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/pipe/compat/K0;", "Landroidx/camera/camera2/pipe/compat/J0;", "LE/p;", "cameraId", "Landroidx/camera/camera2/pipe/compat/ClosedReason;", "cameraClosedReason", "", "cameraRetryCount", "LG/g;", "cameraRetryDurationNs", "", "cameraException", "cameraOpenDurationNs", "cameraActiveDurationNs", "cameraClosingDurationNs", "LE/n;", "cameraErrorCode", "<init>", "(Ljava/lang/String;Landroidx/camera/camera2/pipe/compat/ClosedReason;Ljava/lang/Integer;LG/g;Ljava/lang/Throwable;LG/g;LG/g;LG/g;LE/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class K0 extends J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ClosedReason f12591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f12592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final G.g f12593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Throwable f12594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final G.g f12595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final G.g f12596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final G.g f12597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final C0573n f12598i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private K0(String cameraId, ClosedReason cameraClosedReason, Integer num, G.g gVar, Throwable th, G.g gVar2, G.g gVar3, G.g gVar4, C0573n c0573n) {
        super(null);
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraClosedReason, "cameraClosedReason");
        this.f12590a = cameraId;
        this.f12591b = cameraClosedReason;
        this.f12592c = num;
        this.f12593d = gVar;
        this.f12594e = th;
        this.f12595f = gVar2;
        this.f12596g = gVar3;
        this.f12597h = gVar4;
        this.f12598i = c0573n;
    }

    public /* synthetic */ K0(String str, ClosedReason closedReason, Integer num, G.g gVar, Throwable th, G.g gVar2, G.g gVar3, G.g gVar4, C0573n c0573n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, closedReason, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : gVar, (i10 & 16) != 0 ? null : th, (i10 & 32) != 0 ? null : gVar2, (i10 & 64) != 0 ? null : gVar3, (i10 & 128) != 0 ? null : gVar4, (i10 & 256) != 0 ? null : c0573n, null);
    }

    public /* synthetic */ K0(String str, ClosedReason closedReason, Integer num, G.g gVar, Throwable th, G.g gVar2, G.g gVar3, G.g gVar4, C0573n c0573n, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, closedReason, num, gVar, th, gVar2, gVar3, gVar4, c0573n);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k10 = (K0) obj;
        String str = k10.f12590a;
        int i10 = C0575p.f1441b;
        return Intrinsics.a(this.f12590a, str) && this.f12591b == k10.f12591b && Intrinsics.a(this.f12592c, k10.f12592c) && Intrinsics.a(this.f12593d, k10.f12593d) && Intrinsics.a(this.f12594e, k10.f12594e) && Intrinsics.a(this.f12595f, k10.f12595f) && Intrinsics.a(this.f12596g, k10.f12596g) && Intrinsics.a(this.f12597h, k10.f12597h) && Intrinsics.a(this.f12598i, k10.f12598i);
    }

    public final int hashCode() {
        int i10 = C0575p.f1441b;
        int iHashCode = (this.f12591b.hashCode() + (this.f12590a.hashCode() * 31)) * 31;
        Integer num = this.f12592c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        G.g gVar = this.f12593d;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : Long.hashCode(gVar.f2337a))) * 31;
        Throwable th = this.f12594e;
        int iHashCode4 = (iHashCode3 + (th == null ? 0 : th.hashCode())) * 31;
        G.g gVar2 = this.f12595f;
        int iHashCode5 = (iHashCode4 + (gVar2 == null ? 0 : Long.hashCode(gVar2.f2337a))) * 31;
        G.g gVar3 = this.f12596g;
        int iHashCode6 = (iHashCode5 + (gVar3 == null ? 0 : Long.hashCode(gVar3.f2337a))) * 31;
        G.g gVar4 = this.f12597h;
        int iHashCode7 = (iHashCode6 + (gVar4 == null ? 0 : Long.hashCode(gVar4.f2337a))) * 31;
        C0573n c0573n = this.f12598i;
        return iHashCode7 + (c0573n != null ? Integer.hashCode(c0573n.f1440a) : 0);
    }

    @NotNull
    public final String toString() {
        return "CameraStateClosed(cameraId=" + ((Object) C0575p.c(this.f12590a)) + ", cameraClosedReason=" + this.f12591b + ", cameraRetryCount=" + this.f12592c + ", cameraRetryDurationNs=" + this.f12593d + ", cameraException=" + this.f12594e + ", cameraOpenDurationNs=" + this.f12595f + ", cameraActiveDurationNs=" + this.f12596g + ", cameraClosingDurationNs=" + this.f12597h + ", cameraErrorCode=" + this.f12598i + ')';
    }
}
