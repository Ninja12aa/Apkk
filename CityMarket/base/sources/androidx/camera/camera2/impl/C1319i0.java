package androidx.camera.camera2.impl;

import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.SessionConfig;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FeatureCombinationQueryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/i0;", "Landroidx/camera/core/featuregroup/impl/a;", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroidx/camera/camera2/pipe/h;", "cameraPipe", "Landroidx/camera/camera2/compat/quirk/a;", "cameraQuirks", "<init>", "(Landroidx/camera/camera2/pipe/g;Landroidx/camera/camera2/pipe/h;Landroidx/camera/camera2/compat/quirk/a;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1319i0 implements androidx.camera.core.featuregroup.impl.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f12208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h f12209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.compat.quirk.a f12210e;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.i0$a */
    /* JADX INFO: compiled from: FeatureCombinationQueryImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.FeatureCombinationQueryImpl$isSupported$1", f = "FeatureCombinationQueryImpl.kt", l = {59}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12211a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1326m.a f12213c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1326m.a aVar, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f12213c = aVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1319i0.this.new a(this.f12213c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Boolean> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12211a;
            C1326m.a aVar = this.f12213c;
            if (i10 == 0) {
                kotlin.q.b(obj);
                androidx.camera.camera2.pipe.h hVar = C1319i0.this.f12209d;
                CameraGraph.a aVar2 = aVar.f12264a;
                this.f12211a = 1;
                obj = hVar.c(aVar2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            androidx.camera.camera2.pipe.o oVar = (androidx.camera.camera2.pipe.o) obj;
            int i11 = oVar.f13355a;
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                String str2 = C1306c.f12063a;
                List<androidx.camera.camera2.pipe.k.a> list = aVar.f12264a.f12443b;
                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<androidx.camera.camera2.pipe.s.a> list2 = ((androidx.camera.camera2.pipe.k.a) it.next()).f13292a;
                    ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list2, 10));
                    for (androidx.camera.camera2.pipe.s.a aVar3 : list2) {
                        arrayList2.add("size=" + aVar3.f13367a + ", format=" + ((Object) E.P.d(aVar3.f13368b)) + ", dynamicRangeProfile" + aVar3.f13372f);
                    }
                    arrayList.add(arrayList2);
                }
                StringBuilder sb2 = new StringBuilder("FeatureCombinationQueryImpl#isSupported: result = ");
                sb2.append((Object) (i11 == androidx.camera.camera2.pipe.o.f13353c ? "SUPPORTED" : i11 == androidx.camera.camera2.pipe.o.f13354d ? "UNSUPPORTED" : GrsBaseInfo.CountryCodeSource.UNKNOWN));
                sb2.append(" for sessionParameters = ");
                sb2.append(aVar.f12264a.f12448g);
                sb2.append(" and streams = ");
                sb2.append(arrayList);
                Log.d(str2, sb2.toString());
            }
            androidx.camera.camera2.pipe.o.f13352b.getClass();
            return Boolean.valueOf(oVar.f13355a == androidx.camera.camera2.pipe.o.f13353c);
        }
    }

    public C1319i0(@NotNull androidx.camera.camera2.pipe.g cameraMetadata, @NotNull androidx.camera.camera2.pipe.h cameraPipe, @NotNull androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        this.f12208c = cameraMetadata;
        this.f12209d = cameraPipe;
        this.f12210e = cameraQuirks;
    }

    @Override // androidx.camera.core.featuregroup.impl.a
    public final boolean a(@NotNull SessionConfig sessionConfig) {
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        C1326m c1326m = new C1326m(new C1322k(), new C1303a0(), new B.d(this.f12208c.getF12756a(), null), this.f12210e, new p364x.H(), new A.I(this.f12210e.a()), this.f12208c, null, null, 384, null);
        CameraGraph.d.f12474b.getClass();
        return ((Boolean) C3279g.g(EmptyCoroutineContext.f31215a, new a(c1326m.a(0, sessionConfig, true, null, null, p174kotlin.collections.I.f(), p174kotlin.collections.I.f()), null))).booleanValue();
    }
}
