package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import G.C0628f;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FrameMetadata.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/n;", "LE/x;", "Landroid/hardware/camera2/TotalCaptureResult;", "totalCaptureResult", "LE/p;", "camera", "LE/L;", "requestMetadata", "<init>", "(Landroid/hardware/camera2/TotalCaptureResult;Ljava/lang/String;LE/L;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1386n implements E.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TotalCaptureResult f12999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E.L f13000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1388o f13001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<C0575p, E.y> f13002d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [kotlin.collections.A] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Map<E.p, E.y>] */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.util.ArrayMap] */
    private C1386n(TotalCaptureResult totalCaptureResult, String camera, E.L requestMetadata) {
        Map mapF;
        ?? F8;
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        this.f12999a = totalCaptureResult;
        this.f13000b = requestMetadata;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f13001c = new C1388o(totalCaptureResult, camera, defaultConstructorMarker);
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("physicalCaptureResults");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                int i11 = C1409z.f13117a;
                Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
                mapF = totalCaptureResult.getPhysicalCameraTotalResults();
                Intrinsics.d(mapF, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, android.hardware.camera2.CaptureResult>");
            } else if (i10 >= 28) {
                int i12 = C1403w.f13083a;
                Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
                mapF = totalCaptureResult.getPhysicalCameraResults();
            } else {
                mapF = p174kotlin.collections.I.f();
            }
            if (mapF == null || mapF.isEmpty()) {
                F8 = p174kotlin.collections.I.f();
            } else {
                F8 = new ArrayMap(mapF.size());
                for (Map.Entry entry : mapF.entrySet()) {
                    String str = (String) entry.getKey();
                    C0575p.b(str);
                    F8.put(C0575p.a(str), new C1388o((CaptureResult) entry.getValue(), str, defaultConstructorMarker));
                }
            }
            Trace.endSection();
            this.f13002d = F8;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public /* synthetic */ C1386n(TotalCaptureResult totalCaptureResult, String str, E.L l9, DefaultConstructorMarker defaultConstructorMarker) {
        this(totalCaptureResult, str, l9);
    }

    @Override // E.x
    @NotNull
    public final E.y getMetadata() {
        return this.f13001c;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        boolean zA = Intrinsics.a(type, k10.b(CaptureResult.class));
        T t10 = (T) this.f12999a;
        if (zA) {
            Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.AndroidFrameInfo.unwrapAs");
            return t10;
        }
        if (!Intrinsics.a(type, k10.b(TotalCaptureResult.class)) || t10 == null) {
            return null;
        }
        return t10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FrameInfo(camera: ");
        C1388o c1388o = this.f13001c;
        sb2.append((Object) C0575p.c(c1388o.f13012b));
        sb2.append(", frameNumber: ");
        sb2.append(c1388o.f13011a.getFrameNumber());
        sb2.append(')');
        return sb2.toString();
    }
}
