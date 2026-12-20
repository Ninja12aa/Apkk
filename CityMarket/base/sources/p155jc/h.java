package p155jc;

import E0.InterfaceC0600v;
import E0.a0;
import N7.a;
import N7.b;
import O.C0952c;
import U9.l;
import W5.C1247l;
import W5.InterfaceC1238c;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import W5.J;
import W5.K;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.L;
import androidx.camera.core.W;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.t0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.search.SearchView;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.ZoomSuggestionOptions;
import com.google.mlkit.vision.common.InputImage;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.vinneren.lacomer.MainActivity;
import dev.steenbakker.mobile_scanner.objects.DetectionSpeed;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.B;
import p234oc.j;
import p234oc.m;
import p234oc.t;
import p261q7.d;
import p277r7.c;
import p293s7.f;
import p309t7.e;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements OnCompleteListener, l, L.a, InterfaceC1242g, ZoomSuggestionOptions.ZoomCallback, d, a.InterfaceC0071a, InterfaceC1238c, InterfaceC0600v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30774b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f30773a = i10;
        this.f30774b = obj;
    }

    @Override // N7.a.InterfaceC0071a
    public void a(b bVar) {
        switch (this.f30773a) {
            case 6:
                p277r7.b bVar2 = (p277r7.b) this.f30774b;
                bVar2.getClass();
                f fVar = f.f35828b;
                fVar.b("AnalyticsConnector now available.", null);
                p213n7.a aVar = (p213n7.a) bVar.get();
                e eVar = new e(aVar);
                c cVar = new c();
                p213n7.b bVarB = aVar.b("clx", cVar);
                if (bVarB == null) {
                    fVar.b("Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
                    bVarB = aVar.b(CrashHianalyticsData.EVENT_ID_CRASH, cVar);
                    if (bVarB != null) {
                        fVar.g("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
                    }
                }
                if (bVarB == null) {
                    fVar.g("Could not register Firebase Analytics listener; a listener is already registered.", null);
                    return;
                }
                fVar.b("Registered Firebase Analytics listener.", null);
                p309t7.d dVar = new p309t7.d();
                p309t7.c cVar2 = new p309t7.c(eVar, 500, TimeUnit.MILLISECONDS);
                synchronized (bVar2) {
                    try {
                        Iterator it = bVar2.f35664c.iterator();
                        while (it.hasNext()) {
                            dVar.a((p325u7.a) it.next());
                        }
                        cVar.f35666b = dVar;
                        cVar.f35665a = cVar2;
                        bVar2.f35663b = dVar;
                        bVar2.f35662a = cVar2;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                s7.c.b bVar3 = p293s7.c.f35821c;
                p293s7.c cVar3 = (p293s7.c) this.f30774b;
                cVar3.getClass();
                f.f35828b.b("Crashlytics native component now available.", null);
                cVar3.f35823b.set((p293s7.a) bVar.get());
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, android.graphics.Bitmap] */
    @Override // androidx.camera.core.L.a
    public void b(final t0 imageProxy) {
        InputImage inputImageInvoke;
        m.c cVar = m.f34041z;
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        Image imageK0 = imageProxy.f13485b.K0();
        if (imageK0 == null) {
            imageProxy.close();
            return;
        }
        final m mVar = (m) this.f30774b;
        DetectionSpeed detectionSpeed = mVar.f34062u;
        Function1<String, Unit> function1 = mVar.f34045d;
        DetectionSpeed detectionSpeed2 = DetectionSpeed.NORMAL;
        if (detectionSpeed == detectionSpeed2 && mVar.f34055n) {
            imageProxy.close();
            return;
        }
        if (detectionSpeed == detectionSpeed2) {
            mVar.f34055n = true;
            new Handler(Looper.getMainLooper()).postDelayed(new C6.h(mVar, 29), mVar.f34063v);
        }
        final I i10 = new I();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            boolean z10 = mVar.f34061t;
            W w10 = imageProxy.f13962e;
            if (z10) {
                Bitmap bitmapA = ImageUtil.a(imageProxy);
                Intrinsics.checkNotNullExpressionValue(bitmapA, "toBitmap(...)");
                try {
                    i10.f31220a = p266qc.a.a(bitmapA);
                    bitmapA.recycle();
                    inputImageInvoke = InputImage.fromBitmap((Bitmap) i10.f31220a, w10.b());
                } catch (Throwable th) {
                    bitmapA.recycle();
                    throw th;
                }
            } else {
                inputImageInvoke = mVar.f34048g.invoke(imageK0, Integer.valueOf(w10.b()));
            }
            InputImage inputImage = inputImageInvoke;
            Intrinsics.c(inputImage);
            BarcodeScanner barcodeScanner = mVar.f34053l;
            if (barcodeScanner == null) {
                m.a(atomicBoolean, i10, imageProxy);
                return;
            }
            try {
                K kE = barcodeScanner.process(inputImage).e(new I9.a(new j(mVar, imageProxy, inputImage, atomicBoolean, i10), 20));
                InterfaceC1241f interfaceC1241f = new InterfaceC1241f() { // from class: oc.k
                    @Override // W5.InterfaceC1241f
                    public final void onFailure(Exception e10) throws Exception {
                        m.c cVar2 = m.f34041z;
                        Intrinsics.checkNotNullParameter(e10, "e");
                        m.a(atomicBoolean, i10, imageProxy);
                        Function1<String, Unit> function2 = mVar.f34045d;
                        String localizedMessage = e10.getLocalizedMessage();
                        if (localizedMessage == null) {
                            localizedMessage = e10.toString();
                        }
                        function2.invoke(localizedMessage);
                    }
                };
                J j10 = C1247l.f8921a;
                kE.d(j10, interfaceC1241f);
                kE.a(j10, new X.e(atomicBoolean, i10, imageProxy));
            } catch (Exception e10) {
                m.a(atomicBoolean, i10, imageProxy);
                String localizedMessage = e10.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = e10.toString();
                }
                function1.invoke(localizedMessage);
            }
        } catch (Exception e11) {
            m.a(atomicBoolean, i10, imageProxy);
            String localizedMessage2 = e11.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = e11.toString();
            }
            function1.invoke(localizedMessage2);
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return this.f30774b;
    }

    @Override // E0.InterfaceC0600v
    public a0 onApplyWindowInsets(View view, a0 a0Var) {
        SearchView.e((SearchView) this.f30774b, a0Var);
        return a0Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i10 = MainActivity.f26368x;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            ((MainActivity) this.f30774b).f26371w = (String) task.getResult();
        } else {
            Log.e("EmarsysPush", "Fetching FCM registration token failed");
        }
    }

    @Override // W5.InterfaceC1242g
    public void onSuccess(Object obj) {
        m.c cVar = m.f34041z;
        ((D7.b) this.f30774b).invoke(obj);
    }

    @Override // com.google.mlkit.vision.barcode.ZoomSuggestionOptions.ZoomCallback
    public boolean setZoom(float f10) {
        t tVar = (t) this.f30774b;
        tVar.getClass();
        try {
            m mVar = tVar.f34094k;
            Intrinsics.c(mVar);
            double d10 = f10;
            p032c0.b bVar = mVar.f34050i;
            if (bVar == null) {
                throw new B();
            }
            InterfaceC1427n interfaceC1427nF = bVar.f();
            if (interfaceC1427nF != null) {
                ((C0952c) interfaceC1427nF).e((float) d10);
            }
            return true;
        } catch (B unused) {
            return false;
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        return (Task) ((Callable) this.f30774b).call();
    }
}
