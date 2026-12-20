package p250pc;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileScannerStartParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ldev/steenbakker/mobile_scanner/objects/MobileScannerStartParameters;", "", "width", "", "height", "naturalDeviceOrientation", "", "sensorOrientation", "", "handlesCropAndRotation", "", "currentTorchState", "id", "", "numberOfCameras", "cameraDirection", "<init>", "(DDLjava/lang/String;IZIJILjava/lang/Integer;)V", "getWidth", "()D", "getHeight", "getNaturalDeviceOrientation", "()Ljava/lang/String;", "getSensorOrientation", "()I", "getHandlesCropAndRotation", "()Z", "getCurrentTorchState", "getId", "()J", "getNumberOfCameras", "getCameraDirection", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f34501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f34502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f34503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f34507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Integer f34509i;

    public a(double d10, double d11, @NotNull String naturalDeviceOrientation, int i10, boolean z10, int i11, long j10, int i12, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(naturalDeviceOrientation, "naturalDeviceOrientation");
        this.f34501a = d10;
        this.f34502b = d11;
        this.f34503c = naturalDeviceOrientation;
        this.f34504d = i10;
        this.f34505e = z10;
        this.f34506f = i11;
        this.f34507g = j10;
        this.f34508h = i12;
        this.f34509i = num;
    }

    public /* synthetic */ a(double d10, double d11, String str, int i10, boolean z10, int i11, long j10, int i12, Integer num, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0.0d : d10, d11, str, i10, z10, i11, j10, i12, num);
    }
}
