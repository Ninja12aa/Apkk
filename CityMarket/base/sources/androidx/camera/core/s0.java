package androidx.camera.core;

import android.util.Range;
import androidx.camera.core.featuregroup.impl.UseCaseType;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u001d\b\u0016\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0012\"\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/camera/core/s0;", "", "", "Landroidx/camera/core/UseCase;", "useCases", "Landroidx/camera/core/B0;", "viewPort", "Landroidx/camera/core/o;", "effects", "Landroid/util/Range;", "", "frameRateRange", "", "LJ/a;", "requiredFeatureGroup", "preferredFeatureGroup", "<init>", "(Ljava/util/List;Landroidx/camera/core/B0;Ljava/util/List;Landroid/util/Range;Ljava/util/Set;Ljava/util/List;)V", "", "([Landroidx/camera/core/UseCase;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from toString */
    @Nullable
    public final B0 viewPort;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from toString */
    @NotNull
    public final List<AbstractC1428o> effects;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from toString */
    @NotNull
    public final Range<Integer> frameRateRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from toString */
    @NotNull
    public final Set<J.a> requiredFeatureGroup;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from toString */
    @NotNull
    public final List<J.a> preferredFeatureGroup;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<UseCase> f13953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final T.a f13955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final androidx.camera.core.impl.utils.executor.c f13956i;

    /* JADX INFO: compiled from: SessionConfig.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13957a;

        static {
            int[] iArr = new int[FeatureTypeInternal.values().length];
            try {
                iArr[FeatureTypeInternal.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeatureTypeInternal.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeatureTypeInternal.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FeatureTypeInternal.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FeatureTypeInternal.RECORDING_QUALITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13957a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull List<? extends UseCase> useCases) {
        this(useCases, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10) {
        this(useCases, b10, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10, @NotNull List<? extends AbstractC1428o> effects) {
        this(useCases, b10, effects, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10, @NotNull List<? extends AbstractC1428o> effects, @NotNull Range<Integer> frameRateRange) {
        this(useCases, b10, effects, frameRateRange, null, null, 48, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10, @NotNull List<? extends AbstractC1428o> effects, @NotNull Range<Integer> frameRateRange, @NotNull Set<? extends J.a> requiredFeatureGroup) {
        this(useCases, b10, effects, frameRateRange, requiredFeatureGroup, null, 32, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10, @NotNull List<? extends AbstractC1428o> effects, @NotNull Range<Integer> frameRateRange, @NotNull Set<? extends J.a> requiredFeatureGroup, @NotNull List<? extends J.a> preferredFeatureGroup) {
        boolean z10;
        FeatureTypeInternal next;
        String strConcat;
        String str;
        String str2;
        boolean zP;
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
        Intrinsics.checkNotNullParameter(preferredFeatureGroup, "preferredFeatureGroup");
        this.viewPort = b10;
        this.effects = effects;
        this.frameRateRange = frameRateRange;
        this.requiredFeatureGroup = requiredFeatureGroup;
        this.preferredFeatureGroup = preferredFeatureGroup;
        List<UseCase> listC = CollectionsKt.C(useCases);
        this.f13953f = listC;
        this.f13954g = true;
        this.f13955h = new T.a(1);
        androidx.camera.core.impl.utils.executor.c cVarD = androidx.camera.core.impl.utils.executor.a.d();
        Intrinsics.checkNotNullExpressionValue(cVarD, "mainThreadExecutor(...)");
        this.f13956i = cVarD;
        if (getF13954g() && useCases.isEmpty()) {
            throw new IllegalArgumentException("SessionConfig must contain at least one UseCase.");
        }
        if (!Intrinsics.a(frameRateRange, androidx.camera.core.impl.u.f13788a)) {
            Iterator<UseCase> it = listC.iterator();
            while (it.hasNext()) {
                if (it.next().f13573f.P()) {
                    throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                }
            }
        }
        Set<J.a> set = this.requiredFeatureGroup;
        boolean zIsEmpty = set.isEmpty();
        List<J.a> list = this.preferredFeatureGroup;
        if (zIsEmpty && list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(set, 10));
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList.add(((J.a) it2.next()).getF4514c());
        }
        for (FeatureTypeInternal featureTypeInternal : CollectionsKt.C(arrayList)) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (((J.a) obj).getF4514c() == featureTypeInternal) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList2).toString());
            }
        }
        if (CollectionsKt.C(list).size() != list.size()) {
            throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + list + ')').toString());
        }
        LinkedHashSet linkedHashSetL = CollectionsKt.L(set, list);
        if (!linkedHashSetL.isEmpty()) {
            throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + linkedHashSetL).toString());
        }
        for (UseCase useCase : this.f13953f) {
            UseCaseType.INSTANCE.getClass();
            if (UseCaseType.Companion.a(useCase) == UseCaseType.UNDEFINED) {
                throw new IllegalArgumentException((useCase + " is not supported with feature group").toString());
            }
            String str3 = useCase instanceof l0 ? "Preview" : useCase instanceof U ? "ImageCapture" : useCase instanceof L ? "ImageAnalysis" : Q.s.c(useCase) ? "VideoCapture" : "UseCase";
            Intrinsics.checkNotNullParameter(useCase, "<this>");
            Iterator<FeatureTypeInternal> it3 = FeatureTypeInternal.getEntries().iterator();
            do {
                z10 = false;
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                UseCaseType.INSTANCE.getClass();
                int i10 = UseCaseType.Companion.C0179a.f13608b[next.ordinal()];
                if (i10 == 1) {
                    zP = useCase.f13573f.p();
                } else if (i10 == 2) {
                    zP = useCase.f13573f.P();
                } else if (i10 == 3) {
                    zP = useCase.f13573f.b(androidx.camera.core.impl.v.f13846K) || useCase.f13573f.b(androidx.camera.core.impl.v.f13847L);
                } else if (i10 == 4) {
                    zP = useCase.f13573f.b(androidx.camera.core.impl.m.f13762U);
                } else {
                    if (i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zP = Intrinsics.a(useCase.f13573f.e(androidx.camera.core.impl.v.f13848M, Boolean.TRUE), Boolean.FALSE);
                }
            } while (!zP);
            FeatureTypeInternal featureTypeInternal2 = next;
            if (featureTypeInternal2 == null) {
                z10 = true;
            }
            if (!z10) {
                StringBuilder sb2 = new StringBuilder("A ");
                Intrinsics.c(featureTypeInternal2);
                sb2.append(featureTypeInternal2.name());
                sb2.append(" value is set to ");
                sb2.append(str3);
                sb2.append(" despite using feature groups. Do not use APIs like ");
                int[] iArr = a.f13957a;
                int i11 = iArr[featureTypeInternal2.ordinal()];
                if (i11 == 1) {
                    strConcat = str3.concat(".Builder.setDynamicRange");
                } else if (i11 == 2) {
                    strConcat = str3.concat(".Builder.setTargetFrameRateRange");
                } else if (i11 == 3) {
                    strConcat = Q.s.c(useCase) ? str3.concat(".Builder.setVideoStabilizationEnabled") : str3.concat(".Builder.setPreviewStabilizationEnabled");
                } else if (i11 == 4) {
                    strConcat = str3.concat(".Builder.setOutputFormat");
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strConcat = "Recorder.Builder.setQualitySelector";
                }
                sb2.append(strConcat);
                sb2.append(" while using feature groups. If, for example, ");
                int i12 = iArr[featureTypeInternal2.ordinal()];
                if (i12 == 1) {
                    str = "HDR";
                } else if (i12 == 2) {
                    str = "60 FPS";
                } else if (i12 == 3) {
                    str = "stabilization";
                } else if (i12 == 4) {
                    str = "JPEG_R output format";
                } else {
                    if (i12 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "UHD recording quality";
                }
                sb2.append(str);
                sb2.append(" is required, instead set ");
                int i13 = iArr[featureTypeInternal2.ordinal()];
                if (i13 == 1) {
                    str2 = "GroupableFeature.HDR_HLG10";
                } else if (i13 == 2) {
                    str2 = "GroupableFeature.FPS_60";
                } else if (i13 == 3) {
                    str2 = "GroupableFeature.PREVIEW_STABILIZATION";
                } else if (i13 == 4) {
                    str2 = "GroupableFeature.IMAGE_ULTRA_HDR";
                } else {
                    if (i13 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str2 = "GroupableFeatures.UHD_RECORDING";
                }
                throw new IllegalArgumentException(p246p8.a.h(str2, " as either a required or preferred feature.", sb2).toString());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(List list, B0 b10, List list2, Range FRAME_RATE_RANGE_UNSPECIFIED, Set set, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        B0 b11 = (i10 & 2) != 0 ? null : b10;
        List list4 = (i10 & 4) != 0 ? EmptyList.f31207a : list2;
        if ((i10 & 8) != 0) {
            FRAME_RATE_RANGE_UNSPECIFIED = androidx.camera.core.impl.u.f13788a;
            Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
        }
        this(list, b11, list4, FRAME_RATE_RANGE_UNSPECIFIED, (i10 & 16) != 0 ? EmptySet.f31178a : set, (i10 & 32) != 0 ? EmptyList.f31207a : list3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull UseCase... useCases) {
        this(C2978n.H(useCases), null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getF13954g() {
        return this.f13954g;
    }

    @NotNull
    public final String toString() {
        return "SessionConfig@" + Integer.toHexString(System.identityHashCode(this)) + " {useCases=" + this.f13953f + ", frameRateRange=" + this.frameRateRange + ", requiredFeatureGroup=" + this.requiredFeatureGroup + ", preferredFeatureGroup=" + this.preferredFeatureGroup + ", effects=" + this.effects + ", viewPort=" + this.viewPort + '}';
    }
}
