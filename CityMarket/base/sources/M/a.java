package M;

import L.d;
import O.InterfaceC0969u;
import Q.s;
import androidx.camera.core.L;
import androidx.camera.core.U;
import androidx.camera.core.UseCase;
import androidx.camera.core.featuregroup.impl.UseCaseType;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import androidx.camera.core.g0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.O;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LM/a;", "", "LO/u;", "cameraInfoInternal", "<init>", "(LO/u;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0969u f4639a;

    /* JADX INFO: renamed from: M.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LM/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0060a {
        private C0060a() {
        }

        public /* synthetic */ C0060a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f4641b;

        static {
            int[] iArr = new int[VideoStabilization.values().length];
            try {
                iArr[VideoStabilization.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoStabilization.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4640a = iArr;
            int[] iArr2 = new int[FeatureTypeInternal.values().length];
            try {
                iArr2[FeatureTypeInternal.IMAGE_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[FeatureTypeInternal.DYNAMIC_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[FeatureTypeInternal.FPS_RANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FeatureTypeInternal.VIDEO_STABILIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FeatureTypeInternal.RECORDING_QUALITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f4641b = iArr2;
        }
    }

    static {
        new C0060a(null);
    }

    public a(@NotNull InterfaceC0969u cameraInfoInternal) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        this.f4639a = cameraInfoInternal;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    public static M.b.d b(J.a aVar, List list) {
        boolean z10;
        boolean z11;
        boolean z12;
        String string;
        List list2 = list;
        boolean z13 = list2 instanceof Collection;
        boolean z14 = false;
        if (!z13 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((UseCase) it.next()) instanceof U) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (z13 && list2.isEmpty()) {
            z11 = false;
        } else {
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    UseCase useCase = (UseCase) it2.next();
                    if ((useCase instanceof l0) || s.c(useCase)) {
                        z11 = true;
                    }
                } else {
                    z11 = false;
                }
            }
        }
        if (z13 && list2.isEmpty()) {
            z12 = false;
        } else {
            Iterator it3 = list2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    UseCase useCase2 = (UseCase) it3.next();
                    if ((useCase2 instanceof l0) || (useCase2 instanceof L) || s.c(useCase2)) {
                        z12 = true;
                    }
                } else {
                    z12 = false;
                }
            }
        }
        if (!z13 || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                if (s.c((UseCase) it4.next())) {
                    z14 = true;
                    break;
                }
            }
        }
        int i10 = b.f4641b[aVar.getF4517c().ordinal()];
        if (i10 == 1) {
            string = UseCaseType.IMAGE_CAPTURE.toString();
            if (z10) {
                string = null;
            }
        } else if (i10 == 2) {
            string = UseCaseType.PREVIEW + " or " + UseCaseType.VIDEO_CAPTURE;
            if (z11) {
                string = null;
            }
        } else if (i10 == 3) {
            string = UseCaseType.PREVIEW + " or " + UseCaseType.VIDEO_CAPTURE + " or " + UseCaseType.IMAGE_ANALYSIS;
            if (z12) {
                string = null;
            }
        } else if (i10 == 4) {
            int i11 = b.f4640a[((d) aVar).f4516b.ordinal()];
            if (i11 == 1) {
                string = UseCaseType.PREVIEW + " or " + UseCaseType.VIDEO_CAPTURE + " or " + UseCaseType.IMAGE_ANALYSIS;
                if (z12) {
                    string = null;
                }
            } else if (i11 != 2) {
                string = null;
            } else {
                string = UseCaseType.VIDEO_CAPTURE.toString();
                if (z14) {
                    string = null;
                }
            }
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            string = UseCaseType.VIDEO_CAPTURE.toString();
            if (z14) {
                string = null;
            }
        }
        if (string != null) {
            return new M.b.d(string, aVar);
        }
        return null;
    }

    public final M.b a(g0 g0Var, ArrayList arrayList, int i10, List list) {
        if (i10 < arrayList.size()) {
            int i11 = i10 + 1;
            M.b bVarA = a(g0Var, arrayList, i11, CollectionsKt.W(arrayList.get(i10), list));
            return bVarA instanceof M.b.a ? bVarA : a(g0Var, arrayList, i11, list);
        }
        LinkedHashSet linkedHashSetF = O.f(g0Var.requiredFeatureGroup, list);
        h0.a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSetF + ", useCases = " + g0Var.f13953f);
        ArrayList arrayList2 = new ArrayList(q.m(linkedHashSetF, 10));
        Iterator it = linkedHashSetF.iterator();
        while (it.hasNext()) {
            arrayList2.add(((J.a) it.next()).getF4517c());
        }
        for (FeatureTypeInternal featureTypeInternal : CollectionsKt.C(arrayList2)) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : linkedHashSetF) {
                if (((J.a) obj).getF4517c() == featureTypeInternal) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.size() > 1) {
                return M.b.C0061b.f4643a;
            }
        }
        if (this.f4639a.y(new K.a(linkedHashSetF), g0Var)) {
            return new M.b.a(new K.a(linkedHashSetF));
        }
        return M.b.C0061b.f4643a;
    }
}
