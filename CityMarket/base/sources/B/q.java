package B;

import N.C0901g;
import N.C0902h;
import N.C0912s;
import N.InterfaceC0906l;
import N.J;
import O.D;
import O.K;
import O.S;
import O.Y;
import O5.C0977c;
import Q5.C1029q;
import W5.InterfaceC1238c;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.h0;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.common.E;
import com.google.firebase.crashlytics.internal.common.Z;
import com.google.firebase.messaging.M;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.ContainerUtils;
import io.flutter.embedding.engine.systemchannels.KeyEventChannel;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader;
import io.flutter.util.ViewUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Yc.a, ElfBuildIdReader.StreamSource, ViewUtils.ViewVisitor, J0.c, p163k4.f, p261q7.d, S.a, h0.b.c, s1.h.c, InterfaceC1241f, R.a, p050d2.o, p301t.a, InterfaceC1238c, OnCompleteListener, ObjectConstructor, InterfaceC1242g, f5.b.a, C0977c.h, BasicMessageChannel.Reply, BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f284b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f283a = i10;
        this.f284b = obj;
    }

    @Override // s1.h.c
    public p287s1.h a(s1.h.b configuration) {
        Context context = (Context) this.f284b;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        s1.h.b.f35742f.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        s1.h.b.a aVar = new s1.h.b.a(context);
        aVar.f35749b = configuration.f35744b;
        s1.h.a callback = configuration.f35745c;
        Intrinsics.checkNotNullParameter(callback, "callback");
        aVar.f35750c = callback;
        aVar.f35751d = true;
        aVar.f35752e = true;
        return new p303t1.d().a(aVar.a());
    }

    @Override // R.a, p301t.a
    public ListenableFuture apply(Object obj) {
        int i10 = p000a0.j.f10493d;
        return ((InterfaceC0906l) ((ListenableFuture) this.f284b).get()).a();
    }

    @Override // p301t.a
    public Object apply(Object obj) {
        return (Void) ((p032c0.c) this.f284b).invoke(obj);
    }

    @Override // p163k4.f
    public void b() {
        int i10 = K3.d.f4159l;
        K3.d dVar = (K3.d) this.f284b;
        dVar.setVisibility(0);
        p304t2.a aVar = dVar.f4164e;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // p050d2.o
    public void c(Location location) {
        ((MethodChannel.Result) this.f284b).success(p050d2.j.a(location));
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f283a) {
            case 21:
                return ConstructorConstructor.lambda$newSpecialCollectionConstructor$5((Type) this.f284b);
            default:
                return ConstructorConstructor.lambda$newUnsafeAllocator$19((Class) this.f284b);
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return com.google.firebase.heartbeatinfo.a.c((p261q7.s) this.f284b, (p261q7.t) bVar);
    }

    @Override // O.S.a
    public void d(S s10) throws Exception {
        C0912s c0912s = (C0912s) this.f284b;
        try {
            InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = s10.acquireLatestImage();
            if (interfaceC1414b0AcquireLatestImage != null) {
                if (c0912s.f4813a == null) {
                    h0.f("CaptureNode", "Postview image is closed due to request completed or aborted");
                    interfaceC1414b0AcquireLatestImage.close();
                } else {
                    C0901g c0901g = c0912s.f4817e;
                    Objects.requireNonNull(c0901g);
                    c0901g.f4794b.accept(new C0902h(c0912s.f4813a, interfaceC1414b0AcquireLatestImage));
                }
            }
        } catch (IllegalStateException e10) {
            h0.c("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    public V4.b.C0113b e(Object obj) throws IOException {
        String str;
        V4.b.a aVar = (V4.b.a) obj;
        V4.b bVar = (V4.b) this.f284b;
        bVar.getClass();
        URL url = aVar.f8512a;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f8512a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(bVar.f8511g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = aVar.f8514c;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = aVar.f8515d;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    I7.d dVar = bVar.f8505a;
                    W4.j jVar = aVar.f8513b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    I7.e eVar = dVar.f2928a;
                    I7.f fVar = new I7.f(bufferedWriter, eVar.f2933a, eVar.f2934b, eVar.f2935c, eVar.f2936d);
                    fVar.a(jVar);
                    fVar.c();
                    fVar.f2939b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    p021b5.a.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    p021b5.a.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new V4.b.C0113b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, null);
                    }
                    if (responseCode != 200) {
                        return new V4.b.C0113b(responseCode, null, 0L, null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long j10 = W4.p.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f8892a;
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField == null) {
                                str = null;
                                break;
                            }
                            String[] strArrSplit = headerField.split(";");
                            int length = strArrSplit.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    str = null;
                                    break;
                                }
                                String[] strArrSplit2 = strArrSplit[i10].trim().split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                                if (strArrSplit2.length == 2) {
                                    String str4 = strArrSplit2[0];
                                    String str5 = strArrSplit2[1];
                                    if (str4.equals("NID")) {
                                        str = str5;
                                        break;
                                    }
                                }
                                i10++;
                            }
                            V4.b.C0113b c0113b = new V4.b.C0113b(responseCode, null, j10, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream == null) {
                                return c0113b;
                            }
                            inputStream.close();
                            return c0113b;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (G7.b e10) {
            e = e10;
            p021b5.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new V4.b.C0113b(400, null, 0L, null);
        } catch (ConnectException e11) {
            e = e11;
            p021b5.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new V4.b.C0113b(500, null, 0L, null);
        } catch (UnknownHostException e12) {
            e = e12;
            p021b5.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new V4.b.C0113b(500, null, 0L, null);
        } catch (IOException e13) {
            e = e13;
            p021b5.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new V4.b.C0113b(400, null, 0L, null);
        }
    }

    @Override // f5.b.a
    public Object execute() {
        return ((p069e5.c) this.f284b).c();
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        switch (this.f283a) {
            case 7:
                ((J) this.f284b).f4749e = aVar;
                return "CaptureCompleteFuture";
            case 8:
            default:
                ((W.t) this.f284b).f8710l = aVar;
                return "SurfaceOutputImpl close future complete";
            case 9:
                D d10 = (D) this.f284b;
                synchronized (d10.f5272a) {
                    d10.f5276e = aVar;
                    break;
                }
                return "CameraRepository-deinit";
            case 10:
                K k10 = (K) this.f284b;
                synchronized (k10.f5294a) {
                    k10.f5297d = aVar;
                    break;
                }
                return "DeferrableSurface-termination(" + k10 + ")";
            case 11:
                Y y10 = (Y) this.f284b;
                y10.getClass();
                androidx.camera.core.impl.utils.executor.a.d().execute(new A3.d(12, y10, aVar));
                return y10 + " [fetch@" + SystemClock.uptimeMillis() + "]";
        }
    }

    @Override // Yc.a
    public Object get() {
        t tVar = (t) this.f284b;
        return tVar.f293a.invoke(tVar.f297e.getValue().f12264a);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f283a) {
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                M.b((Intent) this.f284b);
                break;
            default:
                ((ScheduledFuture) this.f284b).cancel(false);
                break;
        }
    }

    @Override // W5.InterfaceC1241f
    public void onFailure(Exception it) {
        Object obj = this.f284b;
        switch (this.f283a) {
            case 14:
                int i10 = Z3.a.f10177s;
                Intrinsics.checkNotNullParameter(it, "it");
                p304t2.a aVar = (p304t2.a) obj;
                if (aVar != null) {
                    aVar.a(it);
                }
                break;
            default:
                Log.e("Geolocator", "Error trying to get last the last known GPS location");
                ((p018b2.e) obj).b(ErrorCodes.errorWhileAcquiringPosition);
                break;
        }
    }

    @Override // O5.C0977c.h
    public void onInfoWindowClick(C1029q c1029q) {
        ((f8.c) this.f284b).lambda$onAdd$2(c1029q);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f283a) {
            case 28:
                FirebaseAppHostApi.Companion.setUp$lambda$0$0((FirebaseAppHostApi) this.f284b, obj, reply);
                break;
            default:
                FirebaseCoreHostApi.Companion.setUp$lambda$0$0((FirebaseCoreHostApi) this.f284b, obj, reply);
                break;
        }
    }

    @Override // W5.InterfaceC1242g
    public void onSuccess(Object obj) {
        p050d2.e eVar = (p050d2.e) this.f284b;
        eVar.h(eVar.f26399f);
    }

    @Override // io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader.StreamSource
    public InputStream open() {
        return ElfBuildIdReader.Companion.readBuildIdFromFile$lambda$0((File) this.f284b);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public void reply(Object obj) {
        KeyEventChannel.lambda$createReplyHandler$0((KeyEventChannel.EventResponseHandler) this.f284b, obj);
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        return ViewUtils.lambda$hasChildViewOfType$1((Class[]) this.f284b, view);
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        boolean z10;
        ((Z) this.f284b).getClass();
        if (task.isSuccessful()) {
            E e10 = (E) task.getResult();
            p293s7.f fVar = p293s7.f.f35828b;
            fVar.b("Crashlytics report successfully enqueued to DataTransport: " + e10.c(), null);
            File fileB = e10.b();
            if (fileB.delete()) {
                fVar.b("Deleted report file: " + fileB.getPath(), null);
            } else {
                fVar.g("Crashlytics could not delete report file: " + fileB.getPath(), null);
            }
            z10 = true;
        } else {
            p293s7.f.f35828b.g("Crashlytics report could not be enqueued to DataTransport", task.getException());
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
