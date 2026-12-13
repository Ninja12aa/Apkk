package C0;

import J5.C0138p;
import U.C0279d;
import U.InterfaceC0278c;
import Y4.InterfaceC0323a;
import a1.AbstractC0350b;
import android.content.ClipData;
import android.content.ClipDescription;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import b3.C0436a;
import b3.EnumC0438c;
import c5.C0535d;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.StorageRegistrar;
import g3.InterfaceC0754b;
import h.C0776a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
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
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.C1141v;
import u5.C1290b;
import v0.AbstractC1343F;
import v0.C1338A;
import v0.C1340C;
import v0.C1360c;
import v0.C1361d;
import v0.C1372o;
import v0.InterfaceC1346I;
import w0.AbstractC1404c;
import y0.C1521p;
import y0.InterfaceC1514i;

/* renamed from: C0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0030x implements InterfaceC1514i, D2.l, z0.s, Continuation, L0.x, h.b, Z6.c, B5.a, Z4.c, g8.b, InterfaceC0754b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1036a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1037b;

    public /* synthetic */ C0030x(D0.a aVar, S0.B b9, P0.g gVar, IOException iOException, boolean z8) {
        this.f1036a = 9;
        this.f1037b = gVar;
    }

    @Override // B5.a
    public void a(B5.b bVar) {
        switch (this.f1036a) {
            case 24:
                C0535d c0535d = (C0535d) this.f1037b;
                c0535d.getClass();
                c0535d.f9840c.set((W4.b) bVar.get());
                break;
            default:
                C0535d c0535d2 = (C0535d) this.f1037b;
                c0535d2.getClass();
                c0535d2.f9840c.set((InterfaceC0323a) bVar.get());
                break;
        }
    }

    @Override // h.b
    public void b(Object obj) {
        ((R7.d) this.f1037b).invoke((C0776a) obj);
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        SQLiteDatabase a2;
        Object obj = this.f1037b;
        boolean z8 = false;
        switch (this.f1036a) {
            case 28:
                f3.h hVar = (f3.h) ((f3.c) obj);
                hVar.getClass();
                int i9 = C0436a.f9393e;
                J5.B b9 = new J5.B(17, z8);
                b9.f3831c = null;
                b9.f3832d = new ArrayList();
                b9.f3833e = null;
                b9.f3830b = StringUtils.EMPTY;
                HashMap hashMap = new HashMap();
                a2 = hVar.a();
                a2.beginTransaction();
                try {
                    C0436a c0436a = (C0436a) f3.h.h(a2.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C0138p(hVar, hashMap, b9, 6));
                    a2.setTransactionSuccessful();
                    return c0436a;
                } finally {
                }
            default:
                f3.h hVar2 = (f3.h) ((f3.d) obj);
                long d4 = hVar2.f11958b.d() - hVar2.f11960d.f11947d;
                a2 = hVar2.a();
                a2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d4)};
                    Cursor rawQuery = a2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            hVar2.e(rawQuery.getInt(0), EnumC0438c.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = a2.delete("events", "timestamp_ms < ?", strArr);
                    a2.setTransactionSuccessful();
                    a2.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0182 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x00d3  */
    @Override // D2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(File file) {
        int available;
        byte[] bArr;
        HashMap hashMap;
        char c3;
        int i9;
        HashMap hashMap2;
        E2.b bVar;
        HashMap hashMap3;
        char c9 = 4;
        int i10 = 1;
        ArrayList arrayList = (ArrayList) this.f1037b;
        kotlin.jvm.internal.k.f(file, "file");
        HashMap hashMap4 = E2.b.m;
        int i11 = 0;
        if (!O2.a.b(E2.f.class)) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                available = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                bArr = new byte[available];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                O2.a.a(th, E2.f.class);
            }
            if (available >= 4) {
                ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, 4);
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                int i12 = wrap.getInt();
                int i13 = i12 + 4;
                if (available >= i13) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i12, P7.a.f5348a));
                    JSONArray names = jSONObject.names();
                    int length = names.length();
                    String[] strArr = new String[length];
                    for (int i14 = 0; i14 < length; i14++) {
                        strArr[i14] = names.getString(i14);
                    }
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    hashMap = new HashMap();
                    int i15 = 0;
                    while (i15 < length) {
                        String str = strArr[i15];
                        if (str == null) {
                            c3 = c9;
                            i9 = i10;
                        } else {
                            c3 = c9;
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            i9 = i10;
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i16 = i9;
                            while (i11 < length2) {
                                int i17 = jSONArray.getInt(i11);
                                iArr[i11] = i17;
                                i16 *= i17;
                                i11++;
                            }
                            int i18 = i16 * 4;
                            int i19 = i13 + i18;
                            if (i19 <= available) {
                                ByteBuffer wrap2 = ByteBuffer.wrap(bArr, i13, i18);
                                wrap2.order(ByteOrder.LITTLE_ENDIAN);
                                E2.a aVar = new E2.a(iArr);
                                wrap2.asFloatBuffer().get(aVar.f2025c, 0, i16);
                                hashMap.put(str, aVar);
                                i13 = i19;
                            }
                        }
                        i15++;
                        c9 = c3;
                        i10 = i9;
                        i11 = 0;
                    }
                    if (hashMap != null) {
                        hashMap2 = new HashMap();
                        if (!O2.a.b(E2.b.class)) {
                            try {
                                hashMap3 = E2.b.m;
                            } catch (Throwable th2) {
                                O2.a.a(th2, E2.b.class);
                            }
                            for (Map.Entry entry : hashMap.entrySet()) {
                                String str2 = (String) entry.getKey();
                                if (!hashMap3.containsKey(entry.getKey()) || (str2 = (String) hashMap3.get(entry.getKey())) != null) {
                                    hashMap2.put(str2, entry.getValue());
                                }
                            }
                            if (hashMap2 != null) {
                                try {
                                    bVar = new E2.b(hashMap2);
                                } catch (Exception unused2) {
                                }
                                if (bVar != null) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        E2.c cVar = (E2.c) it.next();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(cVar.f2037a);
                                        sb.append('_');
                                        String m = B2.v.m(sb, cVar.f2040d, "_rule");
                                        D0.b bVar2 = new D0.b(2, cVar, bVar);
                                        File file2 = new File(E2.f.b(), m);
                                        String str3 = cVar.f2039c;
                                        if (str3 == null || file2.exists()) {
                                            bVar2.d(file2);
                                        } else {
                                            new D2.m(str3, file2, bVar2).execute(new String[0]);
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
                        while (r2.hasNext()) {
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

    @Override // L0.x
    public int e(Object obj) {
        L0.o oVar = (L0.o) obj;
        oVar.getClass();
        C1372o c1372o = (C1372o) this.f1037b;
        String str = c1372o.f16970n;
        String str2 = oVar.f4187b;
        return ((str2.equals(str) || str2.equals(L0.y.b(c1372o))) && oVar.c(c1372o, false) && oVar.d(c1372o)) ? 1 : 0;
    }

    @Override // z0.s
    public void f(long j9, C1521p c1521p) {
        switch (this.f1036a) {
            case 12:
                AbstractC0350b.f(j9, c1521p, (a1.I[]) ((p2.b) this.f1037b).f14913c);
                break;
            default:
                AbstractC0350b.g(j9, c1521p, (a1.I[]) ((s3.k) this.f1037b).f16022c);
                break;
        }
    }

    @Override // g8.b
    public Object g(i8.b bVar) {
        return (i8.c) this.f1037b;
    }

    @Override // Z6.c
    public void h(Object obj) {
        boolean z8 = false;
        if (obj != null) {
            try {
                z8 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e9) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e9);
            }
        }
        ((D2.p) ((C0030x) this.f1037b).f1037b).h(z8);
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        com.google.firebase.storage.g lambda$getComponents$0;
        lambda$getComponents$0 = ((StorageRegistrar) this.f1037b).lambda$getComponents$0(rVar);
        return lambda$getComponents$0;
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        switch (this.f1036a) {
            case 0:
                ((InterfaceC1346I) obj).C((C1338A) this.f1037b);
                break;
            case 1:
                ((InterfaceC1346I) obj).t((C1361d) this.f1037b);
                break;
            case 2:
                ((InterfaceC1346I) obj).y((x0.c) this.f1037b);
                break;
            case 3:
                ((InterfaceC1346I) obj).C(((I) this.f1037b).f636a.f654N);
                break;
            case 4:
                ((InterfaceC1346I) obj).w((C1340C) this.f1037b);
                break;
            case 5:
                ((InterfaceC1346I) obj).m((x4.i0) this.f1037b);
                break;
            case 6:
            default:
                D0.l lVar = (D0.l) obj;
                lVar.getClass();
                lVar.f1309w = ((P0.g) this.f1037b).f5263a;
                break;
            case 7:
                ((D0.l) obj).f1301o = (AbstractC1343F) this.f1037b;
                break;
            case 8:
                D0.l lVar2 = (D0.l) obj;
                int i9 = lVar2.f1311y;
                C0014g c0014g = (C0014g) this.f1037b;
                lVar2.f1311y = i9 + c0014g.f876g;
                lVar2.f1312z += c0014g.f874e;
                break;
        }
    }

    public K0.g j(p2.b bVar) {
        W2.b bVar2 = (W2.b) this.f1037b;
        String o8 = AbstractC1404c.o("CctTransportBackend");
        boolean isLoggable = Log.isLoggable(o8, 4);
        URL url = (URL) bVar.f14913c;
        if (isLoggable) {
            Log.i(o8, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(bVar2.f7267g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) bVar.f14912b;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C1360c c1360c = bVar2.f7261a;
                    X2.i iVar = (X2.i) bVar.f14914d;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    w5.d dVar = (w5.d) c1360c.f16873a;
                    w5.e eVar = new w5.e(bufferedWriter, dVar.f17317a, dVar.f17318b, dVar.f17319c, dVar.f17320d);
                    eVar.f(iVar);
                    eVar.h();
                    eVar.f17322b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String o9 = AbstractC1404c.o("CctTransportBackend");
                    if (Log.isLoggable(o9, 4)) {
                        Log.i(o9, String.format("Status Code: %d", valueOf));
                    }
                    AbstractC1404c.d(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_TYPE), "CctTransportBackend", "Content-Type: %s");
                    AbstractC1404c.d(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new K0.g(responseCode, new URL(httpURLConnection.getHeaderField(HttpHeaders.LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new K0.g(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING)) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            K0.g gVar = new K0.g(responseCode, null, X2.m.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f7401a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return gVar;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e9) {
            e = e9;
            AbstractC1404c.h(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new K0.g(500, null, 0L);
        } catch (UnknownHostException e10) {
            e = e10;
            AbstractC1404c.h(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new K0.g(500, null, 0L);
        } catch (IOException e11) {
            e = e11;
            AbstractC1404c.h(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new K0.g(400, null, 0L);
        } catch (C1290b e12) {
            e = e12;
            AbstractC1404c.h(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new K0.g(400, null, 0L);
        }
    }

    public boolean k(D0.n nVar, int i9, Bundle bundle) {
        InterfaceC0278c interfaceC0278c;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 25 && (i9 & 1) != 0) {
            try {
                ((W.h) nVar.f1314b).h();
                Parcelable parcelable = (Parcelable) ((W.h) nVar.f1314b).d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e9) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e9);
                return false;
            }
        }
        ClipDescription description = ((W.h) nVar.f1314b).getDescription();
        W.h hVar = (W.h) nVar.f1314b;
        ClipData clipData = new ClipData(description, new ClipData.Item(hVar.e()));
        if (i10 >= 31) {
            interfaceC0278c = new D0.n(clipData, 2);
        } else {
            C0279d c0279d = new C0279d();
            c0279d.f6668b = clipData;
            c0279d.f6669c = 2;
            interfaceC0278c = c0279d;
        }
        interfaceC0278c.g(hVar.i());
        interfaceC0278c.e(bundle);
        return U.L.i((C1141v) this.f1037b, interfaceC0278c.build()) == null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        ((com.google.crypto.tink.internal.r) this.f1037b).getClass();
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public /* synthetic */ C0030x(D0.a aVar, Object obj, int i9) {
        this.f1036a = i9;
        this.f1037b = obj;
    }

    public /* synthetic */ C0030x(Object obj, int i9) {
        this.f1036a = i9;
        this.f1037b = obj;
    }
}
