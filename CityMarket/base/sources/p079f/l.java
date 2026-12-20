package p079f;

import W2.b;
import Z2.c;
import com.google.common.util.concurrent.ListenableFuture;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.webviewflutter.JavaScriptChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p158k.f;
import p162k3.a;
import p162k3.e;
import p174kotlin.Pair;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p207n1.v;
import p234oc.h;
import p234oc.m;
import p234oc.t;
import p261q7.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27146c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f27144a = i10;
        this.f27145b = obj;
        this.f27146c = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27144a) {
            case 0:
                ((j) this.f27145b).addObserverForBackInvoker((p) this.f27146c);
                return;
            case 1:
                ((JavaScriptChannel) this.f27145b).lambda$postMessage$1((String) this.f27146c);
                return;
            case 2:
                Runnable runnable = (Runnable) this.f27146c;
                f.c cVar = (f.c) this.f27145b;
                cVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    cVar.a();
                }
            case 3:
                a aVar = (a) this.f27145b;
                c cVar2 = (c) this.f27146c;
                aVar.c(cVar2);
                e eVar = aVar.f31029a;
                if (eVar != null) {
                    eVar.unlock();
                }
                if (eVar != null) {
                    eVar.run();
                }
                ArrayList arrayList = new ArrayList();
                b bVar = cVar2.f10169g;
                if (bVar instanceof W2.a) {
                    arrayList.addAll(Arrays.asList(((W2.a) bVar).f8810h));
                } else {
                    arrayList.add(bVar.f8817f);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    aVar.f31031c.b(new K3.b(10, aVar, (String) it.next(), cVar2));
                }
                return;
            case 4:
                ((p257q3.b) this.f27145b).a((Throwable) ((I) this.f27146c).f31220a);
                return;
            case 5:
                Runnable command = (Runnable) this.f27145b;
                Intrinsics.checkNotNullParameter(command, "$command");
                v this$0 = (v) this.f27146c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                try {
                    command.run();
                    return;
                } finally {
                    this$0.a();
                }
            case 6:
                EventChannel.EventSink eventSink = ((p234oc.f) this.f27145b).f34007a;
                if (eventSink != null) {
                    eventSink.success(this.f27146c);
                    return;
                }
                return;
            case 7:
                EventChannel.EventSink eventSink2 = ((h) this.f27145b).f34011b;
                if (eventSink2 != null) {
                    eventSink2.success(p266qc.b.a((PlatformChannel.DeviceOrientation) this.f27146c));
                    return;
                }
                return;
            case 8:
                ListenableFuture listenableFuture = (ListenableFuture) this.f27145b;
                m.c cVar3 = m.f34041z;
                try {
                    listenableFuture.get();
                    return;
                } catch (Exception unused) {
                    ((Function0) this.f27146c).invoke();
                    return;
                }
            case 9:
                p250pc.a aVar2 = (p250pc.a) this.f27146c;
                ((MethodChannel.Result) this.f27145b).success(p174kotlin.collections.I.h(new Pair("textureId", Long.valueOf(aVar2.f34507g)), new Pair("size", p174kotlin.collections.I.h(new Pair("width", Double.valueOf(aVar2.f34501a)), new Pair("height", Double.valueOf(aVar2.f34502b)))), new Pair("naturalDeviceOrientation", aVar2.f34503c), new Pair("handlesCropAndRotation", Boolean.valueOf(aVar2.f34505e)), new Pair("sensorOrientation", Integer.valueOf(aVar2.f34504d)), new Pair("currentTorchState", Integer.valueOf(aVar2.f34506f)), new Pair("numberOfCameras", Integer.valueOf(aVar2.f34508h)), new Pair("cameraDirection", aVar2.f34509i)));
                return;
            case 10:
                t tVar = (t) this.f27145b;
                MethodChannel.Result result = tVar.f34091h;
                if (result != null) {
                    result.error("MOBILE_SCANNER_BARCODE_ERROR", (String) this.f27146c, null);
                }
                tVar.f34091h = null;
                return;
            case 11:
                o oVar = (o) this.f27145b;
                N7.b bVar2 = (N7.b) this.f27146c;
                synchronized (oVar) {
                    try {
                        if (oVar.f35252b == 0) {
                            oVar.f35251a.add((N7.b<T>) bVar2);
                        } else {
                            oVar.f35252b.add((T) bVar2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 12:
                p304t2.c.f36034c.getClass();
                ((p304t2.b) this.f27145b).a(t2.c.a.a((Exception) this.f27146c));
                return;
            default:
                y0.c.d dVar = (y0.c.d) this.f27145b;
                String str = (String) this.f27146c;
                p381y0.c.C0499c c0499c = dVar.f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.onProviderDisabled(str);
                return;
        }
    }
}
