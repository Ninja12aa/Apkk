package k2;

import B.InterfaceC0021i0;
import C0.C0058o;
import D.G;
import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import D.N;
import D.Y;
import G.k;
import H.e;
import H.n;
import X2.K3;
import Y2.AbstractC0438i0;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.concurrent.futures.l;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.J1;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.util.ViewUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k3.AbstractC1497j;
import k3.InterfaceC1491d;
import l2.v;
import m2.j;
import p2.C1675a;
import p2.EnumC1677c;
import s2.g;
import s2.h;
import t2.C1748h;
import t2.InterfaceC1743c;
import t2.InterfaceC1744d;
import u.C1755G;
import u.C1770j;
import u.C1772l;
import u.D0;
import u.I;
import u.L;
import u.M;
import u.O;
import u.l0;
import u2.InterfaceC1789b;
import w2.AbstractC1843a;
import x1.C1872t;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements InterfaceC1789b, l, H.a, InterfaceC0086i0, MethodChannel.MethodCallHandler, ViewUtils.ViewVisitor, InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10485S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10486T;

    public /* synthetic */ b(int i5, Object obj) {
        this.f10485S = i5;
        this.f10486T = obj;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        SQLiteDatabase a3;
        Cursor rawQuery;
        Object obj = this.f10486T;
        switch (this.f10485S) {
            case 1:
                C1748h c1748h = (C1748h) ((g) obj).f11741i;
                a3 = c1748h.a();
                a3.beginTransaction();
                try {
                    a3.compileStatement("DELETE FROM log_event_dropped").execute();
                    a3.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c1748h.f11828T.a()).execute();
                    a3.setTransactionSuccessful();
                    return null;
                } finally {
                }
            case 2:
                C1748h c1748h2 = (C1748h) ((InterfaceC1743c) obj);
                c1748h2.getClass();
                int i5 = C1675a.f11485e;
                C0058o c0058o = new C0058o();
                c0058o.f700S = null;
                c0058o.f701T = new ArrayList();
                c0058o.f702U = null;
                c0058o.f703V = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                HashMap hashMap = new HashMap();
                a3 = c1748h2.a();
                a3.beginTransaction();
                try {
                    C1675a c1675a = (C1675a) C1748h.n(a3.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new Y(c1748h2, hashMap, c0058o, 10));
                    a3.setTransactionSuccessful();
                    return c1675a;
                } finally {
                }
            case 3:
                C1748h c1748h3 = (C1748h) ((InterfaceC1744d) obj);
                long a6 = c1748h3.f11828T.a() - c1748h3.f11830V.f11817d;
                a3 = c1748h3.a();
                a3.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(a6)};
                    rawQuery = a3.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            c1748h3.i(rawQuery.getInt(0), EnumC1677c.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } finally {
                        }
                    }
                    rawQuery.close();
                    int delete = a3.delete("events", "timestamp_ms < ?", strArr);
                    a3.setTransactionSuccessful();
                    a3.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            default:
                h hVar = (h) obj;
                a3 = ((C1748h) hVar.f11743b).a();
                a3.beginTransaction();
                try {
                    rawQuery = a3.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (rawQuery.moveToNext()) {
                            J1 a7 = j.a();
                            a7.k(rawQuery.getString(1));
                            a7.f9190U = AbstractC1843a.b(rawQuery.getInt(2));
                            String string = rawQuery.getString(3);
                            a7.f9191V = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(a7.c());
                        }
                        rawQuery.close();
                        a3.setTransactionSuccessful();
                        a3.endTransaction();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            hVar.f11744c.a((j) it.next(), 1, false);
                        }
                        return null;
                    } finally {
                    }
                } finally {
                }
        }
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        M m6 = (M) this.f10486T;
        m6.getClass();
        if (!Boolean.TRUE.equals((Boolean) obj)) {
            return n.f1756U;
        }
        long j = m6.f11894g;
        com.google.firebase.c cVar = new com.google.firebase.c(16);
        long millis = TimeUnit.NANOSECONDS.toMillis(j);
        O o6 = new O(cVar);
        C1772l c1772l = m6.f11891d;
        c1772l.p(o6);
        e.c cVar2 = new e.c(19, c1772l, o6);
        k kVar = c1772l.f12003c;
        androidx.concurrent.futures.n nVar = o6.f11898b;
        nVar.addListener(cVar2, kVar);
        return K3.a(new e(nVar, m6.f11890c, millis, 1));
    }

    @Override // D.InterfaceC0086i0
    public void b(InterfaceC0088j0 interfaceC0088j0) {
        D0 d02 = (D0) this.f10486T;
        d02.getClass();
        try {
            InterfaceC0021i0 acquireLatestImage = interfaceC0088j0.acquireLatestImage();
            if (acquireLatestImage != null) {
                d02.f11864b.f(acquireLatestImage);
            }
        } catch (IllegalStateException e6) {
            B5.a.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e6.getMessage());
        }
    }

    public G c(J1 j12) {
        c cVar = (c) this.f10486T;
        String c6 = AbstractC0438i0.c("CctTransportBackend");
        boolean isLoggable = Log.isLoggable(c6, 4);
        URL url = (URL) j12.f9191V;
        if (isLoggable) {
            Log.i(c6, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f10493g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) j12.f9189T;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    cVar.f10487a.encode((l2.n) j12.f9190U, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c7 = AbstractC0438i0.c("CctTransportBackend");
                    if (Log.isLoggable(c7, 4)) {
                        Log.i(c7, String.format("Status Code: %d", valueOf));
                    }
                    AbstractC0438i0.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC0438i0.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new G(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new G(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            G g2 = new G(responseCode, null, v.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f10692a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return g2;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException e6) {
            e = e6;
            AbstractC0438i0.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new G(400, null, 0L);
        } catch (ConnectException e7) {
            e = e7;
            AbstractC0438i0.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new G(500, null, 0L);
        } catch (UnknownHostException e8) {
            e = e8;
            AbstractC0438i0.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new G(500, null, 0L);
        } catch (IOException e9) {
            e = e9;
            AbstractC0438i0.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new G(400, null, 0L);
        }
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean k6 = it.k();
        C1872t c1872t = (C1872t) this.f10486T;
        if (k6) {
            c1872t.invoke(it.i());
            return;
        }
        if (it.h() != null) {
            Log.e("Y2.D0", "Error finding location", it.h());
        }
        c1872t.invoke(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ac, code lost:
    
        if (java.util.regex.Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]*(\\.[a-zA-Z][a-zA-Z0-9_]*)+$").matcher(r5.f10713b).matches() == false) goto L21;
     */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r14, io.flutter.plugin.common.MethodChannel.Result r15) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.b.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        boolean lambda$hasChildViewOfType$0;
        lambda$hasChildViewOfType$0 = ViewUtils.lambda$hasChildViewOfType$0((Class[]) this.f10486T, view);
        return lambda$hasChildViewOfType$0;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f10485S) {
            case 5:
                C1772l c1772l = (C1772l) this.f10486T;
                c1772l.getClass();
                c1772l.f12003c.execute(new e.c(13, c1772l, kVar));
                return "updateSessionConfigAsync";
            case 6:
            case 10:
            default:
                C1770j c1770j = (C1770j) this.f10486T;
                c1770j.f11995c = kVar;
                return "RequestCompleteListener[" + c1770j + "]";
            case 7:
                C1755G c1755g = (C1755G) this.f10486T;
                c1755g.f11873a.f12008h.e(kVar);
                c1755g.f11874b.f12634b = true;
                return "AePreCapture";
            case 8:
                ((I) this.f10486T).f11880b.f11896i.c();
                kVar.b(null);
                return "invokePostCaptureFuture";
            case 9:
                ((N) this.f10486T).b(new L(0, kVar));
                return "submitStillCapture";
            case 11:
                ((O) this.f10486T).f11897a = kVar;
                return "waitFor3AResult";
            case 12:
                l0 l0Var = (l0) this.f10486T;
                l0Var.getClass();
                l0Var.f12027b.execute(new e.c(20, l0Var, kVar));
                return "triggerAePrecapture";
        }
    }

    public /* synthetic */ b(M m6, N n4) {
        this.f10485S = 9;
        this.f10486T = n4;
    }
}
