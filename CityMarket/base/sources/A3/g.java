package A3;

import E.InterfaceC0570k;
import E.y;
import O.K;
import P0.C0984d;
import Y7.B;
import Y7.C;
import Y7.InterfaceC1291m;
import Y7.T;
import android.hardware.camera2.CaptureResult;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.Q;
import androidx.camera.camera2.pipe.compat.r1;
import androidx.camera.core.CameraX;
import androidx.camera.core.L;
import io.flutter.plugin.common.MethodChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p079f.l;
import p174kotlin.Unit;
import p174kotlin.collections.AbstractCollection;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.MatcherMatchResult;
import p234oc.m;
import p316te.C3304t;
import p316te.C3305t0;
import p316te.H;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f111b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f110a = i10;
        this.f111b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        switch (this.f110a) {
            case 0:
                ((h) this.f111b).f115c.set(((Boolean) obj).booleanValue());
                return Unit.f31176a;
            case 1:
                y frameMetadata = (y) obj;
                Intrinsics.checkNotNullParameter(frameMetadata, "frameMetadata");
                for (Map.Entry entry : ((Map) this.f111b).entrySet()) {
                    if (!CollectionsKt.B((List) entry.getValue(), frameMetadata.f0((CaptureResult.Key) entry.getKey()))) {
                        z10 = false;
                        return Boolean.valueOf(z10);
                    }
                }
                z10 = true;
                return Boolean.valueOf(z10);
            case 2:
                Intrinsics.checkNotNullParameter((List) obj, "it");
                return (Ee.b) this.f111b;
            case 3:
                C0984d ex = (C0984d) obj;
                InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.C0139a.f10062a;
                Intrinsics.checkNotNullParameter(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex);
                C c10 = (C) this.f111b;
                c10.getClass();
                return new B(c10.f9914a.a(null), (T) null, (Map) null, 6, (DefaultConstructorMarker) null);
            case 4:
                Iterator it = ((List) this.f111b).iterator();
                while (it.hasNext()) {
                    ((K) it.next()).b();
                }
                return Unit.f31176a;
            case 5:
                Q q10 = (Q) this.f111b;
                synchronized (q10.f12695q) {
                    try {
                        q10.f12697s = InterfaceC0570k.a.C0018a.f1419a;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            Log.d("CXCP", q10 + " is closed");
                        }
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                q10.f12693o.h(q10);
                C3304t c3304t = q10.f12703y;
                Unit unit2 = Unit.f31176a;
                c3304t.W(unit2);
                H.b(q10.f12679a);
                return unit2;
            case 6:
                C3304t c3304t2 = ((r1) this.f111b).f13050b;
                Unit unit3 = Unit.f31176a;
                c3304t2.W(unit3);
                return unit3;
            case 7:
                C3305t0 c3305t0 = (C3305t0) this.f111b;
                Unit unit4 = Unit.f31176a;
                c3305t0.W(unit4);
                return unit4;
            case 8:
                return ((CameraX) this.f111b).f13449m;
            case 9:
                return AbstractCollection.toString$lambda$0((AbstractCollection) this.f111b, obj);
            case 10:
                return ((MatcherMatchResult.b) this.f111b).c(((Integer) obj).intValue());
            case 11:
                int iIntValue = ((Integer) obj).intValue();
                L l9 = ((m) this.f111b).f34056o;
                if (l9 != null && l9.F(iIntValue)) {
                    l9.N();
                }
                return Unit.f31176a;
            case 12:
                p250pc.a it2 = (p250pc.a) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                new Handler(Looper.getMainLooper()).post(new l(9, (MethodChannel.Result) this.f111b, it2));
                return Unit.f31176a;
            default:
                Throwable th2 = (Throwable) obj;
                h0.b.a aVar = (h0.b.a) this.f111b;
                if (th2 == null) {
                    aVar.a(null);
                } else if (th2 instanceof CancellationException) {
                    aVar.b();
                } else {
                    aVar.c(th2);
                }
                return Unit.f31176a;
        }
    }
}
