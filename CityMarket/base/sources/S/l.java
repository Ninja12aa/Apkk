package S;

import O.InterfaceC0967s;
import O.InterfaceC0969u;
import O.p0;
import Q.r;
import Q.s;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.F;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamSpecsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LS/l;", "LS/j;", "Landroidx/camera/core/impl/UseCaseConfigFactory;", "useCaseConfigFactory", "LO/s;", "cameraDeviceSurfaceManager", "<init>", "(Landroidx/camera/core/impl/UseCaseConfigFactory;LO/s;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f6705c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final UseCaseConfigFactory f6706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public InterfaceC0967s f6707b;

    /* JADX INFO: compiled from: StreamSpecsCalculator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LS/l$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public l(@NotNull UseCaseConfigFactory useCaseConfigFactory, @Nullable InterfaceC0967s interfaceC0967s) {
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        this.f6706a = useCaseConfigFactory;
        this.f6707b = interfaceC0967s;
    }

    public /* synthetic */ l(UseCaseConfigFactory useCaseConfigFactory, InterfaceC0967s interfaceC0967s, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(useCaseConfigFactory, (i10 & 2) != 0 ? null : interfaceC0967s);
    }

    @Override // S.j
    @NotNull
    public final i a(int i10, @NotNull InterfaceC0969u cameraInfoInternal, @NotNull ArrayList newUseCases, @NotNull ArrayList attachedUseCases, @NotNull androidx.camera.core.impl.g cameraConfig, @NotNull Range targetFrameRate, boolean z10) {
        int i11;
        Rect rectP;
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(newUseCases, "newUseCases");
        Intrinsics.checkNotNullParameter(attachedUseCases, "attachedUseCases");
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(targetFrameRate, "targetFrameRate");
        ArrayList arrayList = new ArrayList();
        String strG = cameraInfoInternal.g();
        Intrinsics.checkNotNullExpressionValue(strG, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = attachedUseCases.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            u uVar = useCase.f13576i;
            if (uVar == null) {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
            InterfaceC0967s interfaceC0967s = this.f6707b;
            if (interfaceC0967s == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iM = useCase.f13575h.m();
            Size sizeC = useCase.c();
            if (sizeC == null) {
                throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
            }
            String str = strG;
            SurfaceConfig surfaceConfigB = interfaceC0967s.b(i10, strG, iM, sizeC, useCase.f13575h.B());
            Intrinsics.checkNotNullExpressionValue(surfaceConfigB, "transformSurfaceConfig(...)");
            int iM2 = useCase.f13575h.m();
            Size sizeC2 = useCase.c();
            Intrinsics.c(sizeC2);
            F fB = uVar.b();
            ArrayList arrayList2 = new ArrayList();
            if (useCase instanceof p000a0.d) {
                Iterator<UseCase> it2 = ((p000a0.d) useCase).f10462s.f10477a.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().f13575h.D());
                }
            } else {
                arrayList2.add(useCase.f13575h.D());
            }
            Config configD = uVar.d();
            int iH = useCase.f13575h.H();
            Range<Integer> rangeJ = useCase.f13575h.J(u.f13788a);
            if (rangeJ == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            boolean zO = useCase.f13575h.O();
            v<?> vVar = useCase.f13575h;
            Size sizeC3 = useCase.c();
            Intrinsics.c(sizeC3);
            androidx.camera.core.impl.c cVar = new androidx.camera.core.impl.c(surfaceConfigB, iM2, sizeC2, fB, arrayList2, configD, iH, rangeJ, zO, vVar.G(sizeC3));
            Intrinsics.checkNotNullExpressionValue(cVar, "create(...)");
            arrayList.add(cVar);
            linkedHashMap2.put(cVar, useCase);
            linkedHashMap.put(useCase, uVar);
            strG = str;
        }
        Pair pair = new Pair(linkedHashMap, linkedHashMap2);
        Object second = pair.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Map map = (Map) second;
        cameraConfig.getClass();
        HashMap mapW = d.w(newUseCases, (UseCaseConfigFactory) cameraConfig.e(androidx.camera.core.impl.g.f13724e, UseCaseConfigFactory.f13682a), this.f6706a, targetFrameRate);
        Intrinsics.checkNotNullExpressionValue(mapW, "getConfigs(...)");
        String strG2 = cameraInfoInternal.g();
        Intrinsics.checkNotNullExpressionValue(strG2, "getCameraId(...)");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (newUseCases.isEmpty()) {
            i11 = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            try {
                rectP = cameraInfoInternal.p();
            } catch (NullPointerException unused) {
                rectP = null;
            }
            m mVar = new m(cameraInfoInternal, rectP != null ? r.g(rectP) : null);
            Iterator it3 = newUseCases.iterator();
            while (it3.hasNext()) {
                UseCase useCase2 = (UseCase) it3.next();
                Object obj = mapW.get(useCase2);
                if (obj == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                d.b bVar = (d.b) obj;
                v<?> vVarR = useCase2.r(cameraInfoInternal, bVar.f6691a, bVar.f6692b);
                Intrinsics.checkNotNullExpressionValue(vVarR, "mergeConfigs(...)");
                linkedHashMap4.put(vVarR, useCase2);
                linkedHashMap5.put(vVarR, mVar.b(vVarR));
            }
            VideoStabilization videoStabilizationB = s.b(newUseCases, new k(0, mapW, cameraInfoInternal));
            InterfaceC0967s interfaceC0967s2 = this.f6707b;
            if (interfaceC0967s2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            p0 p0VarD = interfaceC0967s2.d(i10, strG2, new ArrayList(map.keySet()), linkedHashMap5, videoStabilizationB, s.a(newUseCases), z10);
            Intrinsics.checkNotNullExpressionValue(p0VarD, "getSuggestedStreamSpecs(...)");
            for (Map.Entry entry : linkedHashMap4.entrySet()) {
                Object value = entry.getValue();
                u uVar2 = p0VarD.f5399a.get(entry.getKey());
                if (uVar2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                linkedHashMap3.put(value, uVar2);
            }
            for (Map.Entry<androidx.camera.core.impl.b, u> entry2 : p0VarD.f5400b.entrySet()) {
                if (map.containsKey(entry2.getKey())) {
                    Object obj2 = map.get(entry2.getKey());
                    if (obj2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    linkedHashMap3.put(obj2, entry2.getValue());
                }
            }
            i11 = p0VarD.f5401c;
        }
        i iVar = new i(linkedHashMap3, i11);
        Object first = pair.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        return new i(I.j((Map) first, iVar.f6699a), iVar.f6700b);
    }

    public final void b(@NotNull InterfaceC0967s cameraDeviceSurfaceManager) {
        Intrinsics.checkNotNullParameter(cameraDeviceSurfaceManager, "cameraDeviceSurfaceManager");
        this.f6707b = cameraDeviceSurfaceManager;
    }
}
