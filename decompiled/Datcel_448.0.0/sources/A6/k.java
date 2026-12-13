package A6;

import B2.o;
import B2.p;
import B2.w;
import B2.x;
import E0.A;
import J2.N;
import J5.B;
import Z6.r;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.pdf.PdfRenderer;
import android.media.AudioTrack;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import b5.m;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import q2.s;
import u7.C1313c;
import u7.C1323m;
import u7.C1336z;
import u7.V;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f156b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f157c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f159e;

    public /* synthetic */ k(f7.d dVar, f7.f fVar, String str, TaskCompletionSource taskCompletionSource) {
        this.f155a = 6;
        this.f156b = dVar;
        this.f158d = fVar;
        this.f157c = str;
        this.f159e = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] f9;
        Object obj = null;
        obj = null;
        r5 = null;
        String message = null;
        Object obj2 = null;
        switch (this.f155a) {
            case 0:
                ((n) this.f156b).f166b.a(this.f159e, (String) this.f157c, (String) this.f158d);
                return;
            case 1:
                o this$0 = (o) this.f156b;
                Runnable runnable = (Runnable) this.f157c;
                w wVar = (w) this.f158d;
                ArrayList arrayList = (ArrayList) this.f159e;
                if (O2.a.b(o.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    Class cls = this$0.f351e;
                    Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new B2.n(this$0, runnable, 0));
                    Object a2 = this$0.f357k.a(wVar, arrayList);
                    Class cls2 = this$0.f348b;
                    Method method = this$0.f355i;
                    if (!O2.a.b(this$0)) {
                        try {
                            obj = this$0.f347a;
                        } catch (Throwable th) {
                            O2.a.a(th, this$0);
                        }
                    }
                    x.p(cls2, method, obj, a2, newProxyInstance);
                    return;
                } catch (Throwable th2) {
                    O2.a.a(th2, o.class);
                    return;
                }
            case 2:
                p this$02 = (p) this.f156b;
                Runnable completionHandler = (Runnable) this.f157c;
                w wVar2 = (w) this.f158d;
                ArrayList arrayList2 = (ArrayList) this.f159e;
                if (O2.a.b(p.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$02, "this$0");
                    Class cls3 = this$02.f381n;
                    kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
                    Object newProxyInstance2 = Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new B2.n(this$02, new Object[]{completionHandler}, 1));
                    Object e9 = this$02.e(wVar2, arrayList2);
                    if (e9 != null) {
                        Class cls4 = this$02.f371b;
                        Method method2 = this$02.f389v;
                        if (!O2.a.b(this$02)) {
                            try {
                                obj2 = this$02.f370a;
                            } catch (Throwable th3) {
                                O2.a.a(th3, this$02);
                            }
                        }
                        x.p(cls4, method2, obj2, e9, newProxyInstance2);
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    O2.a.a(th4, p.class);
                    return;
                }
            case 3:
                AudioTrack audioTrack = (AudioTrack) this.f156b;
                L5.c cVar = (L5.c) this.f157c;
                Handler handler = (Handler) this.f158d;
                E0.i iVar = (E0.i) this.f159e;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (cVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new l(11, cVar, iVar));
                    }
                    synchronized (A.f1790n0) {
                        try {
                            int i9 = A.f1792p0 - 1;
                            A.f1792p0 = i9;
                            if (i9 == 0) {
                                A.f1791o0.shutdown();
                                A.f1791o0 = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th5) {
                    if (cVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new l(11, cVar, iVar));
                    }
                    synchronized (A.f1790n0) {
                        try {
                            int i10 = A.f1792p0 - 1;
                            A.f1792p0 = i10;
                            if (i10 == 0) {
                                A.f1791o0.shutdown();
                                A.f1791o0 = null;
                            }
                            throw th5;
                        } finally {
                        }
                    }
                }
            case 4:
                JSONObject jSONObject = (JSONObject) this.f156b;
                String buttonText = (String) this.f157c;
                H2.f this$03 = (H2.f) this.f159e;
                String str = (String) this.f158d;
                if (O2.a.b(H2.f.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(buttonText, "$buttonText");
                    kotlin.jvm.internal.k.f(this$03, "this$0");
                    try {
                        String lowerCase = N.m(s.a()).toLowerCase();
                        kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                        float[] c3 = H2.a.c(lowerCase, jSONObject);
                        String e10 = H2.a.e(buttonText, this$03.f2840d, lowerCase);
                        if (c3 != null && (f9 = E2.d.f(2, new float[][]{c3}, new String[]{e10})) != null) {
                            String str2 = f9[0];
                            H2.b.a(str, str2);
                            if (kotlin.jvm.internal.k.a(str2, "other")) {
                                return;
                            }
                            HashSet hashSet = H2.f.f2836e;
                            H2.a.j(str2, buttonText, c3);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th6) {
                    O2.a.a(th6, H2.f.class);
                    return;
                }
            case 5:
                byte[] bArr = (byte[]) this.f157c;
                Double d4 = (Double) this.f159e;
                final c8.f fVar = (c8.f) this.f156b;
                try {
                    File createTempFile = File.createTempFile("printing", null, fVar.f9870a.getCacheDir());
                    FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    FileInputStream fileInputStream = new FileInputStream(createTempFile);
                    PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.dup(fileInputStream.getFD()));
                    if (!createTempFile.delete()) {
                        Log.e("PDF", "Unable to delete temporary file");
                    }
                    ArrayList arrayList3 = (ArrayList) this.f158d;
                    int size = arrayList3 != null ? arrayList3.size() : pdfRenderer.getPageCount();
                    for (int i11 = 0; i11 < size; i11++) {
                        PdfRenderer.Page openPage = pdfRenderer.openPage(arrayList3 == null ? i11 : ((Integer) arrayList3.get(i11)).intValue());
                        final int intValue = Double.valueOf(openPage.getWidth() * d4.doubleValue()).intValue();
                        final int intValue2 = Double.valueOf(openPage.getHeight() * d4.doubleValue()).intValue();
                        Matrix matrix = new Matrix();
                        matrix.setScale(d4.floatValue(), d4.floatValue());
                        Bitmap createBitmap = Bitmap.createBitmap(intValue, intValue2, Bitmap.Config.ARGB_8888);
                        openPage.render(createBitmap, null, matrix, 1);
                        openPage.close();
                        final ByteBuffer allocate = ByteBuffer.allocate(intValue * 4 * intValue2);
                        createBitmap.copyPixelsToBuffer(allocate);
                        createBitmap.recycle();
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c8.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                f fVar2 = f.this;
                                fVar2.getClass();
                                byte[] array = allocate.array();
                                m mVar = fVar2.f9871b;
                                mVar.getClass();
                                HashMap hashMap = new HashMap();
                                hashMap.put("image", array);
                                hashMap.put("width", Integer.valueOf(intValue));
                                hashMap.put("height", Integer.valueOf(intValue2));
                                hashMap.put("job", Integer.valueOf(fVar2.f9876g));
                                ((r) mVar.f9452c).a("onPageRasterized", hashMap, null);
                            }
                        });
                    }
                    pdfRenderer.close();
                    fileInputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                    message = e11.getMessage();
                }
                new Handler(Looper.getMainLooper()).post(new c8.d(fVar, message, 0));
                return;
            case 6:
                f7.f fVar2 = (f7.f) this.f158d;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f159e;
                HashMap hashMap = f7.d.f12017c;
                f7.d dVar = (f7.d) this.f156b;
                dVar.getClass();
                try {
                    String str3 = fVar2.f12022a;
                    D.e(str3, "ApiKey must be set.");
                    String str4 = fVar2.f12023b;
                    D.e(str4, "ApplicationId must be set.");
                    Q4.l lVar = new Q4.l(str4, str3, fVar2.f12027f, fVar2.f12030i, fVar2.f12024c, fVar2.f12028g, fVar2.f12025d);
                    try {
                        Looper.prepare();
                    } catch (Exception unused2) {
                    }
                    String str5 = fVar2.f12026e;
                    String str6 = (String) this.f157c;
                    if (str5 != null) {
                        f7.d.f12017c.put(str6, str5);
                    }
                    Q4.i j9 = Q4.i.j(lVar, dVar.f12018a, str6);
                    TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(dVar, j9, taskCompletionSource2, 9));
                    taskCompletionSource.setResult((f7.g) Tasks.await(taskCompletionSource2.getTask()));
                    return;
                } catch (Exception e12) {
                    taskCompletionSource.setException(e12);
                    return;
                }
            case 7:
                O7.k kVar = new O7.k(3);
                V v9 = (V) this.f156b;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView viewArg = (WebView) this.f157c;
                kotlin.jvm.internal.k.f(viewArg, "viewArg");
                Message dontResendArg = (Message) this.f158d;
                kotlin.jvm.internal.k.f(dontResendArg, "dontResendArg");
                Message resendArg = (Message) this.f159e;
                kotlin.jvm.internal.k.f(resendArg, "resendArg");
                C4.k kVar2 = c1323m.f16684a;
                kVar2.getClass();
                if (((C1313c) kVar2.f1097b).d(v9)) {
                    new B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(v9, viewArg, dontResendArg, resendArg), new C1336z(kVar, 28));
                    return;
                } else {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
            case 8:
                O7.k kVar3 = new O7.k(3);
                V v10 = (V) this.f156b;
                C1323m c1323m2 = v10.f16633a;
                c1323m2.getClass();
                WebView viewArg2 = (WebView) this.f157c;
                kotlin.jvm.internal.k.f(viewArg2, "viewArg");
                SslErrorHandler handlerArg = (SslErrorHandler) this.f158d;
                kotlin.jvm.internal.k.f(handlerArg, "handlerArg");
                SslError errorArg = (SslError) this.f159e;
                kotlin.jvm.internal.k.f(errorArg, "errorArg");
                C4.k kVar4 = c1323m2.f16684a;
                kVar4.getClass();
                if (((C1313c) kVar4.f1097b).d(v10)) {
                    new B(kVar4.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", (Object) kVar4.n(), (Object) null, 16).E(y7.h.K(v10, viewArg2, handlerArg, errorArg), new C1336z(kVar3, 29));
                    return;
                } else {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                O7.k kVar5 = new O7.k(3);
                V v11 = (V) this.f156b;
                C1323m c1323m3 = v11.f16633a;
                c1323m3.getClass();
                WebView webViewArg = (WebView) this.f157c;
                kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
                WebResourceRequest requestArg = (WebResourceRequest) this.f158d;
                kotlin.jvm.internal.k.f(requestArg, "requestArg");
                WebResourceError errorArg2 = (WebResourceError) this.f159e;
                kotlin.jvm.internal.k.f(errorArg2, "errorArg");
                C4.k kVar6 = c1323m3.f16684a;
                kVar6.getClass();
                if (((C1313c) kVar6.f1097b).d(v11)) {
                    new B(kVar6.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", (Object) kVar6.n(), (Object) null, 16).E(y7.h.K(v11, webViewArg, requestArg, errorArg2), new C1336z(kVar5, 25));
                    return;
                } else {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
            case 10:
                O7.k kVar7 = new O7.k(3);
                V v12 = (V) this.f156b;
                C1323m c1323m4 = v12.f16633a;
                c1323m4.getClass();
                WebView webViewArg2 = (WebView) this.f157c;
                kotlin.jvm.internal.k.f(webViewArg2, "webViewArg");
                WebResourceRequest requestArg2 = (WebResourceRequest) this.f158d;
                kotlin.jvm.internal.k.f(requestArg2, "requestArg");
                WebResourceResponse responseArg = (WebResourceResponse) this.f159e;
                kotlin.jvm.internal.k.f(responseArg, "responseArg");
                C4.k kVar8 = c1323m4.f16684a;
                kVar8.getClass();
                if (((C1313c) kVar8.f1097b).d(v12)) {
                    new B(kVar8.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", (Object) kVar8.n(), (Object) null, 16).E(y7.h.K(v12, webViewArg2, requestArg2, responseArg), new C1336z(kVar7, 18));
                    return;
                } else {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
            default:
                ((n) this.f156b).f166b.a(this.f159e, (String) this.f157c, (String) this.f158d);
                return;
        }
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f155a = i9;
        this.f156b = obj;
        this.f157c = obj2;
        this.f158d = obj3;
        this.f159e = obj4;
    }

    public /* synthetic */ k(JSONObject jSONObject, String str, H2.f fVar, String str2) {
        this.f155a = 4;
        this.f156b = jSONObject;
        this.f157c = str;
        this.f159e = fVar;
        this.f158d = str2;
    }
}
