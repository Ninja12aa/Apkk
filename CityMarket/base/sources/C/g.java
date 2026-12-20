package C;

import A.C0520e;
import A.C0521f;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p380y.p;
import p380y.r;

/* JADX INFO: compiled from: HighSpeedResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LC/g;", "", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "<init>", "(Landroidx/camera/camera2/pipe/g;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f896f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Range<Integer> f897g = new Range<>(120, 120);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f902e;

    /* JADX INFO: compiled from: HighSpeedResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LC/g$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public g(@NotNull androidx.camera.camera2.pipe.g cameraMetadata) {
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        this.f898a = cameraMetadata;
        final int i10 = 0;
        this.f899b = m.b(new Function0(this) { // from class: C.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f895b;

            {
                this.f895b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                List listH;
                boolean z10 = true;
                g gVar = this.f895b;
                switch (i10) {
                    case 0:
                        androidx.camera.camera2.pipe.g gVar2 = gVar.f898a;
                        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
                        int[] iArr = (int[]) gVar2.l0(REQUEST_AVAILABLE_CAPABILITIES);
                        if (iArr != null) {
                            for (int i11 : iArr) {
                                if (i11 != 9) {
                                }
                            }
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        return Boolean.valueOf(z10);
                    default:
                        g.a aVar = g.f896f;
                        StreamConfigurationMap streamConfigurationMap = ((p) gVar.f901d.getValue()).f37628d.f37629a;
                        Size[] highSpeedVideoSizes = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoSizes() : null;
                        return (highSpeedVideoSizes == null || (listH = C2978n.H(highSpeedVideoSizes)) == null) ? EmptyList.f31207a : listH;
                }
            }
        });
        int i11 = 2;
        this.f900c = m.b(new C0520e(this, i11));
        this.f901d = m.b(new C0521f(this, i11));
        final int i12 = 1;
        this.f902e = m.b(new Function0(this) { // from class: C.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f895b;

            {
                this.f895b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                List listH;
                boolean z10 = true;
                g gVar = this.f895b;
                switch (i12) {
                    case 0:
                        androidx.camera.camera2.pipe.g gVar2 = gVar.f898a;
                        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
                        int[] iArr = (int[]) gVar2.l0(REQUEST_AVAILABLE_CAPABILITIES);
                        if (iArr != null) {
                            for (int i13 : iArr) {
                                if (i13 != 9) {
                                }
                            }
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        return Boolean.valueOf(z10);
                    default:
                        g.a aVar = g.f896f;
                        StreamConfigurationMap streamConfigurationMap = ((p) gVar.f901d.getValue()).f37628d.f37629a;
                        Size[] highSpeedVideoSizes = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoSizes() : null;
                        return (highSpeedVideoSizes == null || (listH = C2978n.H(highSpeedVideoSizes)) == null) ? EmptyList.f31207a : listH;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return EmptyList.f31207a;
        }
        ArrayList arrayListJ0 = CollectionsKt.j0((Collection) CollectionsKt.I(list));
        Iterator it = CollectionsKt.D(list).iterator();
        while (it.hasNext()) {
            arrayListJ0.retainAll((List) it.next());
        }
        return arrayListJ0;
    }

    @Nullable
    public final Range<Integer>[] b(@NotNull List<Size> surfaceSizes) {
        Intrinsics.checkNotNullParameter(surfaceSizes, "surfaceSizes");
        int size = surfaceSizes.size();
        if (1 > size || size >= 3 || CollectionsKt.C(surfaceSizes).size() != 1) {
            return null;
        }
        List<Range<Integer>> listC = c(surfaceSizes.get(0));
        if (listC.isEmpty()) {
            listC = null;
        }
        if (listC == null) {
            return null;
        }
        if (surfaceSizes.size() == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                Range range = (Range) obj;
                if (Intrinsics.a(range.getLower(), range.getUpper())) {
                    arrayList.add(obj);
                }
            }
            listC = arrayList;
        }
        return (Range[]) listC.toArray(new Range[0]);
    }

    public final List<Range<Integer>> c(Size size) {
        Object objA;
        List<Range<Integer>> listI0;
        try {
            Result.a aVar = Result.f10350b;
            p pVar = (p) this.f901d.getValue();
            pVar.getClass();
            Intrinsics.checkNotNullParameter(size, "size");
            r rVar = pVar.f37628d;
            rVar.getClass();
            Intrinsics.checkNotNullParameter(size, "size");
            StreamConfigurationMap streamConfigurationMap = rVar.f37629a;
            objA = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoFpsRangesFor(size) : null;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        Range[] rangeArr = (Range[]) (objA instanceof Result.b ? null : objA);
        return (rangeArr == null || (listI0 = CollectionsKt.i0(C2978n.t(rangeArr))) == null) ? EmptyList.f31207a : listI0;
    }
}
