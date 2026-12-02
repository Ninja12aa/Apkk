package B;

import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import O2.AbstractC0161a6;
import O2.F6;
import O2.O0;
import a2.C0668i;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import d3.InterfaceFutureC0908a;
import e2.C0919a;
import e2.EnumC0921c;
import g.C0997a;
import g.InterfaceC0998b;
import g5.InterfaceC1009c;
import i2.InterfaceC1048c;
import i2.InterfaceC1049d;
import io.flutter.plugins.googlemaps.C1097y;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.CompositePerformanceCollector;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.ScopeCallback;
import io.sentry.SentryBaseEvent;
import io.sentry.TransactionOptions;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.r1;
import io.sentry.s1;
import io.sentry.u1;
import io.sentry.x1;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0036y implements a0.k, K, InterfaceC0078h0, G1.l, b3.d, s0, b3.f, b3.e, InterfaceC0998b, K.a, InterfaceC1009c, j2.b, x1, ScopeCallback {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f340H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f341L;

    public /* synthetic */ C0036y(int i6, Object obj) {
        this.f340H = i6;
        this.f341L = obj;
    }

    @Override // g5.InterfaceC1009c
    public void K(Object obj) {
        C0036y c0036y = (C0036y) this.f341L;
        boolean z3 = false;
        if (obj != null) {
            try {
                z3 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e5) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e5);
            }
        }
        ((R4.s) c0036y.f341L).d(z3);
    }

    @Override // b3.e
    public void P(Exception exc) {
        R4.n nVar = (R4.n) this.f341L;
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = exc.toString();
        }
        nVar.invoke(localizedMessage);
    }

    @Override // B.s0
    public void a(H0 h0) {
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer = (TextureRegistry$SurfaceProducer) this.f341L;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, h0);
        textureRegistry$SurfaceProducer.setCallback(new Q3.c(16, h0));
        Size size = h0.f127b;
        textureRegistry$SurfaceProducer.setSize(size.getWidth(), size.getHeight());
        Surface surface = textureRegistry$SurfaceProducer.getSurface();
        G5.i.e("getSurface(...)", surface);
        h0.a(surface, Executors.newSingleThreadExecutor(), new G.c(2, surface));
    }

    @Override // K.a
    public InterfaceFutureC0908a apply(Object obj) {
        return (InterfaceFutureC0908a) ((I.g) this.f341L).invoke(obj);
    }

    @Override // H.InterfaceC0078h0
    public void b(InterfaceC0080i0 interfaceC0080i0) {
        switch (this.f340H) {
            case 2:
                p0 p0Var = (p0) this.f341L;
                synchronized (p0Var.f282H) {
                    p0Var.f284M++;
                }
                p0Var.d(interfaceC0080i0);
                return;
            default:
                ((C1567k) this.f341L).getClass();
                try {
                    InterfaceC0019j0 acquireLatestImage = interfaceC0080i0.acquireLatestImage();
                    if (acquireLatestImage != null) {
                        O2.M0.a();
                        E1.x.m("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + acquireLatestImage);
                        acquireLatestImage.close();
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    return;
                }
        }
    }

    @Override // b3.f
    public void c(Object obj) {
        switch (this.f340H) {
            case 12:
                ((R4.f) this.f341L).invoke(obj);
                return;
            default:
                ((I.g) this.f341L).invoke(obj);
                return;
        }
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        InterfaceFutureC0908a interfaceFutureC0908a;
        switch (this.f340H) {
            case 0:
                A a6 = (A) this.f341L;
                a6.f74n.e();
                H.K k6 = a6.f62a;
                synchronized (k6.f1184a) {
                    try {
                        if (k6.f1185b.isEmpty()) {
                            interfaceFutureC0908a = k6.f1187d;
                            if (interfaceFutureC0908a == null) {
                                interfaceFutureC0908a = K.k.f1612M;
                            }
                        } else {
                            a0.m mVar = k6.f1187d;
                            if (mVar == null) {
                                mVar = AbstractC0161a6.a(new C0036y(4, k6));
                                k6.f1187d = mVar;
                            }
                            k6.f1186c.addAll(k6.f1185b.values());
                            for (H.E e5 : k6.f1185b.values()) {
                                e5.release().a(new RunnableC0004c(k6, 7, e5), O0.a());
                            }
                            k6.f1185b.clear();
                            interfaceFutureC0908a = mVar;
                        }
                    } finally {
                    }
                }
                interfaceFutureC0908a.a(new RunnableC0004c(a6, 1, iVar), a6.f65d);
                return "CameraX shutdownInternal";
            case 4:
                H.K k7 = (H.K) this.f341L;
                synchronized (k7.f1184a) {
                    k7.f1188e = iVar;
                }
                return "CameraRepository-deinit";
            case 9:
                P.k kVar = (P.k) this.f341L;
                kVar.f3366p = iVar;
                return "SettableFuture hashCode: " + kVar.hashCode();
            default:
                ((P.m) this.f341L).f3394e0 = iVar;
                return "SurfaceOutputImpl close future complete";
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, O3.y] */
    @Override // j2.b
    public Object e() {
        SQLiteDatabase a6;
        int i6 = this.f340H;
        Object obj = this.f341L;
        switch (i6) {
            case 23:
                i2.h hVar = (i2.h) ((InterfaceC1048c) obj);
                hVar.getClass();
                int i7 = C0919a.f7305e;
                ?? obj2 = new Object();
                obj2.f3285L = null;
                obj2.f3286M = new ArrayList();
                obj2.f3287Q = null;
                obj2.f3284H = "";
                HashMap hashMap = new HashMap();
                a6 = hVar.a();
                a6.beginTransaction();
                try {
                    C0919a c0919a = (C0919a) i2.h.E(a6.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new H.Z(hVar, hashMap, obj2, 5));
                    a6.setTransactionSuccessful();
                    return c0919a;
                } finally {
                }
            case 24:
                i2.h hVar2 = (i2.h) ((InterfaceC1049d) obj);
                long d6 = hVar2.f7729L.d() - hVar2.f7731Q.f7718d;
                a6 = hVar2.a();
                a6.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d6)};
                    Cursor rawQuery = a6.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            hVar2.q(rawQuery.getInt(0), EnumC0921c.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = a6.delete("events", "timestamp_ms < ?", strArr);
                    a6.setTransactionSuccessful();
                    a6.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            case 25:
                i2.h hVar3 = (i2.h) ((InterfaceC1048c) ((L4.a) obj).f1925i);
                a6 = hVar3.a();
                a6.beginTransaction();
                try {
                    a6.compileStatement("DELETE FROM log_event_dropped").execute();
                    a6.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + hVar3.f7729L.d()).execute();
                    a6.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                O3.y yVar = (O3.y) obj;
                Iterator it = ((Iterable) ((i2.h) ((InterfaceC1049d) yVar.f3285L)).c(new f3.p(6))).iterator();
                while (it.hasNext()) {
                    ((e3.m) yVar.f3286M).S((b2.i) it.next(), 1, false);
                }
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0177 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x00c8  */
    @Override // G1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(File file) {
        int available;
        byte[] bArr;
        HashMap hashMap;
        HashMap hashMap2;
        H1.b bVar;
        HashMap hashMap3;
        ArrayList arrayList = (ArrayList) this.f341L;
        G5.i.f("file", file);
        HashMap hashMap4 = H1.b.f1387m;
        int i6 = 0;
        if (!R1.a.b(H1.i.class)) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                available = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                bArr = new byte[available];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                R1.a.a(th, H1.i.class);
            }
            if (available >= 4) {
                ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, 4);
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                int i7 = wrap.getInt();
                int i8 = i7 + 4;
                if (available >= i8) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i7, O5.a.f3301a));
                    JSONArray names = jSONObject.names();
                    int length = names.length();
                    String[] strArr = new String[length];
                    for (int i9 = 0; i9 < length; i9++) {
                        strArr[i9] = names.getString(i9);
                    }
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    hashMap = new HashMap();
                    int i10 = 0;
                    while (i10 < length) {
                        String str = strArr[i10];
                        if (str != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i11 = 1;
                            while (i6 < length2) {
                                int i12 = jSONArray.getInt(i6);
                                iArr[i6] = i12;
                                i11 *= i12;
                                i6++;
                            }
                            int i13 = i11 * 4;
                            int i14 = i8 + i13;
                            if (i14 <= available) {
                                ByteBuffer wrap2 = ByteBuffer.wrap(bArr, i8, i13);
                                wrap2.order(ByteOrder.LITTLE_ENDIAN);
                                H1.a aVar = new H1.a(iArr);
                                wrap2.asFloatBuffer().get(aVar.f1386c, 0, i11);
                                hashMap.put(str, aVar);
                                i8 = i14;
                            }
                        }
                        i10++;
                        i6 = 0;
                    }
                    if (hashMap != null) {
                        hashMap2 = new HashMap();
                        if (!R1.a.b(H1.b.class)) {
                            try {
                                hashMap3 = H1.b.f1387m;
                            } catch (Throwable th2) {
                                R1.a.a(th2, H1.b.class);
                            }
                            for (Map.Entry entry : hashMap.entrySet()) {
                                String str2 = (String) entry.getKey();
                                if (!hashMap3.containsKey(entry.getKey()) || (str2 = (String) hashMap3.get(entry.getKey())) != null) {
                                    hashMap2.put(str2, entry.getValue());
                                }
                            }
                            if (hashMap2 != null) {
                                try {
                                    bVar = new H1.b(hashMap2);
                                } catch (Exception unused2) {
                                }
                                if (bVar != null) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        H1.e eVar = (H1.e) it.next();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(eVar.f1400a);
                                        sb.append('_');
                                        String n6 = AbstractC0025m0.n(sb, eVar.f1403d, "_rule");
                                        String str3 = eVar.f1402c;
                                        A.h hVar = new A.h(eVar, 5, bVar);
                                        File file2 = new File(H1.i.b(), n6);
                                        if (str3 != null && !file2.exists()) {
                                            new G1.m(str3, file2, hVar).execute(new String[0]);
                                        } else {
                                            hVar.f(file2);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            bVar = null;
                            if (bVar != null) {
                            }
                        }
                        hashMap3 = null;
                        while (r3.hasNext()) {
                        }
                        if (hashMap2 != null) {
                        }
                        bVar = null;
                        if (bVar != null) {
                        }
                    }
                    hashMap2 = null;
                    if (hashMap2 != null) {
                    }
                    bVar = null;
                    if (bVar != null) {
                    }
                }
            }
        }
        hashMap = null;
        if (hashMap != null) {
        }
        hashMap2 = null;
        if (hashMap2 != null) {
        }
        bVar = null;
        if (bVar != null) {
        }
    }

    @Override // io.sentry.x1
    public void g(u1 u1Var) {
        s1 s1Var = (s1) this.f341L;
        CompositePerformanceCollector compositePerformanceCollector = s1Var.f10330q;
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.d(u1Var);
        }
        r1 r1Var = s1Var.f10320f;
        TransactionOptions transactionOptions = s1Var.f10331r;
        if (transactionOptions.f8757g != null) {
            if (transactionOptions.f8756f) {
                ListIterator listIterator = s1Var.f10317c.listIterator();
                while (listIterator.hasNext()) {
                    u1 u1Var2 = (u1) listIterator.next();
                    if (!u1Var2.f10385f && u1Var2.f10381b == null) {
                        return;
                    }
                }
            }
            s1Var.m();
            return;
        }
        if (r1Var.f10249a) {
            s1Var.t(r1Var.f10250b, null);
        }
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        switch (this.f340H) {
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                O3.J.b((Intent) this.f341L);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((O3.L) this.f341L).f3196b.d(null);
                return;
            case 8:
                ((ScheduledFuture) this.f341L).cancel(false);
                return;
            default:
                u4.c cVar = (u4.c) this.f341L;
                G5.i.f("it", iVar);
                cVar.close();
                return;
        }
    }

    @Override // B.K
    public void i(z0 z0Var) {
        ((K) this.f341L).i(z0Var);
    }

    public H.H j(C1567k c1567k) {
        InputStream inputStream;
        Z1.b bVar = (Z1.b) this.f341L;
        URL url = (URL) c1567k.f12438L;
        String c6 = F6.c("CctTransportBackend");
        if (Log.isLoggable(c6, 4)) {
            Log.i(c6, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(bVar.f5332g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) c1567k.f12440Q;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    Q3.c cVar = bVar.f5326a;
                    C0668i c0668i = (C0668i) c1567k.f12439M;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C3.d dVar = (C3.d) cVar.f3867L;
                    C3.e eVar = new C3.e(bufferedWriter, dVar.f705H, dVar.f706L, dVar.f707M, dVar.f708Q);
                    eVar.f(c0668i);
                    eVar.h();
                    eVar.f710b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c7 = F6.c("CctTransportBackend");
                    if (Log.isLoggable(c7, 4)) {
                        Log.i(c7, String.format("Status Code: %d", valueOf));
                    }
                    F6.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    F6.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                        if (responseCode != 200) {
                            return new H.H(responseCode, null, 0L);
                        }
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        try {
                            if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                                inputStream = new GZIPInputStream(inputStream2);
                            } else {
                                inputStream = inputStream2;
                            }
                            try {
                                H.H h6 = new H.H(responseCode, null, a2.m.a(new BufferedReader(new InputStreamReader(inputStream))).f5456a);
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                return h6;
                            } finally {
                            }
                        } finally {
                        }
                    } else {
                        return new H.H(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                } finally {
                }
            } finally {
            }
        } catch (A3.b e5) {
            e = e5;
            F6.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new H.H(400, null, 0L);
        } catch (ConnectException e6) {
            e = e6;
            F6.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new H.H(500, null, 0L);
        } catch (UnknownHostException e7) {
            e = e7;
            F6.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new H.H(500, null, 0L);
        } catch (IOException e8) {
            e = e8;
            F6.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new H.H(400, null, 0L);
        }
    }

    public void k(Bitmap bitmap) {
        io.flutter.plugins.googlemaps.A a6 = (io.flutter.plugins.googlemaps.A) this.f341L;
        if (bitmap == null) {
            a6.b(new C1097y("Snapshot failure", "Unable to take snapshot", null));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        a6.a(byteArray);
    }

    @Override // g.InterfaceC0998b
    public void p(Object obj) {
        ((U1.w) this.f341L).invoke((C0997a) obj);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        ITransaction iTransaction = (ITransaction) this.f341L;
        int i6 = ActivityLifecycleIntegration.f8825p0;
        iScope.withTransaction(new A.h(iTransaction, 21, iScope));
    }

    public /* synthetic */ C0036y(Object obj, int i6, Object obj2) {
        this.f340H = i6;
        this.f341L = obj2;
    }
}
