package androidx.camera.camera2.adapter;

import A.A;
import A.C;
import A.C0527l;
import A.F;
import C.e;
import C.g;
import D0.f;
import O.C0960k;
import O.K;
import O.M;
import O.N;
import O.n0;
import O.o0;
import O.p0;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.adapter.SupportedSurfaceCombination;
import androidx.camera.camera2.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1315g0;
import androidx.camera.camera2.pipe.internal.j;
import androidx.camera.core.featuregroup.impl.UseCaseType;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Result;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptyMap;
import p174kotlin.collections.I;
import p174kotlin.collections.l;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;
import p364x.x;
import p380y.p;

/* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0012²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/camera/camera2/adapter/SupportedSurfaceCombination;", "", "Landroid/content/Context;", "context", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "LO/M;", "encoderProfilesProvider", "Landroidx/camera/core/featuregroup/impl/a;", "featureCombinationQuery", "<init>", "(Landroid/content/Context;Landroidx/camera/camera2/pipe/g;LO/M;Landroidx/camera/core/featuregroup/impl/a;)V", "c", "a", "CheckingMethod", "b", "", "isSupported", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SupportedSurfaceCombination {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public static final b f11542D = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public final F f11543A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NotNull
    public final e f11544B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NotNull
    public final g f11545C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f11546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final M f11547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.core.featuregroup.impl.a f11548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f11549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f11551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f11552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayList f11553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList f11554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ArrayList f11555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final ArrayList f11556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f11557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final ArrayList f11558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final ArrayList f11559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f11560o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f11561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f11562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f11563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f11564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f11565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f11566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C0960k f11567v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final ArrayList f11568w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final p f11569x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final C1315g0 f11570y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final C f11571z;

    /* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/adapter/SupportedSurfaceCombination$CheckingMethod;", "", "<init>", "(Ljava/lang/String;I)V", "WITHOUT_FEATURE_COMBO", "WITH_FEATURE_COMBO", "WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CheckingMethod {
        WITHOUT_FEATURE_COMBO,
        WITH_FEATURE_COMBO,
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<CheckingMethod> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/adapter/SupportedSurfaceCombination$a;", "", "", "Landroid/util/Size;", "bestSizes", "bestSizesForStreamUseCase", "", "maxFpsForBestSizes", "maxFpsForStreamUseCase", "maxFpsForAllSizes", "<init>", "(Ljava/util/List;Ljava/util/List;III)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<Size> f11572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final List<Size> f11573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11575d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11576e;

        public a(@NotNull List<Size> bestSizes, @Nullable List<Size> list, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(bestSizes, "bestSizes");
            this.f11572a = bestSizes;
            this.f11573b = list;
            this.f11574c = i10;
            this.f11575d = i11;
            this.f11576e = i12;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f11572a, aVar.f11572a) && Intrinsics.a(this.f11573b, aVar.f11573b) && this.f11574c == aVar.f11574c && this.f11575d == aVar.f11575d && this.f11576e == aVar.f11576e;
        }

        public final int hashCode() {
            int iHashCode = this.f11572a.hashCode() * 31;
            List<Size> list = this.f11573b;
            return Integer.hashCode(this.f11576e) + h.e(this.f11575d, h.e(this.f11574c, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BestSizesAndMaxFpsForConfigs(bestSizes=");
            sb2.append(this.f11572a);
            sb2.append(", bestSizesForStreamUseCase=");
            sb2.append(this.f11573b);
            sb2.append(", maxFpsForBestSizes=");
            sb2.append(this.f11574c);
            sb2.append(", maxFpsForStreamUseCase=");
            sb2.append(this.f11575d);
            sb2.append(", maxFpsForAllSizes=");
            return j.o(sb2, this.f11576e, ')');
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/adapter/SupportedSurfaceCombination$b;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/camera/camera2/adapter/SupportedSurfaceCombination$c;", "", "", "cameraMode", "requiredMaxBitDepth", "", "hasVideoCapture", "Landroidx/camera/core/impl/stabilization/VideoStabilization;", "videoStabilization", "isUltraHdrOn", "isHighSpeedOn", "isFeatureComboInvocation", "requiresFeatureComboQuery", "Landroid/util/Range;", "targetFpsRange", "isStrictFpsRequired", "<init>", "(IIZLandroidx/camera/core/impl/stabilization/VideoStabilization;ZZZZLandroid/util/Range;Z)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f11579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final VideoStabilization f11580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f11581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f11582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f11583g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f11584h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final Range<Integer> f11585i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f11586j;

        public c(int i10, int i11, boolean z10, @NotNull VideoStabilization videoStabilization, boolean z11, boolean z12, boolean z13, boolean z14, @NotNull Range<Integer> targetFpsRange, boolean z15) {
            Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
            Intrinsics.checkNotNullParameter(targetFpsRange, "targetFpsRange");
            this.f11577a = i10;
            this.f11578b = i11;
            this.f11579c = z10;
            this.f11580d = videoStabilization;
            this.f11581e = z11;
            this.f11582f = z12;
            this.f11583g = z13;
            this.f11584h = z14;
            this.f11585i = targetFpsRange;
            this.f11586j = z15;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ c(int i10, int i11, boolean z10, VideoStabilization videoStabilization, boolean z11, boolean z12, boolean z13, boolean z14, Range range, boolean z15, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            Range range2;
            boolean z16 = (i12 & 4) != 0 ? false : z10;
            VideoStabilization videoStabilization2 = (i12 & 8) != 0 ? VideoStabilization.UNSPECIFIED : videoStabilization;
            boolean z17 = (i12 & 16) != 0 ? false : z11;
            boolean z18 = (i12 & 32) != 0 ? false : z12;
            boolean z19 = (i12 & 64) != 0 ? false : z13;
            boolean z20 = (i12 & 128) != 0 ? false : z14;
            if ((i12 & 256) != 0) {
                Range<Integer> FRAME_RATE_RANGE_UNSPECIFIED = u.f13788a;
                Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
                range2 = FRAME_RATE_RANGE_UNSPECIFIED;
            } else {
                range2 = range;
            }
            this(i10, i11, z16, videoStabilization2, z17, z18, z19, z20, range2, (i12 & 512) != 0 ? false : z15);
        }

        public static c a(c cVar, boolean z10, Range range, int i10) {
            if ((i10 & 256) != 0) {
                range = cVar.f11585i;
            }
            Range targetFpsRange = range;
            VideoStabilization videoStabilization = cVar.f11580d;
            Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
            Intrinsics.checkNotNullParameter(targetFpsRange, "targetFpsRange");
            return new c(cVar.f11577a, cVar.f11578b, cVar.f11579c, videoStabilization, cVar.f11581e, cVar.f11582f, cVar.f11583g, z10, targetFpsRange, cVar.f11586j);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f11577a == cVar.f11577a && this.f11578b == cVar.f11578b && this.f11579c == cVar.f11579c && this.f11580d == cVar.f11580d && this.f11581e == cVar.f11581e && this.f11582f == cVar.f11582f && this.f11583g == cVar.f11583g && this.f11584h == cVar.f11584h && Intrinsics.a(this.f11585i, cVar.f11585i) && this.f11586j == cVar.f11586j;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f11586j) + ((this.f11585i.hashCode() + h.f(h.f(h.f(h.f((this.f11580d.hashCode() + h.f(h.e(this.f11578b, Integer.hashCode(this.f11577a) * 31, 31), 31, this.f11579c)) * 31, 31, this.f11581e), 31, this.f11582f), 31, this.f11583g), 31, this.f11584h)) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FeatureSettings(cameraMode=");
            sb2.append(this.f11577a);
            sb2.append(", requiredMaxBitDepth=");
            sb2.append(this.f11578b);
            sb2.append(", hasVideoCapture=");
            sb2.append(this.f11579c);
            sb2.append(", videoStabilization=");
            sb2.append(this.f11580d);
            sb2.append(", isUltraHdrOn=");
            sb2.append(this.f11581e);
            sb2.append(", isHighSpeedOn=");
            sb2.append(this.f11582f);
            sb2.append(", isFeatureComboInvocation=");
            sb2.append(this.f11583g);
            sb2.append(", requiresFeatureComboQuery=");
            sb2.append(this.f11584h);
            sb2.append(", targetFpsRange=");
            sb2.append(this.f11585i);
            sb2.append(", isStrictFpsRequired=");
            return i.j(sb2, this.f11586j, ')');
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.kt */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11587a;

        static {
            int[] iArr = new int[CheckingMethod.values().length];
            try {
                iArr[CheckingMethod.WITHOUT_FEATURE_COMBO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckingMethod.WITH_FEATURE_COMBO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckingMethod.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11587a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x038f  */
    public SupportedSurfaceCombination(@NotNull Context context, @NotNull androidx.camera.camera2.pipe.g cameraMetadata, @NotNull M encoderProfilesProvider, @NotNull androidx.camera.core.featuregroup.impl.a featureCombinationQuery) {
        List listC;
        ArrayList arrayList;
        EmptyList emptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        Intrinsics.checkNotNullParameter(encoderProfilesProvider, "encoderProfilesProvider");
        Intrinsics.checkNotNullParameter(featureCombinationQuery, "featureCombinationQuery");
        this.f11546a = cameraMetadata;
        this.f11547b = encoderProfilesProvider;
        this.f11548c = featureCombinationQuery;
        String cameraId = cameraMetadata.getF12756a();
        this.f11549d = cameraId;
        CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
        Integer num = (Integer) cameraMetadata.l0(INFO_SUPPORTED_HARDWARE_LEVEL);
        int iIntValue = num != null ? num.intValue() : 2;
        this.f11550e = iIntValue;
        ArrayList arrayList2 = new ArrayList();
        this.f11551f = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f11552g = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.f11553h = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        this.f11554i = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        this.f11555j = arrayList6;
        this.f11556k = new ArrayList();
        this.f11557l = new LinkedHashMap();
        ArrayList arrayList7 = new ArrayList();
        this.f11558m = arrayList7;
        this.f11559n = new ArrayList();
        androidx.camera.camera2.pipe.g.f13131T2.getClass();
        boolean zB = androidx.camera.camera2.pipe.g.a.b(cameraMetadata);
        this.f11565t = zB;
        this.f11568w = new ArrayList();
        this.f11569x = l();
        C0527l c0527l = new C0527l();
        this.f11570y = C1315g0.f12178g.a(context);
        this.f11571z = new C();
        this.f11543A = new F();
        e eVar = new e(cameraMetadata);
        this.f11544B = eVar;
        this.f11545C = new g(cameraMetadata);
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        int[] iArr = (int[]) cameraMetadata.l0(REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            this.f11560o = C2978n.o(iArr, 3);
            this.f11561p = C2978n.o(iArr, 6);
            this.f11564s = C2978n.o(iArr, 16);
            this.f11566u = C2978n.o(iArr, 1);
        }
        boolean z10 = this.f11560o;
        boolean z11 = this.f11561p;
        x xVar = x.f37291a;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        n0 n0Var = new n0();
        SurfaceConfig.a aVar = SurfaceConfig.f13671e;
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        n0 n0VarG = p246p8.a.g(n0Var, SurfaceConfig.a.b(aVar, configType, configSize), arrayList9, n0Var);
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.JPEG;
        n0 n0VarG2 = p246p8.a.g(n0VarG, SurfaceConfig.a.b(aVar, configType2, configSize), arrayList9, n0VarG);
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        n0 n0VarG3 = p246p8.a.g(n0VarG2, SurfaceConfig.a.b(aVar, configType3, configSize), arrayList9, n0VarG2);
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        h.j(n0VarG3, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType2, configSize);
        n0 n0VarF = i.f(arrayList9, n0VarG3);
        h.j(n0VarF, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType2, configSize);
        n0 n0VarF2 = i.f(arrayList9, n0VarF);
        h.j(n0VarF2, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize2);
        n0 n0VarF3 = i.f(arrayList9, n0VarF2);
        h.j(n0VarF3, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize2);
        n0 n0VarF4 = i.f(arrayList9, n0VarF3);
        h.j(n0VarF4, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize2);
        n0VarF4.a(SurfaceConfig.a.b(aVar, configType2, configSize));
        arrayList9.add(n0VarF4);
        arrayList8.addAll(arrayList9);
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 3 || iIntValue == 4) {
            ArrayList arrayList10 = new ArrayList();
            n0 n0Var2 = new n0();
            n0Var2.a(SurfaceConfig.a.b(aVar, configType, configSize2));
            SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
            n0 n0VarG4 = p246p8.a.g(n0Var2, SurfaceConfig.a.b(aVar, configType, configSize3), arrayList10, n0Var2);
            h.j(n0VarG4, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize3);
            n0 n0VarF5 = i.f(arrayList10, n0VarG4);
            h.j(n0VarF5, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize3);
            n0 n0VarF6 = i.f(arrayList10, n0VarF5);
            h.j(n0VarF6, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize3);
            n0 n0VarG5 = p246p8.a.g(n0VarF6, SurfaceConfig.a.b(aVar, configType2, configSize3), arrayList10, n0VarF6);
            h.j(n0VarG5, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize3);
            n0 n0VarG6 = p246p8.a.g(n0VarG5, SurfaceConfig.a.b(aVar, configType2, configSize3), arrayList10, n0VarG5);
            h.j(n0VarG6, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize2);
            n0VarG6.a(SurfaceConfig.a.b(aVar, configType2, configSize));
            arrayList10.add(n0VarG6);
            arrayList8.addAll(arrayList10);
        }
        if (iIntValue == 1 || iIntValue == 3) {
            ArrayList arrayList11 = new ArrayList();
            n0 n0Var3 = new n0();
            h.j(n0Var3, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize);
            n0 n0VarF7 = i.f(arrayList11, n0Var3);
            h.j(n0VarF7, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize);
            n0 n0VarF8 = i.f(arrayList11, n0VarF7);
            h.j(n0VarF8, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize);
            n0 n0VarF9 = i.f(arrayList11, n0VarF8);
            h.j(n0VarF9, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize2);
            n0 n0VarG7 = p246p8.a.g(n0VarF9, SurfaceConfig.a.b(aVar, configType2, configSize), arrayList11, n0VarF9);
            SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.VGA;
            h.j(n0VarG7, SurfaceConfig.a.b(aVar, configType3, configSize4), aVar, configType, configSize2);
            n0 n0VarG8 = p246p8.a.g(n0VarG7, SurfaceConfig.a.b(aVar, configType3, configSize), arrayList11, n0VarG7);
            h.j(n0VarG8, SurfaceConfig.a.b(aVar, configType3, configSize4), aVar, configType3, configSize2);
            n0VarG8.a(SurfaceConfig.a.b(aVar, configType3, configSize));
            arrayList11.add(n0VarG8);
            arrayList8.addAll(arrayList11);
        }
        if (z10) {
            ArrayList arrayList12 = new ArrayList();
            n0 n0Var4 = new n0();
            SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.RAW;
            n0 n0VarG9 = p246p8.a.g(n0Var4, SurfaceConfig.a.b(aVar, configType4, configSize), arrayList12, n0Var4);
            h.j(n0VarG9, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType4, configSize);
            n0 n0VarF10 = i.f(arrayList12, n0VarG9);
            h.j(n0VarF10, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType4, configSize);
            n0 n0VarF11 = i.f(arrayList12, n0VarF10);
            h.j(n0VarF11, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize2);
            n0 n0VarG10 = p246p8.a.g(n0VarF11, SurfaceConfig.a.b(aVar, configType4, configSize), arrayList12, n0VarF11);
            h.j(n0VarG10, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize2);
            n0 n0VarG11 = p246p8.a.g(n0VarG10, SurfaceConfig.a.b(aVar, configType4, configSize), arrayList12, n0VarG10);
            h.j(n0VarG11, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize2);
            n0 n0VarG12 = p246p8.a.g(n0VarG11, SurfaceConfig.a.b(aVar, configType4, configSize), arrayList12, n0VarG11);
            h.j(n0VarG12, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType2, configSize);
            n0 n0VarG13 = p246p8.a.g(n0VarG12, SurfaceConfig.a.b(aVar, configType4, configSize), arrayList12, n0VarG12);
            h.j(n0VarG13, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType2, configSize);
            n0VarG13.a(SurfaceConfig.a.b(aVar, configType4, configSize));
            arrayList12.add(n0VarG13);
            arrayList8.addAll(arrayList12);
        }
        if (z11 && iIntValue == 0) {
            ArrayList arrayList13 = new ArrayList();
            n0 n0Var5 = new n0();
            h.j(n0Var5, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize);
            n0 n0VarF12 = i.f(arrayList13, n0Var5);
            h.j(n0VarF12, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize);
            n0 n0VarF13 = i.f(arrayList13, n0VarF12);
            h.j(n0VarF13, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize);
            arrayList13.add(n0VarF13);
            arrayList8.addAll(arrayList13);
        }
        if (iIntValue == 3) {
            ArrayList arrayList14 = new ArrayList();
            n0 n0Var6 = new n0();
            n0Var6.a(SurfaceConfig.a.b(aVar, configType, configSize2));
            SurfaceConfig.ConfigSize configSize5 = SurfaceConfig.ConfigSize.VGA;
            h.j(n0Var6, SurfaceConfig.a.b(aVar, configType, configSize5), aVar, configType3, configSize);
            SurfaceConfig.ConfigType configType5 = SurfaceConfig.ConfigType.RAW;
            n0 n0VarG14 = p246p8.a.g(n0Var6, SurfaceConfig.a.b(aVar, configType5, configSize), arrayList14, n0Var6);
            h.j(n0VarG14, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize5);
            h.j(n0VarG14, SurfaceConfig.a.b(aVar, configType2, configSize), aVar, configType5, configSize);
            arrayList14.add(n0VarG14);
            arrayList8.addAll(arrayList14);
        }
        arrayList3.addAll(arrayList8);
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (c0527l.f49a != null) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
            String str = Build.DEVICE;
            if ("heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str)) {
                arrayList = new ArrayList();
                listC = arrayList;
                if (Intrinsics.a(cameraId, "1")) {
                    arrayList.add(ExtraSupportedSurfaceCombinationsQuirk.f11623c);
                }
            } else if (ExtraSupportedSurfaceCombinationsQuirk.a.a() || ExtraSupportedSurfaceCombinationsQuirk.a.b()) {
                listC = C2979o.c(ExtraSupportedSurfaceCombinationsQuirk.f11624d);
            } else {
                emptyList = EmptyList.f31207a;
            }
            if (listC == null) {
                listC = arrayList;
                listC = emptyList;
                listC = EmptyList.f31207a;
            }
        } else {
            listC = arrayList;
            listC = emptyList;
            listC = EmptyList.f31207a;
        }
        listC = arrayList;
        listC = emptyList;
        arrayList3.addAll(listC);
        if (this.f11564s) {
            ArrayList arrayList15 = new ArrayList();
            n0 n0Var7 = new n0();
            SurfaceConfig.ConfigSize configSize6 = SurfaceConfig.ConfigSize.ULTRA_MAXIMUM;
            h.j(n0Var7, SurfaceConfig.a.b(aVar, configType3, configSize6), aVar, configType, configSize2);
            SurfaceConfig.ConfigSize configSize7 = SurfaceConfig.ConfigSize.RECORD;
            n0 n0VarG15 = p246p8.a.g(n0Var7, SurfaceConfig.a.b(aVar, configType, configSize7), arrayList15, n0Var7);
            h.j(n0VarG15, SurfaceConfig.a.b(aVar, configType2, configSize6), aVar, configType, configSize2);
            n0 n0VarG16 = p246p8.a.g(n0VarG15, SurfaceConfig.a.b(aVar, configType, configSize7), arrayList15, n0VarG15);
            SurfaceConfig.ConfigType configType6 = SurfaceConfig.ConfigType.RAW;
            h.j(n0VarG16, SurfaceConfig.a.b(aVar, configType6, configSize6), aVar, configType, configSize2);
            n0 n0VarG17 = p246p8.a.g(n0VarG16, SurfaceConfig.a.b(aVar, configType, configSize7), arrayList15, n0VarG16);
            h.j(n0VarG17, SurfaceConfig.a.b(aVar, configType3, configSize6), aVar, configType, configSize2);
            n0 n0VarG18 = p246p8.a.g(n0VarG17, SurfaceConfig.a.b(aVar, configType2, configSize), arrayList15, n0VarG17);
            h.j(n0VarG18, SurfaceConfig.a.b(aVar, configType2, configSize6), aVar, configType, configSize2);
            n0 n0VarG19 = p246p8.a.g(n0VarG18, SurfaceConfig.a.b(aVar, configType2, configSize), arrayList15, n0VarG18);
            h.j(n0VarG19, SurfaceConfig.a.b(aVar, configType6, configSize6), aVar, configType, configSize2);
            n0 n0VarG20 = p246p8.a.g(n0VarG19, SurfaceConfig.a.b(aVar, configType2, configSize), arrayList15, n0VarG19);
            h.j(n0VarG20, SurfaceConfig.a.b(aVar, configType3, configSize6), aVar, configType, configSize2);
            n0 n0VarG21 = p246p8.a.g(n0VarG20, SurfaceConfig.a.b(aVar, configType3, configSize), arrayList15, n0VarG20);
            h.j(n0VarG21, SurfaceConfig.a.b(aVar, configType2, configSize6), aVar, configType, configSize2);
            n0 n0VarG22 = p246p8.a.g(n0VarG21, SurfaceConfig.a.b(aVar, configType3, configSize), arrayList15, n0VarG21);
            h.j(n0VarG22, SurfaceConfig.a.b(aVar, configType6, configSize6), aVar, configType, configSize2);
            n0 n0VarG23 = p246p8.a.g(n0VarG22, SurfaceConfig.a.b(aVar, configType3, configSize), arrayList15, n0VarG22);
            h.j(n0VarG23, SurfaceConfig.a.b(aVar, configType3, configSize6), aVar, configType, configSize2);
            n0 n0VarG24 = p246p8.a.g(n0VarG23, SurfaceConfig.a.b(aVar, configType6, configSize), arrayList15, n0VarG23);
            h.j(n0VarG24, SurfaceConfig.a.b(aVar, configType2, configSize6), aVar, configType, configSize2);
            n0 n0VarG25 = p246p8.a.g(n0VarG24, SurfaceConfig.a.b(aVar, configType6, configSize), arrayList15, n0VarG24);
            h.j(n0VarG25, SurfaceConfig.a.b(aVar, configType6, configSize6), aVar, configType, configSize2);
            n0VarG25.a(SurfaceConfig.a.b(aVar, configType6, configSize));
            arrayList15.add(n0VarG25);
            arrayList5.addAll(arrayList15);
        }
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
        this.f11562q = zHasSystemFeature;
        if (zHasSystemFeature) {
            ArrayList arrayList16 = new ArrayList();
            n0 n0Var8 = new n0();
            SurfaceConfig.ConfigSize configSize8 = SurfaceConfig.ConfigSize.S1440P_4_3;
            n0 n0VarG26 = p246p8.a.g(n0Var8, SurfaceConfig.a.b(aVar, configType3, configSize8), arrayList16, n0Var8);
            n0 n0VarG27 = p246p8.a.g(n0VarG26, SurfaceConfig.a.b(aVar, configType, configSize8), arrayList16, n0VarG26);
            n0 n0VarG28 = p246p8.a.g(n0VarG27, SurfaceConfig.a.b(aVar, configType2, configSize8), arrayList16, n0VarG27);
            SurfaceConfig.ConfigSize configSize9 = SurfaceConfig.ConfigSize.S720P_16_9;
            h.j(n0VarG28, SurfaceConfig.a.b(aVar, configType3, configSize9), aVar, configType2, configSize8);
            n0 n0VarF14 = i.f(arrayList16, n0VarG28);
            h.j(n0VarF14, SurfaceConfig.a.b(aVar, configType, configSize9), aVar, configType2, configSize8);
            n0 n0VarF15 = i.f(arrayList16, n0VarF14);
            h.j(n0VarF15, SurfaceConfig.a.b(aVar, configType3, configSize9), aVar, configType3, configSize8);
            n0 n0VarF16 = i.f(arrayList16, n0VarF15);
            h.j(n0VarF16, SurfaceConfig.a.b(aVar, configType3, configSize9), aVar, configType, configSize8);
            n0 n0VarF17 = i.f(arrayList16, n0VarF16);
            h.j(n0VarF17, SurfaceConfig.a.b(aVar, configType, configSize9), aVar, configType3, configSize8);
            n0 n0VarF18 = i.f(arrayList16, n0VarF17);
            h.j(n0VarF18, SurfaceConfig.a.b(aVar, configType, configSize9), aVar, configType, configSize8);
            arrayList16.add(n0VarF18);
            arrayList2.addAll(arrayList16);
        }
        if (eVar.f891b) {
            n0 n0Var9 = new n0();
            n0Var9.a(SurfaceConfig.a.b(aVar, configType, configSize));
            Unit unit = Unit.f31176a;
            n0 n0Var10 = new n0();
            n0Var10.a(SurfaceConfig.a.b(aVar, configType3, configSize));
            n0 n0Var11 = new n0();
            n0Var11.a(SurfaceConfig.a.b(aVar, configType, configSize2));
            n0Var11.a(SurfaceConfig.a.b(aVar, configType2, configSize));
            n0 n0Var12 = new n0();
            n0Var12.a(SurfaceConfig.a.b(aVar, configType, configSize2));
            n0Var12.a(SurfaceConfig.a.b(aVar, configType3, configSize));
            n0 n0Var13 = new n0();
            n0Var13.a(SurfaceConfig.a.b(aVar, configType3, configSize2));
            n0Var13.a(SurfaceConfig.a.b(aVar, configType3, configSize));
            n0 n0Var14 = new n0();
            n0Var14.a(SurfaceConfig.a.b(aVar, configType, configSize2));
            SurfaceConfig.ConfigSize configSize10 = SurfaceConfig.ConfigSize.RECORD;
            n0Var14.a(SurfaceConfig.a.b(aVar, configType, configSize10));
            n0 n0Var15 = new n0();
            h.j(n0Var15, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize10);
            n0Var15.a(SurfaceConfig.a.b(aVar, configType3, configSize10));
            n0 n0Var16 = new n0();
            h.j(n0Var16, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize10);
            n0Var16.a(SurfaceConfig.a.b(aVar, configType2, configSize10));
            arrayList7.addAll(p174kotlin.collections.p.g(n0Var9, n0Var10, n0Var11, n0Var12, n0Var13, n0Var14, n0Var15, n0Var16));
        }
        if (zB) {
            ArrayList arrayList17 = new ArrayList();
            n0 n0Var17 = new n0();
            SurfaceConfig.ConfigSize configSize11 = SurfaceConfig.ConfigSize.S1440P_4_3;
            n0 n0VarG29 = p246p8.a.g(n0Var17, SurfaceConfig.a.b(aVar, configType, configSize11), arrayList17, n0Var17);
            n0 n0VarG30 = p246p8.a.g(n0VarG29, SurfaceConfig.a.b(aVar, configType3, configSize11), arrayList17, n0VarG29);
            h.j(n0VarG30, SurfaceConfig.a.b(aVar, configType, configSize11), aVar, configType2, configSize);
            n0 n0VarF19 = i.f(arrayList17, n0VarG30);
            h.j(n0VarF19, SurfaceConfig.a.b(aVar, configType3, configSize11), aVar, configType2, configSize);
            n0 n0VarF20 = i.f(arrayList17, n0VarF19);
            h.j(n0VarF20, SurfaceConfig.a.b(aVar, configType, configSize11), aVar, configType3, configSize);
            n0 n0VarF21 = i.f(arrayList17, n0VarF20);
            h.j(n0VarF21, SurfaceConfig.a.b(aVar, configType3, configSize11), aVar, configType3, configSize);
            n0 n0VarF22 = i.f(arrayList17, n0VarF21);
            h.j(n0VarF22, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType, configSize11);
            n0 n0VarF23 = i.f(arrayList17, n0VarF22);
            h.j(n0VarF23, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType, configSize11);
            n0 n0VarF24 = i.f(arrayList17, n0VarF23);
            h.j(n0VarF24, SurfaceConfig.a.b(aVar, configType, configSize2), aVar, configType3, configSize11);
            n0 n0VarF25 = i.f(arrayList17, n0VarF24);
            h.j(n0VarF25, SurfaceConfig.a.b(aVar, configType3, configSize2), aVar, configType3, configSize11);
            arrayList17.add(n0VarF25);
            arrayList6.addAll(arrayList17);
        }
        C.j.f904a.getClass();
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        int i10 = Build.VERSION.SDK_INT;
        boolean z12 = false;
        if (i10 >= 33) {
            CameraCharacteristics.Key SCALER_AVAILABLE_STREAM_USE_CASES = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_STREAM_USE_CASES, "SCALER_AVAILABLE_STREAM_USE_CASES");
            long[] jArr = (long[]) cameraMetadata.l0(SCALER_AVAILABLE_STREAM_USE_CASES);
            z12 = (jArr == null || jArr.length == 0) ? false : true;
        }
        this.f11563r = z12;
        if (z12 && i10 >= 33) {
            x.f37291a.getClass();
            n0 n0Var18 = new n0();
            SurfaceConfig.ConfigSize configSize12 = SurfaceConfig.ConfigSize.S1440P_4_3;
            StreamUseCase streamUseCase = StreamUseCase.PREVIEW_VIDEO_STILL;
            n0Var18.a(SurfaceConfig.a.a(configType, configSize12, streamUseCase));
            Unit unit2 = Unit.f31176a;
            n0 n0Var19 = new n0();
            n0Var19.a(SurfaceConfig.a.a(configType3, configSize12, streamUseCase));
            n0 n0Var20 = new n0();
            SurfaceConfig.ConfigSize configSize13 = SurfaceConfig.ConfigSize.RECORD;
            StreamUseCase streamUseCase2 = StreamUseCase.VIDEO_RECORD;
            n0Var20.a(SurfaceConfig.a.a(configType, configSize13, streamUseCase2));
            n0 n0Var21 = new n0();
            n0Var21.a(SurfaceConfig.a.a(configType3, configSize13, streamUseCase2));
            n0 n0Var22 = new n0();
            StreamUseCase streamUseCase3 = StreamUseCase.STILL_CAPTURE;
            n0Var22.a(SurfaceConfig.a.a(configType2, configSize, streamUseCase3));
            n0 n0Var23 = new n0();
            n0Var23.a(SurfaceConfig.a.a(configType3, configSize, streamUseCase3));
            n0 n0Var24 = new n0();
            StreamUseCase streamUseCase4 = StreamUseCase.PREVIEW;
            n0Var24.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var24.a(SurfaceConfig.a.a(configType2, configSize, streamUseCase3));
            n0 n0Var25 = new n0();
            n0Var25.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var25.a(SurfaceConfig.a.a(configType3, configSize, streamUseCase3));
            n0 n0Var26 = new n0();
            n0Var26.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var26.a(SurfaceConfig.a.a(configType, configSize13, streamUseCase2));
            n0 n0Var27 = new n0();
            n0Var27.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var27.a(SurfaceConfig.a.a(configType3, configSize13, streamUseCase2));
            n0 n0Var28 = new n0();
            n0Var28.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var28.a(SurfaceConfig.a.a(configType3, configSize2, streamUseCase4));
            n0 n0Var29 = new n0();
            n0Var29.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var29.a(SurfaceConfig.a.a(configType, configSize13, streamUseCase2));
            n0Var29.a(SurfaceConfig.a.a(configType2, configSize13, streamUseCase3));
            n0 n0Var30 = new n0();
            n0Var30.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var30.a(SurfaceConfig.a.a(configType3, configSize13, streamUseCase2));
            n0Var30.a(SurfaceConfig.a.a(configType2, configSize13, streamUseCase3));
            n0 n0Var31 = new n0();
            n0Var31.a(SurfaceConfig.a.a(configType, configSize2, streamUseCase4));
            n0Var31.a(SurfaceConfig.a.a(configType3, configSize2, streamUseCase4));
            n0Var31.a(SurfaceConfig.a.a(configType2, configSize, streamUseCase3));
            arrayList4.addAll(p174kotlin.collections.p.g(n0Var18, n0Var19, n0Var20, n0Var21, n0Var22, n0Var23, n0Var24, n0Var25, n0Var26, n0Var27, n0Var28, n0Var29, n0Var30, n0Var31));
        }
        d();
    }

    public static boolean b(SupportedSurfaceCombination supportedSurfaceCombination, c cVar, ArrayList arrayList) {
        EmptyMap emptyMapF = I.f();
        EmptyList emptyList = EmptyList.f31207a;
        return supportedSurfaceCombination.a(cVar, arrayList, emptyMapF, emptyList, emptyList);
    }

    public static Range c(Range range, Range range2, Range range3) {
        Range rangeIntersect = range2.intersect(range);
        Intrinsics.checkNotNullExpressionValue(rangeIntersect, "intersect(...)");
        double dJ = j(rangeIntersect);
        Range rangeIntersect2 = range3.intersect(range);
        Intrinsics.checkNotNullExpressionValue(rangeIntersect2, "intersect(...)");
        double dJ2 = j(rangeIntersect2);
        double dJ3 = dJ2 / ((double) j(range3));
        double dJ4 = dJ / ((double) j(range2));
        if (dJ2 > dJ) {
            if (dJ3 >= 0.5d || dJ3 >= dJ4) {
                return range3;
            }
        } else if (dJ2 == dJ) {
            if (dJ3 > dJ4) {
                return range3;
            }
            if (dJ3 == dJ4 && ((Number) range3.getLower()).intValue() > ((Number) range2.getLower()).intValue()) {
                return range3;
            }
        } else if (dJ4 < 0.5d && dJ3 > dJ4) {
            return range3;
        }
        return range2;
    }

    public static Range e(Range range, int i10, Range[] rangeArr) {
        Range FRAME_RATE_RANGE_UNSPECIFIED = u.f13788a;
        if (Intrinsics.a(range, FRAME_RATE_RANGE_UNSPECIFIED)) {
            Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
            return FRAME_RATE_RANGE_UNSPECIFIED;
        }
        if (rangeArr == null) {
            Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
            return FRAME_RATE_RANGE_UNSPECIFIED;
        }
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        Integer numValueOf = Integer.valueOf(Math.min(((Number) lower).intValue(), i10));
        Object upper = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
        Range range2 = new Range(numValueOf, Integer.valueOf(Math.min(((Number) upper).intValue(), i10)));
        int iJ = 0;
        for (Range range3 : rangeArr) {
            if (i10 >= ((Number) range3.getLower()).intValue()) {
                if (Intrinsics.a(FRAME_RATE_RANGE_UNSPECIFIED, u.f13788a)) {
                    FRAME_RATE_RANGE_UNSPECIFIED = range3;
                }
                if (range3.equals(range2)) {
                    FRAME_RATE_RANGE_UNSPECIFIED = range3;
                    break;
                }
                try {
                    Range rangeIntersect = range3.intersect(range2);
                    Intrinsics.c(rangeIntersect);
                    int iJ2 = j(rangeIntersect);
                    if (iJ == 0) {
                        FRAME_RATE_RANGE_UNSPECIFIED = range3;
                        iJ = iJ2;
                    } else if (iJ2 >= iJ) {
                        Intrinsics.c(FRAME_RATE_RANGE_UNSPECIFIED);
                        FRAME_RATE_RANGE_UNSPECIFIED = c(range2, FRAME_RATE_RANGE_UNSPECIFIED, range3);
                        Range rangeIntersect2 = range2.intersect(FRAME_RATE_RANGE_UNSPECIFIED);
                        Intrinsics.checkNotNullExpressionValue(rangeIntersect2, "intersect(...)");
                        iJ = j(rangeIntersect2);
                    }
                } catch (IllegalArgumentException unused) {
                    if (iJ == 0) {
                        int i11 = i(range3, range2);
                        Intrinsics.c(FRAME_RATE_RANGE_UNSPECIFIED);
                        if (i11 < i(FRAME_RATE_RANGE_UNSPECIFIED, range2) || (i(range3, range2) == i(FRAME_RATE_RANGE_UNSPECIFIED, range2) && (((Number) range3.getLower()).intValue() > ((Number) FRAME_RATE_RANGE_UNSPECIFIED.getUpper()).intValue() || j(range3) < j(FRAME_RATE_RANGE_UNSPECIFIED)))) {
                            FRAME_RATE_RANGE_UNSPECIFIED = range3;
                        }
                    }
                }
            }
        }
        Intrinsics.c(FRAME_RATE_RANGE_UNSPECIFIED);
        return FRAME_RATE_RANGE_UNSPECIFIED;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0012  */
    @Nullable
    public static Size g(@Nullable StreamConfigurationMap streamConfigurationMap, int i10, boolean z10, @Nullable Rational rational) {
        Object objA;
        try {
            Result.a aVar = Result.f10350b;
            if (i10 == 34) {
                if (streamConfigurationMap != null) {
                    objA = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                } else {
                    objA = null;
                }
            } else if (streamConfigurationMap != null) {
                objA = streamConfigurationMap.getOutputSizes(i10);
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        if (objA instanceof Result.b) {
            objA = null;
        }
        Size[] sizeArr = (Size[]) objA;
        if (sizeArr == null) {
            sizeArr = null;
        } else if (rational != null) {
            ArrayList arrayList = new ArrayList();
            for (Size size : sizeArr) {
                if (Q.a.a(rational, size)) {
                    arrayList.add(size);
                }
            }
            sizeArr = (Size[]) arrayList.toArray(new Size[0]);
        }
        if (sizeArr == null || sizeArr.length == 0) {
            return null;
        }
        Q.d dVar = new Q.d();
        Size size2 = (Size) Collections.max(l.b(sizeArr), dVar);
        Size size3 = V.c.f8410a;
        if (z10) {
            Size[] highResolutionOutputSizes = streamConfigurationMap != null ? streamConfigurationMap.getHighResolutionOutputSizes(i10) : null;
            if (highResolutionOutputSizes != null && highResolutionOutputSizes.length != 0) {
                size3 = (Size) Collections.max(l.b(highResolutionOutputSizes), dVar);
            }
        }
        return (Size) Collections.max(p174kotlin.collections.p.g(size2, size3), dVar);
    }

    public static int i(Range range, Range range2) {
        if (range.contains(range2.getUpper()) || range.contains(range2.getLower())) {
            throw new IllegalArgumentException("Ranges must not intersect");
        }
        if (((Number) range.getLower()).intValue() > ((Number) range2.getUpper()).intValue()) {
            int iIntValue = ((Number) range.getLower()).intValue();
            Object upper = range2.getUpper();
            Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
            return iIntValue - ((Number) upper).intValue();
        }
        int iIntValue2 = ((Number) range2.getLower()).intValue();
        Object upper2 = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
        return iIntValue2 - ((Number) upper2).intValue();
    }

    public static int j(Range range) {
        int iIntValue = ((Number) range.getUpper()).intValue();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        return (iIntValue - ((Number) lower).intValue()) + 1;
    }

    public static Range p(Range range, Range range2, boolean z10) {
        Range<Integer> FRAME_RATE_RANGE_UNSPECIFIED = u.f13788a;
        if (Intrinsics.a(range2, FRAME_RATE_RANGE_UNSPECIFIED) && Intrinsics.a(range, FRAME_RATE_RANGE_UNSPECIFIED)) {
            Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
            return FRAME_RATE_RANGE_UNSPECIFIED;
        }
        if (Intrinsics.a(range2, FRAME_RATE_RANGE_UNSPECIFIED)) {
            return range;
        }
        if (Intrinsics.a(range, FRAME_RATE_RANGE_UNSPECIFIED)) {
            return range2;
        }
        if (z10) {
            f.g("All targetFrameRate should be the same if strict fps is required", Intrinsics.a(range, range2));
            return range;
        }
        try {
            Range rangeIntersect = range2.intersect(range);
            Intrinsics.c(rangeIntersect);
            return rangeIntersect;
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean a(@NotNull c featureSettings, @NotNull ArrayList surfaceConfigList, @NotNull Map dynamicRangesBySurfaceConfig, @NotNull List newUseCaseConfigs, @NotNull List useCasesPriorityOrder) {
        ArrayList arrayList;
        List list;
        boolean z10;
        Size resolution;
        Intrinsics.checkNotNullParameter(featureSettings, "featureSettings");
        Intrinsics.checkNotNullParameter(surfaceConfigList, "surfaceConfigList");
        Intrinsics.checkNotNullParameter(dynamicRangesBySurfaceConfig, "dynamicRangesBySurfaceConfig");
        Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
        Intrinsics.checkNotNullParameter(useCasesPriorityOrder, "useCasesPriorityOrder");
        LinkedHashMap linkedHashMap = this.f11557l;
        boolean zContainsKey = linkedHashMap.containsKey(featureSettings);
        VideoStabilization videoStabilization = featureSettings.f11580d;
        boolean z11 = featureSettings.f11584h;
        String str = "Required value was null.";
        if (zContainsKey) {
            Object obj = linkedHashMap.get(featureSettings);
            Intrinsics.c(obj);
            list = (List) obj;
            str = "Required value was null.";
        } else {
            ArrayList arrayList2 = new ArrayList();
            if (z11) {
                x.f37291a.getClass();
                androidx.camera.camera2.pipe.g cameraMetadata = this.f11546a;
                Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
                Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
                ArrayList arrayList3 = new ArrayList();
                if (Build.VERSION.SDK_INT >= 35) {
                    CameraCharacteristics.Key INFO_SESSION_CONFIGURATION_QUERY_VERSION = CameraCharacteristics.INFO_SESSION_CONFIGURATION_QUERY_VERSION;
                    Intrinsics.checkNotNullExpressionValue(INFO_SESSION_CONFIGURATION_QUERY_VERSION, "INFO_SESSION_CONFIGURATION_QUERY_VERSION");
                    Object objL0 = cameraMetadata.l0(INFO_SESSION_CONFIGURATION_QUERY_VERSION);
                    if (objL0 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int iIntValue = ((Number) objL0).intValue();
                    if (iIntValue >= 35 && videoStabilization != VideoStabilization.ON) {
                        arrayList3.addAll((List) x.f37292b.getValue());
                    }
                    if (iIntValue >= 36 && videoStabilization != VideoStabilization.PREVIEW) {
                        arrayList3.addAll((List) x.f37293c.getValue());
                    }
                }
                arrayList2.addAll(arrayList3);
                str = "Required value was null.";
            } else {
                boolean z12 = featureSettings.f11581e;
                int i10 = featureSettings.f11577a;
                if (z12) {
                    ArrayList arrayList4 = this.f11559n;
                    if (arrayList4.isEmpty()) {
                        x xVar = x.f37291a;
                        ArrayList arrayList5 = new ArrayList();
                        n0 n0Var = new n0();
                        SurfaceConfig.a aVar = SurfaceConfig.f13671e;
                        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.JPEG_R;
                        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
                        n0 n0VarG = p246p8.a.g(n0Var, SurfaceConfig.a.b(aVar, configType, configSize), arrayList5, n0Var);
                        h.j(n0VarG, SurfaceConfig.a.b(aVar, SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW), aVar, configType, configSize);
                        arrayList5.add(n0VarG);
                        arrayList4.addAll(arrayList5);
                    }
                    if (i10 == 0) {
                        arrayList2.addAll(arrayList4);
                    }
                } else {
                    str = "Required value was null.";
                    if (featureSettings.f11582f) {
                        ArrayList arrayList6 = this.f11556k;
                        if (arrayList6.isEmpty()) {
                            g gVar = this.f11545C;
                            if (((Boolean) gVar.f899b.getValue()).booleanValue()) {
                                arrayList6.clear();
                                Size maxSupportedSize = (Size) gVar.f900c.getValue();
                                if (maxSupportedSize != null) {
                                    o0 surfaceSizeDefinition = o(34);
                                    x xVar2 = x.f37291a;
                                    Intrinsics.checkNotNullParameter(maxSupportedSize, "maxSupportedSize");
                                    Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
                                    ArrayList arrayList7 = new ArrayList();
                                    SurfaceConfig.a aVar2 = SurfaceConfig.f13671e;
                                    SurfaceConfig.ConfigSource configSource = SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES;
                                    StreamUseCase streamUseCase = SurfaceConfig.f13672f;
                                    aVar2.getClass();
                                    SurfaceConfig surfaceConfigC = SurfaceConfig.a.c(34, maxSupportedSize, surfaceSizeDefinition, 0, configSource, streamUseCase);
                                    n0 n0Var2 = new n0();
                                    n0Var2.a(surfaceConfigC);
                                    arrayList7.add(n0Var2);
                                    n0 n0Var3 = new n0();
                                    n0Var3.a(surfaceConfigC);
                                    n0Var3.a(surfaceConfigC);
                                    arrayList7.add(n0Var3);
                                    arrayList6.addAll(arrayList7);
                                }
                            }
                        }
                        arrayList2.addAll(arrayList6);
                    } else {
                        int i11 = featureSettings.f11578b;
                        if (i11 == 8) {
                            if (i10 != 1) {
                                ArrayList arrayList8 = this.f11552g;
                                if (i10 != 2) {
                                    if (videoStabilization == VideoStabilization.PREVIEW) {
                                        arrayList8 = this.f11555j;
                                    }
                                    arrayList2.addAll(arrayList8);
                                } else {
                                    arrayList2.addAll(this.f11554i);
                                    arrayList2.addAll(arrayList8);
                                }
                            } else {
                                arrayList = this.f11551f;
                            }
                            linkedHashMap.put(featureSettings, arrayList);
                            list = arrayList;
                        } else if (i11 == 10 && i10 == 0) {
                            arrayList2.addAll(this.f11558m);
                        }
                    }
                }
            }
            arrayList = arrayList2;
            linkedHashMap.put(featureSettings, arrayList);
            list = arrayList;
        }
        List list2 = list;
        int i12 = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((n0) it.next()).c(surfaceConfigList) != null) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z10 || !z11) {
            return z10;
        }
        SessionConfig.g gVar2 = new SessionConfig.g();
        Iterator it2 = surfaceConfigList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i13 = i12 + 1;
            if (i12 < 0) {
                p174kotlin.collections.p.l();
                throw null;
            }
            SurfaceConfig surfaceConfig = (SurfaceConfig) next;
            o0 definition = o(surfaceConfig.f13679d);
            Intrinsics.checkNotNullParameter(definition, "definition");
            int[] iArr = SurfaceConfig.b.f13681a;
            SurfaceConfig.ConfigSize configSize2 = surfaceConfig.f13677b;
            int i14 = iArr[configSize2.ordinal()];
            int i15 = surfaceConfig.f13679d;
            switch (i14) {
                case 1:
                    resolution = ((C0960k) definition).f5375c;
                    break;
                case 2:
                    resolution = ((C0960k) definition).f5377e;
                    break;
                case 3:
                    resolution = definition.d().get(Integer.valueOf(i15));
                    break;
                case 4:
                    resolution = ((C0960k) definition).f5378f.get(Integer.valueOf(i15));
                    break;
                case 5:
                    resolution = ((C0960k) definition).f5378f.get(Integer.valueOf(i15));
                    break;
                case 6:
                    resolution = definition.i().get(Integer.valueOf(i15));
                    break;
                case 7:
                    throw new IllegalStateException("Not supported config size");
                default:
                    resolution = configSize2.getRelatedFixedSize();
                    break;
            }
            Intrinsics.c(resolution);
            v vVar = (v) newUseCaseConfigs.get(((Number) useCasesPriorityOrder.get(i12)).intValue());
            androidx.camera.core.featuregroup.impl.a.b bVar = androidx.camera.core.featuregroup.impl.a.f13610a;
            Object obj2 = dynamicRangesBySurfaceConfig.get(surfaceConfig);
            if (obj2 == null) {
                throw new IllegalArgumentException(str);
            }
            androidx.camera.core.F dynamicRange = (androidx.camera.core.F) obj2;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(vVar, "<this>");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
            androidx.camera.core.featuregroup.impl.b bVar2 = new androidx.camera.core.featuregroup.impl.b(resolution, vVar.m());
            UseCaseType.INSTANCE.getClass();
            Class<?> surfaceClass = UseCaseType.Companion.b(vVar).getSurfaceClass();
            if (surfaceClass != null) {
                bVar2.f5303j = surfaceClass;
            }
            SessionConfig.b bVarD = SessionConfig.b.d(vVar, resolution);
            bVarD.b(bVar2, dynamicRange, -1);
            Intrinsics.checkNotNullExpressionValue(bVarD, "addSurface(...)");
            Range<Integer> range = u.f13788a;
            Range<Integer> range2 = featureSettings.f11585i;
            if (Intrinsics.a(range2, range)) {
                range2 = null;
            }
            if (range2 == null) {
                range2 = L.b.f4509e;
            }
            androidx.camera.core.impl.i.a aVar3 = bVarD.f13656b;
            aVar3.getClass();
            Iterator it3 = it2;
            aVar3.f13743b.s(androidx.camera.core.impl.i.f13734j, range2);
            if (videoStabilization == VideoStabilization.PREVIEW) {
                aVar3.getClass();
                aVar3.f13743b.s(v.f13846K, 2);
            } else if (videoStabilization == VideoStabilization.ON) {
                aVar3.getClass();
                aVar3.f13743b.s(v.f13847L, 2);
            }
            gVar2.a(bVarD.c());
            boolean zC = gVar2.c();
            StringBuilder sb2 = new StringBuilder("Cannot create a combined SessionConfig for feature combo after adding ");
            sb2.append(vVar);
            sb2.append(" with ");
            sb2.append(surfaceConfig);
            sb2.append(" due to [");
            sb2.append(!gVar2.f13669m ? "Template is not set" : gVar2.f13668l.toString());
            sb2.append("]; surfaceConfigList = ");
            sb2.append(surfaceConfigList);
            sb2.append(", featureSettings = ");
            sb2.append(featureSettings);
            sb2.append(", newUseCaseConfigs = ");
            sb2.append(newUseCaseConfigs);
            f.g(sb2.toString(), zC);
            i12 = i13;
            it2 = it3;
        }
        SessionConfig sessionConfigB = gVar2.b();
        Intrinsics.checkNotNullExpressionValue(sessionConfigB, "build(...)");
        boolean zA = this.f11548c.a(sessionConfigB);
        List<K> listB = sessionConfigB.b();
        Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
        Iterator<T> it4 = listB.iterator();
        while (it4.hasNext()) {
            ((K) it4.next()).a();
        }
        return zA;
    }

    public final void d() {
        Object objA;
        Size size;
        Size sizeC = this.f11570y.c();
        try {
            Integer.parseInt(this.f11549d);
            Size sizeK = k();
            if (sizeK != null) {
                size = sizeK;
            } else {
                StreamConfigurationMap streamConfigurationMap = this.f11569x.f37628d.f37629a;
                Size size2 = null;
                try {
                    Result.a aVar = Result.f10350b;
                    objA = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(MediaRecorder.class) : null;
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f10350b;
                    objA = q.a(th);
                }
                if (objA instanceof Result.b) {
                    objA = null;
                }
                Size[] sizeArr = (Size[]) objA;
                if (sizeArr != null) {
                    Arrays.sort(sizeArr, new Q.d(true));
                    for (Size size3 : sizeArr) {
                        int width = size3.getWidth();
                        Size size4 = V.c.f8414e;
                        if (width <= size4.getWidth() && size3.getHeight() <= size4.getHeight()) {
                            size2 = size3;
                            break;
                        }
                    }
                }
                if (size2 != null) {
                    size = size2;
                } else {
                    Size RESOLUTION_480P = V.c.f8412c;
                    Intrinsics.checkNotNullExpressionValue(RESOLUTION_480P, "RESOLUTION_480P");
                    size = RESOLUTION_480P;
                }
            }
        } catch (NumberFormatException unused) {
        }
        C0960k c0960k = new C0960k(V.c.f8411b, new LinkedHashMap(), sizeC, new LinkedHashMap(), size, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(c0960k, "create(...)");
        Intrinsics.checkNotNullParameter(c0960k, "<set-?>");
        this.f11567v = c0960k;
    }

    public final int f(int i10, Size size, boolean z10, int i11) {
        long jA;
        int iIntValue = 0;
        if (!z10) {
            p pVarL = l();
            Intrinsics.checkNotNullParameter(size, "size");
            try {
                jA = pVarL.f37628d.a(size, i10);
            } catch (RuntimeException e10) {
                String str = C1306c.f12063a;
                if (h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Unable to get min frame duration for format = " + i10 + " and size = " + size, e10);
                }
                jA = 0;
            }
            if (jA > 0) {
                iIntValue = (int) (1.0E9d / jA);
            } else if (this.f11566u) {
                String str2 = C1306c.f12063a;
                if (h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "minFrameDuration: " + jA + " is invalid for imageFormat = " + i10 + ", size = " + size);
                }
            } else {
                iIntValue = Integer.MAX_VALUE;
            }
        } else {
            if (i10 != 34) {
                throw new IllegalStateException("Check failed.");
            }
            g gVar = this.f11545C;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(size, "size");
            List<Range<Integer>> listC = gVar.c(size);
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC == null) {
                h0.f("HighSpeedResolver", "No supported high speed  fps for " + size);
            } else {
                Iterator<T> it = listC.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer num = (Integer) ((Range) it.next()).getUpper();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((Range) it.next()).getUpper();
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(num, "maxOf(...)");
                iIntValue = num.intValue();
            }
        }
        return Math.min(i11, iIntValue);
    }

    public final List h(c featureSettings, ArrayList arrayList, LinkedHashMap surfaceConfigIndexAttachedSurfaceInfoMap, LinkedHashMap surfaceConfigIndexUseCaseConfigMap) {
        List list;
        C.j.f904a.getClass();
        Intrinsics.checkNotNullParameter(featureSettings, "featureSettings");
        if (featureSettings.f11577a == 0 && featureSettings.f11578b == 8 && !featureSettings.f11582f) {
            Iterator it = this.f11553h.iterator();
            while (it.hasNext()) {
                List surfaceConfigsWithStreamUseCase = ((n0) it.next()).c(arrayList);
                if (surfaceConfigsWithStreamUseCase != null) {
                    C.j.f904a.getClass();
                    Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                    Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                    Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                    int size = surfaceConfigsWithStreamUseCase.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            i10 = 1;
                            break;
                        }
                        long value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i11)).f13678c.getValue();
                        if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i11))) {
                            androidx.camera.core.impl.b bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i11));
                            Intrinsics.c(bVar);
                            UseCaseConfigFactory.CaptureType captureType = bVar.a().size() == 1 ? bVar.a().get(i10) : UseCaseConfigFactory.CaptureType.STREAM_SHARING;
                            Intrinsics.c(captureType);
                            List<UseCaseConfigFactory.CaptureType> listA = bVar.a();
                            Intrinsics.checkNotNullExpressionValue(listA, "getCaptureTypes(...)");
                            if (!C.j.b(captureType, value, listA)) {
                                break;
                            }
                            i11++;
                            i10 = 0;
                        } else {
                            if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i11))) {
                                throw new AssertionError("SurfaceConfig does not map to any use case");
                            }
                            Object obj = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i11));
                            Intrinsics.c(obj);
                            v vVar = (v) obj;
                            UseCaseConfigFactory.CaptureType captureTypeD = vVar.D();
                            Intrinsics.checkNotNullExpressionValue(captureTypeD, "getCaptureType(...)");
                            if (vVar.D() == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
                                list = (List) ((p000a0.f) vVar).a(p000a0.f.f10471Q);
                                Intrinsics.checkNotNullExpressionValue(list, "getCaptureTypes(...)");
                            } else {
                                list = EmptyList.f31207a;
                            }
                            if (!C.j.b(captureTypeD, value, list)) {
                                i10 = 0;
                                break;
                            }
                            i11++;
                            i10 = 0;
                        }
                    }
                    SynchronizedLazyImpl synchronizedLazyImplB = m.b(new B.x(4, this, surfaceConfigsWithStreamUseCase));
                    if (i10 != 0 && ((Boolean) synchronizedLazyImplB.getValue()).booleanValue()) {
                        return surfaceConfigsWithStreamUseCase;
                    }
                }
            }
        }
        return null;
    }

    public final Size k() {
        N nB;
        Iterator it = p174kotlin.collections.p.g(1, 13, 10, 8, 12, 6, 5, 4).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            M m10 = this.f11547b;
            if (m10.a(iIntValue) && (nB = m10.b(iIntValue)) != null) {
                List<N.c> listA = nB.a();
                Intrinsics.checkNotNullExpressionValue(listA, "getVideoProfiles(...)");
                if (!listA.isEmpty()) {
                    N.c cVar = nB.a().get(0);
                    Intrinsics.c(cVar);
                    N.c cVar2 = cVar;
                    return new Size(cVar2.j(), cVar2.g());
                }
            }
        }
        return null;
    }

    public final p l() {
        CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
        androidx.camera.camera2.pipe.g gVar = this.f11546a;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) gVar.l0(SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            return new p(streamConfigurationMap, new A(gVar, streamConfigurationMap));
        }
        throw new IllegalArgumentException("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    public final ArrayList m(int i10, ArrayList arrayList, List list, List list2, ArrayList arrayList2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z10) {
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.b bVar = (androidx.camera.core.impl.b) it.next();
            SurfaceConfig surfaceConfigH = bVar.h();
            Intrinsics.checkNotNullExpressionValue(surfaceConfigH, "getSurfaceConfig(...)");
            arrayList3.add(surfaceConfigH);
            linkedHashMap.put(Integer.valueOf(arrayList3.size() - 1), bVar);
        }
        Iterator it2 = list.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            int i12 = i11 + 1;
            Size size = (Size) it2.next();
            v vVar = (v) list2.get(((Number) arrayList2.get(i11)).intValue());
            int iM = vVar.m();
            StreamUseCase streamUseCaseB = vVar.B();
            Intrinsics.checkNotNullExpressionValue(streamUseCaseB, "getStreamUseCase(...)");
            SurfaceConfig.a aVar = SurfaceConfig.f13671e;
            o0 o0VarO = o(iM);
            SurfaceConfig.ConfigSource configSource = z10 ? SurfaceConfig.ConfigSource.FEATURE_COMBINATION_TABLE : SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES;
            aVar.getClass();
            arrayList3.add(SurfaceConfig.a.c(iM, size, o0VarO, i10, configSource, streamUseCaseB));
            linkedHashMap2.put(Integer.valueOf(arrayList3.size() - 1), vVar);
            i11 = i12;
        }
        return arrayList3;
    }

    @NotNull
    public final o0 n() {
        C0960k c0960k = this.f11567v;
        if (c0960k != null) {
            return c0960k;
        }
        Intrinsics.l("surfaceSizeDefinition");
        throw null;
    }

    @NotNull
    public final o0 o(int i10) {
        Size sizeG;
        ArrayList arrayList = this.f11568w;
        if (!arrayList.contains(Integer.valueOf(i10))) {
            Map<Integer, Size> map = ((C0960k) n()).f5374b;
            Intrinsics.checkNotNullExpressionValue(map, "getS720pSizeMap(...)");
            Size RESOLUTION_720P = V.c.f8413d;
            Intrinsics.checkNotNullExpressionValue(RESOLUTION_720P, "RESOLUTION_720P");
            t(map, RESOLUTION_720P, i10);
            Map<Integer, Size> map2 = ((C0960k) n()).f5376d;
            Intrinsics.checkNotNullExpressionValue(map2, "getS1440pSizeMap(...)");
            Size RESOLUTION_1440P = V.c.f8415f;
            Intrinsics.checkNotNullExpressionValue(RESOLUTION_1440P, "RESOLUTION_1440P");
            t(map2, RESOLUTION_1440P, i10);
            Map<Integer, Size> map3 = ((C0960k) n()).f5378f;
            Intrinsics.checkNotNullExpressionValue(map3, "getMaximumSizeMap(...)");
            s(map3, i10, null);
            Map<Integer, Size> map4 = ((C0960k) n()).f5379g;
            Intrinsics.checkNotNullExpressionValue(map4, "getMaximum4x3SizeMap(...)");
            s(map4, i10, Q.a.f6065a);
            Map<Integer, Size> map5 = ((C0960k) n()).f5380h;
            Intrinsics.checkNotNullExpressionValue(map5, "getMaximum16x9SizeMap(...)");
            s(map5, i10, Q.a.f6067c);
            Map<Integer, Size> map6 = ((C0960k) n()).f5381i;
            Intrinsics.checkNotNullExpressionValue(map6, "getUltraMaximumSizeMap(...)");
            if (Build.VERSION.SDK_INT >= 31 && this.f11564s) {
                CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION, "SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION");
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f11546a.l0(SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION);
                if (streamConfigurationMap != null && (sizeG = g(streamConfigurationMap, i10, true, null)) != null) {
                    map6.put(Integer.valueOf(i10), sizeG);
                }
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return n();
    }

    /* JADX WARN: Code duplicated, block: B:322:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:325:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:333:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:335:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:398:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:400:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:402:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:404:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:406:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:408:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:410:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:475:0x0a02 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:? A[LOOP:15: B:323:0x09ef->B:476:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x0a27 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x0a2d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:? A[LOOP:16: B:331:0x0a0c->B:480:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0c42 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v12 */
    /* JADX WARN: Type inference failed for: r28v13 */
    /* JADX WARN: Type inference failed for: r28v2, types: [int] */
    /* JADX WARN: Type inference failed for: r56v0, types: [java.util.LinkedHashMap] */
    public final p0 q(final c cVar, ArrayList attachedSurfaces, Map map, final List newUseCaseConfigs, final ArrayList arrayList, LinkedHashMap linkedHashMap) {
        String str;
        boolean z10;
        Range<Integer> range;
        g gVar;
        LinkedHashMap linkedHashMap2;
        List list;
        int i10;
        boolean z11;
        int i11;
        LinkedHashMap linkedHashMap3;
        String str2;
        String str3;
        String str4;
        g gVar2;
        LinkedHashMap linkedHashMap4;
        androidx.camera.camera2.pipe.g gVar3;
        String str5;
        boolean z12;
        String str6;
        String str7;
        List surfaceConfigsWithStreamUseCase;
        String str8;
        c cVar2;
        ?? r28;
        int i12;
        a aVar;
        int i13;
        int i14;
        List list2;
        List list3;
        Range<Integer> range2;
        a aVar2;
        androidx.camera.camera2.pipe.g gVar4;
        LinkedHashMap surfaceConfigIndexAttachedSurfaceInfoMap;
        LinkedHashMap surfaceConfigIndexUseCaseConfigMap;
        int size;
        int i15;
        long value;
        v vVar;
        u uVar;
        C1302a c1302aA;
        androidx.camera.core.impl.b bVar;
        C1302a c1302aA2;
        Iterator it;
        Iterator it2;
        long[] jArr;
        int i16;
        int i17;
        Object obj;
        Range<Integer>[] rangeArrB;
        LinkedHashMap linkedHashMap5;
        androidx.camera.core.F f10;
        androidx.camera.core.F fC;
        List list4;
        Rational rational;
        ArrayList<Size> supportedResolutions;
        Size sizeC;
        c featureSettings = cVar;
        Map newUseCaseConfigsSupportedSizeMap = map;
        newUseCaseConfigs = newUseCaseConfigs;
        String str9 = C1306c.f12063a;
        String str10 = "CXCP";
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "resolveSpecsBySettings: featureSettings = " + featureSettings);
        }
        boolean z13 = featureSettings.f11583g;
        String str11 = ". New configs: ";
        String str12 = this.f11549d;
        String str13 = "No supported surface combination is found for camera device - Id : ";
        String str14 = "getStreamUseCase(...)";
        if (z13) {
            str = "CXCP";
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = attachedSurfaces.iterator();
            while (it3.hasNext()) {
                SurfaceConfig surfaceConfigH = ((androidx.camera.core.impl.b) it3.next()).h();
                Intrinsics.checkNotNullExpressionValue(surfaceConfigH, "getSurfaceConfig(...)");
                arrayList2.add(surfaceConfigH);
            }
            Q.d dVar = new Q.d();
            Iterator it4 = map.keySet().iterator();
            while (it4.hasNext()) {
                String str15 = str10;
                v vVar2 = (v) it4.next();
                Iterator it5 = it4;
                List list5 = (List) newUseCaseConfigsSupportedSizeMap.get(vVar2);
                if (list5 == null || list5.isEmpty()) {
                    throw new IllegalArgumentException(("No available output size is found for " + vVar2 + '.').toString());
                }
                Size size2 = (Size) Collections.min(list5, dVar);
                int iM = vVar2.m();
                StreamUseCase streamUseCaseB = vVar2.B();
                Intrinsics.checkNotNullExpressionValue(streamUseCaseB, "getStreamUseCase(...)");
                SurfaceConfig.a aVar3 = SurfaceConfig.f13671e;
                Intrinsics.c(size2);
                o0 o0VarO = o(iM);
                SurfaceConfig.ConfigSource configSource = SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES;
                aVar3.getClass();
                arrayList2.add(SurfaceConfig.a.c(iM, size2, o0VarO, featureSettings.f11577a, configSource, streamUseCaseB));
                dVar = dVar;
                str10 = str15;
                it4 = it5;
            }
            str = str10;
            if (!b(this, featureSettings, arrayList2)) {
                throw new IllegalArgumentException(("No supported surface combination is found for camera device - Id : " + str12 + ". May be attempting to bind too many use cases. Existing surfaces: " + attachedSurfaces + ". New configs: " + newUseCaseConfigs + ". GroupableFeature settings: " + featureSettings + '.').toString());
            }
        }
        Intrinsics.checkNotNullParameter(newUseCaseConfigsSupportedSizeMap, "newUseCaseConfigsSupportedSizeMap");
        Intrinsics.checkNotNullParameter(featureSettings, "featureSettings");
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        Iterator it6 = map.keySet().iterator();
        Map map2 = newUseCaseConfigsSupportedSizeMap;
        while (true) {
            boolean zHasNext = it6.hasNext();
            z10 = featureSettings.f11582f;
            range = featureSettings.f11585i;
            if (!zHasNext) {
                break;
            }
            v vVar3 = (v) it6.next();
            ArrayList arrayList3 = new ArrayList();
            String str16 = str13;
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            Object obj2 = map2.get(vVar3);
            Intrinsics.c(obj2);
            for (Size size3 : (List) obj2) {
                String str17 = str12;
                int iM2 = vVar3.m();
                String str18 = str11;
                int iG = vVar3.G(size3);
                Iterator it7 = it6;
                StreamUseCase streamUseCaseB2 = vVar3.B();
                Intrinsics.checkNotNullExpressionValue(streamUseCaseB2, str14);
                SurfaceConfig.a aVar4 = SurfaceConfig.f13671e;
                o0 o0VarO2 = o(iM2);
                String str19 = str14;
                SurfaceConfig.ConfigSource configSource2 = featureSettings.f11584h ? SurfaceConfig.ConfigSource.FEATURE_COMBINATION_TABLE : SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES;
                aVar4.getClass();
                SurfaceConfig surfaceConfigC = SurfaceConfig.a.c(iM2, size3, o0VarO2, featureSettings.f11577a, configSource2, streamUseCaseB2);
                Range<Integer> range3 = u.f13788a;
                int iF = Intrinsics.a(range, range3) ? Integer.MAX_VALUE : f(iM2, size3, z10, iG);
                SurfaceConfig.ConfigSize configSize = surfaceConfigC.f13677b;
                if (!z13 || (configSize != SurfaceConfig.ConfigSize.NOT_SUPPORT && (Intrinsics.a(range, range3) || iF >= ((Number) range.getUpper()).intValue()))) {
                    Set linkedHashSet = (Set) linkedHashMap7.get(configSize);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        linkedHashMap7.put(configSize, linkedHashSet);
                    }
                    if (!linkedHashSet.contains(Integer.valueOf(iF))) {
                        arrayList3.add(size3);
                        linkedHashSet.add(Integer.valueOf(iF));
                    }
                }
                str12 = str17;
                str11 = str18;
                it6 = it7;
                str14 = str19;
            }
            linkedHashMap6.put(vVar3, arrayList3);
            map2 = map;
            str13 = str16;
        }
        String str20 = str13;
        String str21 = str12;
        String str22 = str11;
        ArrayList sizesList = new ArrayList();
        Iterator it8 = arrayList.iterator();
        while (true) {
            boolean zHasNext2 = it8.hasNext();
            String str23 = "cameraMetadata";
            androidx.camera.camera2.pipe.g cameraMetadata = this.f11546a;
            if (!zHasNext2) {
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                g gVar5 = this.f11545C;
                if (z10) {
                    gVar5.getClass();
                    Intrinsics.checkNotNullParameter(sizesList, "sizesList");
                    if (sizesList.isEmpty()) {
                        list4 = EmptyList.f31207a;
                        gVar = gVar5;
                        linkedHashMap2 = linkedHashMap9;
                    } else {
                        List listA = g.a(sizesList);
                        ArrayList arrayList4 = new ArrayList(p174kotlin.collections.q.m(listA, 10));
                        Iterator it9 = listA.iterator();
                        while (it9.hasNext()) {
                            Size size4 = (Size) it9.next();
                            Iterator it10 = it9;
                            int size5 = sizesList.size();
                            g gVar6 = gVar5;
                            ArrayList arrayList5 = new ArrayList(size5);
                            LinkedHashMap linkedHashMap10 = linkedHashMap9;
                            for (int i18 = 0; i18 < size5; i18++) {
                                arrayList5.add(size4);
                            }
                            arrayList4.add(arrayList5);
                            it9 = it10;
                            gVar5 = gVar6;
                            linkedHashMap9 = linkedHashMap10;
                        }
                        gVar = gVar5;
                        linkedHashMap2 = linkedHashMap9;
                        list4 = arrayList4;
                    }
                    list = list4;
                } else {
                    gVar = gVar5;
                    linkedHashMap2 = linkedHashMap9;
                    Iterator it11 = sizesList.iterator();
                    int size6 = 1;
                    while (it11.hasNext()) {
                        size6 *= ((List) it11.next()).size();
                    }
                    if (size6 == 0) {
                        throw new IllegalArgumentException("Failed to find supported resolutions.");
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (int i19 = 0; i19 < size6; i19++) {
                        arrayList6.add(new ArrayList());
                    }
                    int size7 = size6 / ((List) sizesList.get(0)).size();
                    int size8 = sizesList.size();
                    int i20 = size6;
                    int i21 = 0;
                    while (i21 < size8) {
                        int i22 = size8;
                        List list6 = (List) sizesList.get(i21);
                        androidx.camera.camera2.pipe.g gVar7 = cameraMetadata;
                        int i23 = 0;
                        while (i23 < size6) {
                            ((List) arrayList6.get(i23)).add(list6.get((i23 % i20) / size7));
                            i23++;
                            arrayList6 = arrayList6;
                            size6 = size6;
                        }
                        ArrayList arrayList7 = arrayList6;
                        int i24 = size6;
                        if (i21 < sizesList.size() - 1) {
                            i20 = size7;
                            size7 /= ((List) sizesList.get(i21 + 1)).size();
                        }
                        i21++;
                        cameraMetadata = gVar7;
                        size8 = i22;
                        arrayList6 = arrayList7;
                        size6 = i24;
                    }
                    list = arrayList6;
                }
                androidx.camera.camera2.pipe.g gVar8 = cameraMetadata;
                C.j.f904a.getClass();
                String str24 = "attachedSurfaces";
                Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
                Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
                Iterator it12 = attachedSurfaces.iterator();
                while (true) {
                    if (!it12.hasNext()) {
                        i10 = 0;
                        Iterator it13 = newUseCaseConfigs.iterator();
                        while (true) {
                            if (!it13.hasNext()) {
                                z11 = false;
                                break;
                            }
                            v vVar4 = (v) it13.next();
                            UseCaseConfigFactory.CaptureType captureTypeD = vVar4.D();
                            Intrinsics.checkNotNullExpressionValue(captureTypeD, "getCaptureType(...)");
                            if (C.j.c(vVar4, captureTypeD)) {
                            }
                        }
                    } else {
                        androidx.camera.core.impl.b bVar2 = (androidx.camera.core.impl.b) it12.next();
                        List<UseCaseConfigFactory.CaptureType> listA2 = bVar2.a();
                        Intrinsics.checkNotNullExpressionValue(listA2, "getCaptureTypes(...)");
                        i10 = 0;
                        UseCaseConfigFactory.CaptureType captureType = listA2.get(0);
                        Config configE = bVar2.e();
                        Intrinsics.c(configE);
                        Intrinsics.c(captureType);
                        if (C.j.c(configE, captureType)) {
                        }
                    }
                    z11 = true;
                    break;
                }
                if (!this.f11563r || z11) {
                    i11 = i10;
                    linkedHashMap3 = linkedHashMap8;
                    str2 = "cameraMetadata";
                    str3 = str20;
                    str4 = str21;
                    gVar2 = gVar;
                    linkedHashMap4 = linkedHashMap2;
                    gVar3 = gVar8;
                    str5 = str22;
                    z12 = z13;
                    str6 = "attachedSurfaces";
                    str7 = str;
                    surfaceConfigsWithStreamUseCase = null;
                } else {
                    Iterator it14 = list.iterator();
                    List listH = null;
                    while (true) {
                        if (!it14.hasNext()) {
                            i11 = i10;
                            linkedHashMap3 = linkedHashMap8;
                            str2 = str23;
                            str3 = str20;
                            str4 = str21;
                            gVar2 = gVar;
                            linkedHashMap4 = linkedHashMap2;
                            gVar3 = gVar8;
                            str5 = str22;
                            z12 = z13;
                            str6 = str24;
                            str7 = str;
                            break;
                        }
                        str3 = str20;
                        gVar2 = gVar;
                        i11 = i10;
                        str4 = str21;
                        gVar3 = gVar8;
                        str5 = str22;
                        z12 = z13;
                        linkedHashMap3 = linkedHashMap8;
                        str2 = str23;
                        str6 = str24;
                        str7 = str;
                        linkedHashMap4 = linkedHashMap2;
                        listH = h(featureSettings, m(featureSettings.f11577a, attachedSurfaces, (List) it14.next(), newUseCaseConfigs, arrayList, linkedHashMap8, linkedHashMap2, false), linkedHashMap3, linkedHashMap4);
                        if (listH != null) {
                            break;
                        }
                        linkedHashMap3.clear();
                        linkedHashMap4.clear();
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap8 = linkedHashMap3;
                        str = str7;
                        i10 = i11;
                        z13 = z12;
                        str24 = str6;
                        str20 = str3;
                        gVar = gVar2;
                        str21 = str4;
                        str22 = str5;
                        gVar8 = gVar3;
                        str23 = str2;
                    }
                    String str25 = C1306c.f12063a;
                    if (h0.e(3, str7)) {
                        Log.d(C1306c.f12063a, "orderedSurfaceConfigListForStreamUseCase = " + listH);
                    }
                    surfaceConfigsWithStreamUseCase = listH;
                }
                Iterator it15 = attachedSurfaces.iterator();
                int iMin = Integer.MAX_VALUE;
                while (it15.hasNext()) {
                    androidx.camera.core.impl.b bVar3 = (androidx.camera.core.impl.b) it15.next();
                    int iD = bVar3.d();
                    Size sizeG = bVar3.g();
                    Intrinsics.checkNotNullExpressionValue(sizeG, "getSize(...)");
                    iMin = Math.min(iMin, f(iD, sizeG, z10, bVar3.b()));
                }
                Iterator it16 = list.iterator();
                int i25 = i11;
                int i26 = i25;
                int i27 = Integer.MAX_VALUE;
                int i28 = Integer.MAX_VALUE;
                List list7 = null;
                List list8 = null;
                while (true) {
                    if (!it16.hasNext()) {
                        str8 = "Required value was null.";
                        surfaceConfigsWithStreamUseCase = surfaceConfigsWithStreamUseCase;
                        linkedHashMap4 = linkedHashMap4;
                        cVar2 = featureSettings;
                        linkedHashMap3 = linkedHashMap3;
                        range = range;
                        r28 = z10 ? 1 : 0;
                        str7 = str7;
                        i12 = Integer.MAX_VALUE;
                        aVar = null;
                        i13 = i28;
                        i14 = i27;
                        list2 = list7;
                        list3 = list8;
                        break;
                    }
                    List<Size> list9 = (List) it16.next();
                    LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                    boolean z14 = featureSettings.f11584h;
                    int i29 = featureSettings.f11577a;
                    LinkedHashMap linkedHashMap13 = linkedHashMap12;
                    LinkedHashMap linkedHashMap14 = linkedHashMap11;
                    linkedHashMap3 = linkedHashMap3;
                    str7 = str7;
                    int i30 = i27;
                    int i31 = i28;
                    int i32 = iMin;
                    surfaceConfigsWithStreamUseCase = surfaceConfigsWithStreamUseCase;
                    linkedHashMap4 = linkedHashMap4;
                    final ArrayList arrayListM = m(i29, attachedSurfaces, list9, newUseCaseConfigs, arrayList, linkedHashMap14, linkedHashMap13, z14);
                    int iMin2 = i32;
                    int i33 = i11;
                    for (Size size9 : list9) {
                        v vVar5 = (v) newUseCaseConfigs.get(((Number) arrayList.get(i33)).intValue());
                        iMin2 = Math.min(iMin2, f(vVar5.m(), size9, z10, vVar5.G(size9)));
                        i33++;
                    }
                    int i34 = (Intrinsics.a(range, u.f13788a) || iMin2 >= i32 || iMin2 >= ((Number) range.getUpper()).intValue()) ? 1 : i11;
                    final LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                    int i35 = i11;
                    boolean z15 = z10;
                    for (Object obj3 : arrayListM) {
                        int i36 = i35 + 1;
                        if (i35 < 0) {
                            p174kotlin.collections.p.l();
                            throw null;
                        }
                        SurfaceConfig surfaceConfig = (SurfaceConfig) obj3;
                        int i37 = i32;
                        LinkedHashMap linkedHashMap16 = linkedHashMap14;
                        androidx.camera.core.impl.b bVar4 = (androidx.camera.core.impl.b) linkedHashMap16.get(Integer.valueOf(i35));
                        if (bVar4 == null || (fC = bVar4.c()) == null) {
                            linkedHashMap5 = linkedHashMap13;
                            Object obj4 = linkedHashMap.get(linkedHashMap5.get(Integer.valueOf(i35)));
                            if (obj4 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            f10 = (androidx.camera.core.F) obj4;
                        } else {
                            f10 = fC;
                            linkedHashMap5 = linkedHashMap13;
                        }
                        linkedHashMap15.put(surfaceConfig, f10);
                        linkedHashMap13 = linkedHashMap5;
                        z15 = z15;
                        i35 = i36;
                        linkedHashMap14 = linkedHashMap16;
                        i32 = i37;
                    }
                    int i38 = i32;
                    LinkedHashMap linkedHashMap17 = linkedHashMap14;
                    LinkedHashMap linkedHashMap18 = linkedHashMap13;
                    aVar = null;
                    z10 = z15;
                    str8 = "Required value was null.";
                    range = range;
                    i12 = Integer.MAX_VALUE;
                    kotlin.l lVarA = m.a(LazyThreadSafetyMode.NONE, new Function0() { // from class: x.D
                        @Override // p174kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            SupportedSurfaceCombination.b bVar5 = SupportedSurfaceCombination.f11542D;
                            return Boolean.valueOf(this.f37136a.a(cVar, arrayListM, linkedHashMap15, newUseCaseConfigs, arrayList));
                        }
                    });
                    if (i25 == 0 && ((Boolean) lVarA.getValue()).booleanValue()) {
                        if (i31 != Integer.MAX_VALUE && i31 >= iMin2) {
                            i28 = i31;
                        } else {
                            i28 = iMin2;
                            list7 = list9;
                        }
                        if (i34 != 0) {
                            if (i26 != 0) {
                                cVar2 = cVar;
                                i13 = iMin2;
                                list3 = list8;
                                list2 = list9;
                                i14 = i30;
                                surfaceConfigsWithStreamUseCase = surfaceConfigsWithStreamUseCase;
                                r28 = z10;
                                break;
                            }
                            i28 = iMin2;
                            list7 = list9;
                            i25 = 1;
                        }
                        if (surfaceConfigsWithStreamUseCase == 0 && i26 == 0) {
                            cVar2 = cVar;
                            iMin = i38;
                            if (h(cVar2, arrayListM, linkedHashMap17, linkedHashMap18) != null) {
                                if (i30 != Integer.MAX_VALUE && i30 >= iMin2) {
                                    i27 = i30;
                                } else {
                                    i27 = iMin2;
                                    list8 = list9;
                                }
                                if (i34 == 0) {
                                    featureSettings = cVar2;
                                } else {
                                    if (i25 != 0) {
                                        i13 = i28;
                                        i14 = iMin2;
                                        list2 = list7;
                                        list3 = list9;
                                        r28 = z10;
                                        break;
                                    }
                                    newUseCaseConfigs = newUseCaseConfigs;
                                    surfaceConfigsWithStreamUseCase = surfaceConfigsWithStreamUseCase;
                                    featureSettings = cVar2;
                                    i27 = iMin2;
                                    list8 = list9;
                                    i26 = 1;
                                }
                            } else {
                                featureSettings = cVar2;
                                i27 = i30;
                            }
                        } else {
                            cVar2 = cVar;
                            iMin = i38;
                            featureSettings = cVar2;
                            i27 = i30;
                        }
                    } else {
                        i28 = i31;
                    }
                    if (surfaceConfigsWithStreamUseCase == 0) {
                    }
                    cVar2 = cVar;
                    iMin = i38;
                    featureSettings = cVar2;
                    i27 = i30;
                }
                if (list2 == null) {
                    aVar2 = aVar;
                    range2 = range;
                } else {
                    if (z12) {
                        range2 = range;
                        if (!Intrinsics.a(range2, u.f13788a) && (i13 == i12 || i13 < ((Number) range2.getUpper()).intValue())) {
                            aVar2 = aVar;
                        }
                    } else {
                        range2 = range;
                    }
                    aVar2 = new a(list2, list3, i13, i14, Integer.MAX_VALUE);
                }
                if (aVar2 == null) {
                    StringBuilder sbQ = C1443e.q(str3, str4, " and Hardware level: ");
                    sbQ.append(this.f11550e);
                    sbQ.append(". May be the specified resolution is too large and not supported. Existing surfaces: ");
                    sbQ.append(attachedSurfaces);
                    sbQ.append(str5);
                    sbQ.append(newUseCaseConfigs);
                    sbQ.append('.');
                    throw new IllegalArgumentException(sbQ.toString().toString());
                }
                String str26 = C1306c.f12063a;
                if (h0.e(3, str7)) {
                    Log.d(C1306c.f12063a, "resolveSpecsBySettings: bestSizesAndFps = " + aVar2);
                }
                LinkedHashMap suggestedStreamSpecMap = new LinkedHashMap();
                Range<Integer> rangeE = u.f13788a;
                boolean zA = Intrinsics.a(range2, rangeE);
                int i39 = aVar2.f11574c;
                List<Size> list10 = aVar2.f11572a;
                if (zA) {
                    g gVar9 = gVar2;
                    gVar4 = gVar3;
                    if (r28 != 0) {
                        Range<Integer>[] rangeArrB2 = gVar9.b(list10);
                        g.f896f.getClass();
                        rangeE = e(g.f897g, i39, rangeArrB2);
                    }
                } else {
                    if (r28 != 0) {
                        rangeArrB = gVar2.b(list10);
                        gVar4 = gVar3;
                    } else {
                        CameraCharacteristics.Key CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES, "CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES");
                        gVar4 = gVar3;
                        rangeArrB = (Range[]) gVar4.l0(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    }
                    Range<Integer> rangeE2 = e(range2, i39, rangeArrB);
                    if ((z12 || cVar2.f11586j) && !Intrinsics.a(rangeE2, range2)) {
                        StringBuilder sb2 = new StringBuilder("Target FPS range ");
                        sb2.append(range2);
                        sb2.append(" is not supported. Max FPS supported by the calculated best combination: ");
                        sb2.append(i39);
                        sb2.append(". Calculated best FPS range for device: ");
                        sb2.append(rangeE2);
                        sb2.append(". Device supported FPS ranges: ");
                        String string = Arrays.toString(rangeArrB);
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        sb2.append(string);
                        sb2.append('.');
                        throw new IllegalArgumentException(sb2.toString().toString());
                    }
                    rangeE = rangeE2;
                }
                Iterator it17 = newUseCaseConfigs.iterator();
                int i40 = i11;
                while (it17.hasNext()) {
                    int i41 = i40 + 1;
                    v useCaseConfig = (v) it17.next();
                    androidx.camera.core.impl.f.b bVarA = u.a(list10.get(arrayList.indexOf(Integer.valueOf(i40))));
                    bVarA.f13720d = Integer.valueOf((int) r28);
                    Object obj5 = linkedHashMap.get(useCaseConfig);
                    if (obj5 == null) {
                        throw new IllegalStateException(str8);
                    }
                    bVarA.f13719c = (androidx.camera.core.F) obj5;
                    C.j.f904a.getClass();
                    Intrinsics.checkNotNullParameter(useCaseConfig, "useCaseConfig");
                    androidx.camera.core.impl.q qVarW = androidx.camera.core.impl.q.W();
                    Iterator it18 = it17;
                    Intrinsics.checkNotNullExpressionValue(qVarW, "create(...)");
                    androidx.camera.core.impl.d dVar2 = C1302a.f12031U;
                    if (useCaseConfig.b(dVar2)) {
                        qVarW.s(dVar2, useCaseConfig.a(dVar2));
                    }
                    androidx.camera.core.impl.d dVar3 = v.f13843H;
                    if (useCaseConfig.b(dVar3)) {
                        qVarW.s(dVar3, useCaseConfig.a(dVar3));
                    }
                    androidx.camera.core.impl.d dVar4 = androidx.camera.core.impl.m.f13758Q;
                    if (useCaseConfig.b(dVar4)) {
                        qVarW.s(dVar4, useCaseConfig.a(dVar4));
                    }
                    androidx.camera.core.impl.d dVar5 = n.f13770l;
                    if (useCaseConfig.b(dVar5)) {
                        qVarW.s(dVar5, useCaseConfig.a(dVar5));
                    }
                    bVarA.f13722f = new C1302a(qVarW);
                    bVarA.f13723g = Boolean.valueOf(cVar2.f11579c);
                    Intrinsics.checkNotNullExpressionValue(bVarA, "setZslDisabled(...)");
                    if (!Intrinsics.a(rangeE, u.f13788a)) {
                        if (rangeE == null) {
                            throw new NullPointerException("Null expectedFrameRateRange");
                        }
                        bVarA.f13721e = rangeE;
                    }
                    suggestedStreamSpecMap.put(useCaseConfig, bVarA.a());
                    it17 = it18;
                    i40 = i41;
                }
                String str27 = str8;
                LinkedHashMap attachedSurfaceStreamSpecMap = new LinkedHashMap();
                if (surfaceConfigsWithStreamUseCase != null && i39 == aVar2.f11575d) {
                    int size10 = list10.size();
                    List<Size> list11 = aVar2.f11573b;
                    Intrinsics.c(list11);
                    if (size10 == list11.size()) {
                        ArrayList<Pair> arrayListN0 = CollectionsKt.n0(list10, list11);
                        if (arrayListN0.isEmpty()) {
                            C.j.f904a.getClass();
                            Intrinsics.checkNotNullParameter(gVar4, str2);
                            Intrinsics.checkNotNullParameter(attachedSurfaces, str6);
                            Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                            Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                            if (Build.VERSION.SDK_INT < 33) {
                                C.j.f904a.getClass();
                                Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                size = surfaceConfigsWithStreamUseCase.size();
                                for (i15 = i11; i15 < size; i15++) {
                                    value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                    if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                        bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                        Intrinsics.c(bVar);
                                        Config configE2 = bVar.e();
                                        Intrinsics.c(configE2);
                                        c1302aA2 = C.j.a(configE2, Long.valueOf(value));
                                        if (c1302aA2 != null) {
                                            attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                        }
                                    } else {
                                        if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                            throw new AssertionError("SurfaceConfig does not map to any use case");
                                        }
                                        Object obj6 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                        Intrinsics.c(obj6);
                                        vVar = (v) obj6;
                                        uVar = (u) suggestedStreamSpecMap.get(vVar);
                                        Intrinsics.c(uVar);
                                        Config configD = uVar.d();
                                        Intrinsics.c(configD);
                                        c1302aA = C.j.a(configD, Long.valueOf(value));
                                        if (c1302aA != null) {
                                            androidx.camera.core.impl.f.b bVarI = uVar.i();
                                            bVarI.f13722f = c1302aA;
                                            androidx.camera.core.impl.f fVarA = bVarI.a();
                                            Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
                                            suggestedStreamSpecMap.put(vVar, fVarA);
                                        }
                                    }
                                }
                            } else {
                                ArrayList<v> arrayList8 = new ArrayList(suggestedStreamSpecMap.keySet());
                                it = attachedSurfaces.iterator();
                                while (it.hasNext()) {
                                    if (((androidx.camera.core.impl.b) it.next()).e() != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                }
                                it2 = arrayList8.iterator();
                                while (it2.hasNext()) {
                                    obj = suggestedStreamSpecMap.get((v) it2.next());
                                    if (obj != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                    if (((u) obj).d() != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                }
                                CameraCharacteristics.Key SCALER_AVAILABLE_STREAM_USE_CASES = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                                Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_STREAM_USE_CASES, "SCALER_AVAILABLE_STREAM_USE_CASES");
                                jArr = (long[]) gVar4.l0(SCALER_AVAILABLE_STREAM_USE_CASES);
                                if (jArr != null || jArr.length == 0) {
                                    C.j.f904a.getClass();
                                    Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                    Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                    surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                    surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                    Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                    size = surfaceConfigsWithStreamUseCase.size();
                                    while (i15 < size) {
                                        value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                        if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                            bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(bVar);
                                            Config configE3 = bVar.e();
                                            Intrinsics.c(configE3);
                                            c1302aA2 = C.j.a(configE3, Long.valueOf(value));
                                            if (c1302aA2 != null) {
                                                attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                            }
                                        } else {
                                            if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                                throw new AssertionError("SurfaceConfig does not map to any use case");
                                            }
                                            Object obj7 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(obj7);
                                            vVar = (v) obj7;
                                            uVar = (u) suggestedStreamSpecMap.get(vVar);
                                            Intrinsics.c(uVar);
                                            Config configD2 = uVar.d();
                                            Intrinsics.c(configD2);
                                            c1302aA = C.j.a(configD2, Long.valueOf(value));
                                            if (c1302aA != null) {
                                                androidx.camera.core.impl.f.b bVarI2 = uVar.i();
                                                bVarI2.f13722f = c1302aA;
                                                androidx.camera.core.impl.f fVarA2 = bVarI2.a();
                                                Intrinsics.checkNotNullExpressionValue(fVarA2, "build(...)");
                                                suggestedStreamSpecMap.put(vVar, fVarA2);
                                            }
                                        }
                                    }
                                } else {
                                    HashSet hashSet = new HashSet();
                                    int length = jArr.length;
                                    for (int i42 = i11; i42 < length; i42++) {
                                        hashSet.add(Long.valueOf(jArr[i42]));
                                    }
                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                    Iterator it19 = attachedSurfaces.iterator();
                                    if (it19.hasNext()) {
                                        androidx.camera.core.impl.b bVar5 = (androidx.camera.core.impl.b) it19.next();
                                        Config configE4 = bVar5.e();
                                        Intrinsics.c(configE4);
                                        androidx.camera.core.impl.d dVar6 = C1302a.f12031U;
                                        if (configE4.b(dVar6)) {
                                            Config configE5 = bVar5.e();
                                            Intrinsics.c(configE5);
                                            Object objA = configE5.a(dVar6);
                                            Intrinsics.c(objA);
                                            if (((Number) objA).longValue() == 0) {
                                                i16 = i11;
                                                i17 = 1;
                                            } else {
                                                i17 = i11;
                                                i16 = 1;
                                            }
                                        } else {
                                            i16 = i11;
                                            i17 = 1;
                                        }
                                    } else {
                                        i16 = i11;
                                        i17 = i16;
                                    }
                                    Iterator it20 = arrayList8.iterator();
                                    while (it20.hasNext()) {
                                        v vVar6 = (v) it20.next();
                                        androidx.camera.core.impl.d dVar7 = C1302a.f12031U;
                                        it20 = it20;
                                        if (vVar6.b(dVar7)) {
                                            Object objA2 = vVar6.a(dVar7);
                                            Intrinsics.c(objA2);
                                            long jLongValue = ((Number) objA2).longValue();
                                            if (jLongValue == 0) {
                                                if (i16 != 0) {
                                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                                }
                                                i17 = 1;
                                            } else {
                                                if (i17 != 0) {
                                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                                }
                                                linkedHashSet2.add(Long.valueOf(jLongValue));
                                                i16 = 1;
                                            }
                                        } else {
                                            if (i16 != 0) {
                                                throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                            }
                                            i17 = 1;
                                        }
                                    }
                                    if (i17 == 0) {
                                        Iterator it21 = linkedHashSet2.iterator();
                                        do {
                                            if (!it21.hasNext()) {
                                                Iterator it22 = attachedSurfaces.iterator();
                                                while (it22.hasNext()) {
                                                    androidx.camera.core.impl.b bVar6 = (androidx.camera.core.impl.b) it22.next();
                                                    Config configE6 = bVar6.e();
                                                    Intrinsics.c(configE6);
                                                    C1302a c1302aA3 = C.j.a(configE6, (Long) configE6.a(C1302a.f12031U));
                                                    if (c1302aA3 != null) {
                                                        attachedSurfaceStreamSpecMap.put(bVar6, bVar6.k(c1302aA3));
                                                    }
                                                }
                                                for (v vVar7 : arrayList8) {
                                                    u uVar2 = (u) suggestedStreamSpecMap.get(vVar7);
                                                    Intrinsics.c(uVar2);
                                                    Config configD3 = uVar2.d();
                                                    Intrinsics.c(configD3);
                                                    C1302a c1302aA4 = C.j.a(configD3, (Long) configD3.a(C1302a.f12031U));
                                                    if (c1302aA4 != null) {
                                                        androidx.camera.core.impl.f.b bVarI3 = uVar2.i();
                                                        bVarI3.f13722f = c1302aA4;
                                                        suggestedStreamSpecMap.put(vVar7, bVarI3.a());
                                                    }
                                                }
                                            }
                                        } while (hashSet.contains(Long.valueOf(((Number) it21.next()).longValue())));
                                        C.j.f904a.getClass();
                                        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                        surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                        surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                        size = surfaceConfigsWithStreamUseCase.size();
                                        while (i15 < size) {
                                            value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                                bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                                Intrinsics.c(bVar);
                                                Config configE7 = bVar.e();
                                                Intrinsics.c(configE7);
                                                c1302aA2 = C.j.a(configE7, Long.valueOf(value));
                                                if (c1302aA2 != null) {
                                                    attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                                }
                                            } else {
                                                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                                    throw new AssertionError("SurfaceConfig does not map to any use case");
                                                }
                                                Object obj8 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                                Intrinsics.c(obj8);
                                                vVar = (v) obj8;
                                                uVar = (u) suggestedStreamSpecMap.get(vVar);
                                                Intrinsics.c(uVar);
                                                Config configD4 = uVar.d();
                                                Intrinsics.c(configD4);
                                                c1302aA = C.j.a(configD4, Long.valueOf(value));
                                                if (c1302aA != null) {
                                                    androidx.camera.core.impl.f.b bVarI4 = uVar.i();
                                                    bVarI4.f13722f = c1302aA;
                                                    androidx.camera.core.impl.f fVarA3 = bVarI4.a();
                                                    Intrinsics.checkNotNullExpressionValue(fVarA3, "build(...)");
                                                    suggestedStreamSpecMap.put(vVar, fVarA3);
                                                }
                                            }
                                        }
                                    } else {
                                        C.j.f904a.getClass();
                                        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                        surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                        surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                        size = surfaceConfigsWithStreamUseCase.size();
                                        while (i15 < size) {
                                            value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                                bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                                Intrinsics.c(bVar);
                                                Config configE8 = bVar.e();
                                                Intrinsics.c(configE8);
                                                c1302aA2 = C.j.a(configE8, Long.valueOf(value));
                                                if (c1302aA2 != null) {
                                                    attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                                }
                                            } else {
                                                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                                    throw new AssertionError("SurfaceConfig does not map to any use case");
                                                }
                                                Object obj9 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                                Intrinsics.c(obj9);
                                                vVar = (v) obj9;
                                                uVar = (u) suggestedStreamSpecMap.get(vVar);
                                                Intrinsics.c(uVar);
                                                Config configD5 = uVar.d();
                                                Intrinsics.c(configD5);
                                                c1302aA = C.j.a(configD5, Long.valueOf(value));
                                                if (c1302aA != null) {
                                                    androidx.camera.core.impl.f.b bVarI5 = uVar.i();
                                                    bVarI5.f13722f = c1302aA;
                                                    androidx.camera.core.impl.f fVarA4 = bVarI5.a();
                                                    Intrinsics.checkNotNullExpressionValue(fVarA4, "build(...)");
                                                    suggestedStreamSpecMap.put(vVar, fVarA4);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            for (Pair pair : arrayListN0) {
                                if (!Intrinsics.a(pair.f31174a, pair.f31175b)) {
                                }
                            }
                            C.j.f904a.getClass();
                            Intrinsics.checkNotNullParameter(gVar4, str2);
                            Intrinsics.checkNotNullParameter(attachedSurfaces, str6);
                            Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                            Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                            if (Build.VERSION.SDK_INT < 33) {
                                C.j.f904a.getClass();
                                Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                size = surfaceConfigsWithStreamUseCase.size();
                                while (i15 < size) {
                                    value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                    if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                        bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                        Intrinsics.c(bVar);
                                        Config configE9 = bVar.e();
                                        Intrinsics.c(configE9);
                                        c1302aA2 = C.j.a(configE9, Long.valueOf(value));
                                        if (c1302aA2 != null) {
                                            attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                        }
                                    } else {
                                        if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                            throw new AssertionError("SurfaceConfig does not map to any use case");
                                        }
                                        Object obj10 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                        Intrinsics.c(obj10);
                                        vVar = (v) obj10;
                                        uVar = (u) suggestedStreamSpecMap.get(vVar);
                                        Intrinsics.c(uVar);
                                        Config configD6 = uVar.d();
                                        Intrinsics.c(configD6);
                                        c1302aA = C.j.a(configD6, Long.valueOf(value));
                                        if (c1302aA != null) {
                                            androidx.camera.core.impl.f.b bVarI6 = uVar.i();
                                            bVarI6.f13722f = c1302aA;
                                            androidx.camera.core.impl.f fVarA5 = bVarI6.a();
                                            Intrinsics.checkNotNullExpressionValue(fVarA5, "build(...)");
                                            suggestedStreamSpecMap.put(vVar, fVarA5);
                                        }
                                    }
                                }
                            } else {
                                ArrayList<v> arrayList9 = new ArrayList(suggestedStreamSpecMap.keySet());
                                it = attachedSurfaces.iterator();
                                while (it.hasNext()) {
                                    if (((androidx.camera.core.impl.b) it.next()).e() != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                }
                                it2 = arrayList9.iterator();
                                while (it2.hasNext()) {
                                    obj = suggestedStreamSpecMap.get((v) it2.next());
                                    if (obj != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                    if (((u) obj).d() != null) {
                                        throw new IllegalStateException(str27);
                                    }
                                }
                                CameraCharacteristics.Key SCALER_AVAILABLE_STREAM_USE_CASES2 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                                Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_STREAM_USE_CASES2, "SCALER_AVAILABLE_STREAM_USE_CASES");
                                jArr = (long[]) gVar4.l0(SCALER_AVAILABLE_STREAM_USE_CASES2);
                                if (jArr != null) {
                                    C.j.f904a.getClass();
                                    Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                    Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                    surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                    surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                    Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                    size = surfaceConfigsWithStreamUseCase.size();
                                    while (i15 < size) {
                                        value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                        if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                            bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(bVar);
                                            Config configE10 = bVar.e();
                                            Intrinsics.c(configE10);
                                            c1302aA2 = C.j.a(configE10, Long.valueOf(value));
                                            if (c1302aA2 != null) {
                                                attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                            }
                                        } else {
                                            if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                                throw new AssertionError("SurfaceConfig does not map to any use case");
                                            }
                                            Object obj11 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(obj11);
                                            vVar = (v) obj11;
                                            uVar = (u) suggestedStreamSpecMap.get(vVar);
                                            Intrinsics.c(uVar);
                                            Config configD7 = uVar.d();
                                            Intrinsics.c(configD7);
                                            c1302aA = C.j.a(configD7, Long.valueOf(value));
                                            if (c1302aA != null) {
                                                androidx.camera.core.impl.f.b bVarI7 = uVar.i();
                                                bVarI7.f13722f = c1302aA;
                                                androidx.camera.core.impl.f fVarA6 = bVarI7.a();
                                                Intrinsics.checkNotNullExpressionValue(fVarA6, "build(...)");
                                                suggestedStreamSpecMap.put(vVar, fVarA6);
                                            }
                                        }
                                    }
                                } else {
                                    C.j.f904a.getClass();
                                    Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
                                    Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
                                    surfaceConfigIndexAttachedSurfaceInfoMap = linkedHashMap3;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
                                    surfaceConfigIndexUseCaseConfigMap = linkedHashMap4;
                                    Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
                                    Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
                                    size = surfaceConfigsWithStreamUseCase.size();
                                    while (i15 < size) {
                                        value = ((SurfaceConfig) surfaceConfigsWithStreamUseCase.get(i15)).f13678c.getValue();
                                        if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i15))) {
                                            bVar = (androidx.camera.core.impl.b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(bVar);
                                            Config configE11 = bVar.e();
                                            Intrinsics.c(configE11);
                                            c1302aA2 = C.j.a(configE11, Long.valueOf(value));
                                            if (c1302aA2 != null) {
                                                attachedSurfaceStreamSpecMap.put(bVar, bVar.k(c1302aA2));
                                            }
                                        } else {
                                            if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i15))) {
                                                throw new AssertionError("SurfaceConfig does not map to any use case");
                                            }
                                            Object obj12 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i15));
                                            Intrinsics.c(obj12);
                                            vVar = (v) obj12;
                                            uVar = (u) suggestedStreamSpecMap.get(vVar);
                                            Intrinsics.c(uVar);
                                            Config configD8 = uVar.d();
                                            Intrinsics.c(configD8);
                                            c1302aA = C.j.a(configD8, Long.valueOf(value));
                                            if (c1302aA != null) {
                                                androidx.camera.core.impl.f.b bVarI8 = uVar.i();
                                                bVarI8.f13722f = c1302aA;
                                                androidx.camera.core.impl.f fVarA7 = bVarI8.a();
                                                Intrinsics.checkNotNullExpressionValue(fVarA7, "build(...)");
                                                suggestedStreamSpecMap.put(vVar, fVarA7);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new p0(suggestedStreamSpecMap, attachedSurfaceStreamSpecMap, aVar2.f11576e);
            }
            int iIntValue = ((Number) it8.next()).intValue();
            Object obj13 = linkedHashMap6.get(newUseCaseConfigs.get(iIntValue));
            Intrinsics.c(obj13);
            List<Size> sizeList = (List) obj13;
            int iM3 = ((v) newUseCaseConfigs.get(iIntValue)).m();
            Intrinsics.checkNotNullParameter(sizeList, "sizeList");
            F f11 = this.f11543A;
            f11.getClass();
            Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
            p streamConfigurationMapCompat = this.f11569x;
            Intrinsics.checkNotNullParameter(streamConfigurationMapCompat, "streamConfigurationMapCompat");
            androidx.camera.camera2.compat.quirk.a aVar5 = new androidx.camera.camera2.compat.quirk.a(cameraMetadata, streamConfigurationMapCompat);
            p396z.c.f38130a.getClass();
            char c10 = (((Nexus4AndroidLTargetAspectRatioQuirk) p396z.c.a(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) aVar5.a().b(AspectRatioLegacyApi21Quirk.class)) == null) ? (char) 3 : (char) 2;
            if (c10 == 0) {
                rational = Q.a.f6065a;
            } else if (c10 != 1) {
                if (c10 == 2) {
                    Size size11 = o(256).d().get(256);
                    if (size11 != null) {
                        rational = new Rational(size11.getWidth(), size11.getHeight());
                    }
                } else if (c10 != 3) {
                    throw new AssertionError("Undefined targetAspectRatio: " + f11);
                }
                rational = null;
            } else {
                rational = Q.a.f6067c;
            }
            if (rational == null) {
                supportedResolutions = CollectionsKt.j0(sizeList);
            } else {
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                for (Size size12 : sizeList) {
                    if (Q.a.a(rational, size12)) {
                        arrayList10.add(size12);
                    } else {
                        arrayList11.add(size12);
                    }
                }
                arrayList11.addAll(0, arrayList10);
                supportedResolutions = arrayList11;
            }
            SurfaceConfig.f13671e.getClass();
            SurfaceConfig.ConfigType configType = (SurfaceConfig.ConfigType) SurfaceConfig.f13675i.get(Integer.valueOf(iM3));
            if (configType == null) {
                configType = SurfaceConfig.ConfigType.PRIV;
            }
            C c11 = this.f11571z;
            c11.getClass();
            Intrinsics.checkNotNullParameter(configType, "configType");
            Intrinsics.checkNotNullParameter(supportedResolutions, "supportedResolutions");
            if (c11.f5a != null && (sizeC = ExtraCroppingQuirk.c(configType)) != null) {
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(sizeC);
                for (Size size13 : supportedResolutions) {
                    if (!Intrinsics.a(size13, sizeC)) {
                        arrayList12.add(size13);
                    }
                }
                supportedResolutions = arrayList12;
            }
            sizesList.add(supportedResolutions);
        }
    }

    @NotNull
    public final SurfaceConfig r(int i10, int i11, @NotNull Size size, @NotNull StreamUseCase streamUseCase) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        SurfaceConfig.a aVar = SurfaceConfig.f13671e;
        o0 o0VarO = o(i11);
        SurfaceConfig.ConfigSource configSource = SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES;
        aVar.getClass();
        return SurfaceConfig.a.c(i11, size, o0VarO, i10, configSource, streamUseCase);
    }

    public final void s(Map<Integer, Size> map, int i10, Rational rational) {
        Size sizeG = g(this.f11569x.f37628d.f37629a, i10, true, rational);
        if (sizeG != null) {
            map.put(Integer.valueOf(i10), sizeG);
        }
    }

    public final void t(Map<Integer, Size> map, Size size, int i10) {
        if (this.f11562q) {
            Size sizeG = g(this.f11569x.f37628d.f37629a, i10, false, null);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeG != null) {
                size = (Size) Collections.min(p174kotlin.collections.p.g(size, sizeG), new Q.d());
            }
            map.put(numValueOf, size);
        }
    }

    public final void u(c cVar) {
        String str = "CONCURRENT_CAMERA";
        int i10 = cVar.f11577a;
        String str2 = this.f11549d;
        if (i10 != 0 && cVar.f11581e) {
            StringBuilder sbQ = C1443e.q("Camera device Id is ", str2, ". Ultra HDR is not currently supported in ");
            if (i10 != 1) {
                str = i10 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(p246p8.a.h(str, " camera mode.", sbQ).toString());
        }
        if (i10 != 0 && cVar.f11578b == 10) {
            StringBuilder sbQ2 = C1443e.q("Camera device Id is ", str2, ". 10 bit dynamic range is not currently supported in ");
            if (i10 != 1) {
                str = i10 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(p246p8.a.h(str, " camera mode.", sbQ2).toString());
        }
        boolean z10 = cVar.f11583g;
        if (i10 != 0 && z10) {
            StringBuilder sbQ3 = C1443e.q("Camera device Id is ", str2, ". feature combination is not currently supported in ");
            if (i10 != 1) {
                str = i10 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(p246p8.a.h(str, " camera mode.", sbQ3).toString());
        }
        boolean z11 = cVar.f11582f;
        if (z11 && z10) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z11 && !((Boolean) this.f11545C.f899b.getValue()).booleanValue()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
    }
}
