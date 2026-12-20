package p009a9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.speech.SpeechRecognizer;
import android.util.Log;
import io.flutter.plugin.common.EventChannel;
import java.util.Iterator;
import java.util.List;
import p097g2.a;
import p097g2.g;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10614c;

    public /* synthetic */ b(Object obj, boolean z10, int i10) {
        this.f10612a = i10;
        this.f10614c = obj;
        this.f10613b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    @Override // java.lang.Runnable
    public final void run() {
        ComponentName componentName;
        ServiceInfo serviceInfo;
        switch (this.f10612a) {
            case 0:
                EventChannel.EventSink eventSink = ((c) this.f10614c).f10625h;
                if (eventSink != null) {
                    eventSink.success(Boolean.valueOf(this.f10613b));
                }
                break;
            default:
                g gVar = (g) this.f10614c;
                gVar.c("Creating recognizer");
                if (gVar.f27471k) {
                    Context context = gVar.f27461a;
                    if (context != null) {
                        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("android.speech.RecognitionService"), 0);
                        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
                        gVar.c("RecognitionService, found: " + listQueryIntentServices.size());
                        Iterator<T> it = listQueryIntentServices.iterator();
                        while (it.hasNext()) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) it.next()).serviceInfo;
                            if (serviceInfo2 != null) {
                                gVar.c("RecognitionService: packageName: " + serviceInfo2.packageName + ", name: " + serviceInfo2.name);
                            }
                        }
                        ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.firstOrNull(listQueryIntentServices);
                        if (resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null) {
                            componentName = null;
                        } else {
                            componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        }
                    } else {
                        componentName = null;
                    }
                    SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context, componentName);
                    gVar.c("Setting listener after intent lookup");
                    speechRecognizerCreateSpeechRecognizer.setRecognitionListener(gVar);
                    gVar.f27476p = speechRecognizerCreateSpeechRecognizer;
                } else {
                    if (Build.VERSION.SDK_INT >= 31 && this.f10613b) {
                        Context context2 = gVar.f27461a;
                        Intrinsics.c(context2);
                        if (SpeechRecognizer.isOnDeviceRecognitionAvailable(context2)) {
                            Context context3 = gVar.f27461a;
                            Intrinsics.c(context3);
                            SpeechRecognizer speechRecognizerCreateOnDeviceSpeechRecognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(context3);
                            gVar.c("Setting on device listener");
                            speechRecognizerCreateOnDeviceSpeechRecognizer.setRecognitionListener(gVar);
                            gVar.f27476p = speechRecognizerCreateOnDeviceSpeechRecognizer;
                        }
                    }
                    if (gVar.f27476p == null) {
                        SpeechRecognizer speechRecognizerCreateSpeechRecognizer2 = SpeechRecognizer.createSpeechRecognizer(gVar.f27461a);
                        gVar.c("Setting default listener");
                        speechRecognizerCreateSpeechRecognizer2.setRecognitionListener(gVar);
                        gVar.f27476p = speechRecognizerCreateSpeechRecognizer2;
                    }
                }
                if (gVar.f27476p == null) {
                    Log.e("SpeechToTextPlugin", "Speech recognizer null");
                    a aVar = gVar.f27465e;
                    if (aVar != null) {
                        aVar.error("recognizerNotAvailable", "Speech recognizer null", "");
                    }
                    gVar.f27465e = null;
                }
                break;
        }
    }
}
