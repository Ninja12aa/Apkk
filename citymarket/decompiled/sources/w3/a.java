package w3;

import android.content.Context;
import android.net.Uri;
import com.artech.base.synchronization.GXOfflineDatabase;
import com.artech.base.synchronization.bc.SdtGxPendingEvent;
import com.artech.base.synchronization.dbcreate.Reorganization;
import com.artech.base.synchronization.dbcreate.reorg;
import com.artech.base.synchronization.dps.getpendingeventandcheckpointsbytimestamp;
import com.artech.base.synchronization.dps.getpendingeventbytimestamp;
import com.genexus.android.core.base.synchronization.SynchronizationSendAlarm;
import com.genexus.android.websockets.WebSocketClient;
import com.medallia.digital.mobilesdk.o2;
import e3.h;
import e3.t0;
import e3.z;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.sql.SQLException;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import m9.e;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import r3.f;
import u3.b0;
import u3.f0;
import u3.g0;
import u3.q;
import v4.k;
import x3.v;
import x3.w;
import y3.d0;

/* loaded from: classes.dex */
public class a implements d2.a, b0 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f35414d = false;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f35415e = false;

    /* renamed from: a, reason: collision with root package name */
    private final Context f35416a;

    /* renamed from: b, reason: collision with root package name */
    private final z f35417b;

    /* renamed from: c, reason: collision with root package name */
    private final u3.c f35418c = g0.f34470o.a();

    /* renamed from: w3.a$a, reason: collision with other inner class name */
    public enum EnumC0312a {
        Automatic,
        Manual,
        AfterElapsedTime
    }

    public enum b {
        WhenConnected,
        UserDefined,
        Never
    }

    public a(Context context, z zVar) {
        this.f35416a = context;
        this.f35417b = zVar;
    }

    private JSONArray u(LinkedHashMap linkedHashMap) {
        JSONArray jSONArray = new JSONArray();
        for (String str : linkedHashMap.keySet()) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(str);
            jSONArray2.put(linkedHashMap.get(str));
            jSONArray.put(jSONArray2);
        }
        g0.f34465j.q(3, "SyncHelper", "jsonParameters" + jSONArray.toString());
        return jSONArray;
    }

    private Date v() {
        Date date = new Date();
        date.setTime(date.getTime() - TimeZone.getDefault().getOffset(date.getTime()));
        return date;
    }

    private LinkedHashMap w() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String d10 = b2.a.f5233a.d();
        try {
            if (!new File(d10).exists()) {
                return linkedHashMap;
            }
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(d10));
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (IOException | ClassNotFoundException unused) {
            }
            return linkedHashMap2;
        } catch (IOException | ClassNotFoundException unused2) {
            return linkedHashMap;
        }
    }

    private void x(JSONArray jSONArray) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2.a.f5233a.l()), "UTF-8");
            outputStreamWriter.write(jSONArray.toString());
            outputStreamWriter.close();
        } catch (IOException unused) {
        }
    }

    @Override // u3.b0
    public void a() {
        m(null, null);
    }

    @Override // u3.b0
    public long b() {
        return this.f35418c.c("send_last_time", 0L);
    }

    @Override // u3.b0
    public void c(String str) {
        String t10 = b2.a.f5233a.t();
        if (v.d(str)) {
            d0.b(str);
        } else if (v.d(t10)) {
            d0.b(t10);
        }
    }

    @Override // u3.b0
    public long d() {
        return this.f35418c.c("sync_last_time", 0L);
    }

    @Override // u3.b0
    public int e() {
        if (!b2.a.f5233a.u()) {
            return 0;
        }
        SdtGxPendingEvent sdtGxPendingEvent = new SdtGxPendingEvent(b2.a.f5233a.w());
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventid(UUID.randomUUID());
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(v());
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventbc("");
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventaction((short) 1);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventdata("__checkpoint__");
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus((short) 51);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventfiles("");
        if (sdtGxPendingEvent.q() == null) {
            return 0;
        }
        sdtGxPendingEvent.q().g();
        if (!sdtGxPendingEvent.l()) {
            return 0;
        }
        g0.f34465j.c("Cannot save check point ");
        g0.f34465j.c(sdtGxPendingEvent.d().toString());
        return 0;
    }

    @Override // u3.b0
    public void f(LinkedHashMap linkedHashMap) {
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(b2.a.f5233a.d()));
            objectOutputStream.writeObject(linkedHashMap);
            objectOutputStream.close();
        } catch (IOException unused) {
        }
    }

    @Override // u3.b0
    public int g(boolean z10, boolean z11) {
        InputStream inputStream;
        InputStream inputStream2;
        if (f35415e) {
            if (!z11) {
                g0.f34465j.k(3, "SyncHelper", "callSynchronizer not run because Received is already running");
                return 8;
            }
            q qVar = g0.f34465j;
            String str = "callSynchronizer wait because another Receive is already running (Sync.Receive) ";
            while (true) {
                qVar.q(3, "SyncHelper", str);
                if (!f35415e) {
                    break;
                }
                w.a(500L);
                qVar = g0.f34465j;
                str = "wait to another Receive to finish";
            }
            g0.f34465j.q(3, "SyncHelper", "callSynchronizer finish wait, start new (Sync.Receive) ");
        }
        f35414d = true;
        f35415e = true;
        if (i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).size() > 0) {
            if (this.f35417b.a0() && this.f35417b.Q()) {
                g0.f34465j.q(3, "SyncHelper", "callOfflineReplicator (Sync.Send) from callSynchronizer (Sync.Receive) ");
                c.c();
                f35414d = true;
            }
            if (i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).size() > 0) {
                g0.f34465j.p(3, "SyncHelper", " Has Pending events, cannot do a receive.");
                return 3;
            }
        }
        try {
            try {
                String I = this.f35417b.I();
                if (g0.f34473r.i(I)) {
                    String a10 = this.f35417b.f27247h.a(I);
                    JSONArray jSONArray = new JSONArray();
                    LinkedHashMap w10 = w();
                    if (z10) {
                        jSONArray = u(w10);
                    }
                    GXOfflineDatabase j10 = v4.d.j(v.i(I));
                    String i10 = j10.i();
                    f0 f0Var = null;
                    try {
                        try {
                            f0 z12 = g0.f34461f.z(a10, jSONArray, i10);
                            if (z12.b() && (inputStream2 = z12.f34451c) != null) {
                                Integer k10 = j10.k(inputStream2);
                                if (k10.intValue() != 0) {
                                    g0.f34465j.p(3, "SyncHelper", "Metadata error code received. Code: " + k10);
                                }
                                int intValue = k10.intValue();
                                if (intValue == 1) {
                                    InputStream inputStream3 = z12.f34451c;
                                    if (inputStream3 != null) {
                                        inputStream3.close();
                                    }
                                    f35414d = false;
                                    f35415e = false;
                                    return 51;
                                }
                                if (intValue == 2) {
                                    InputStream inputStream4 = z12.f34451c;
                                    if (inputStream4 != null) {
                                        inputStream4.close();
                                    }
                                    f35414d = false;
                                    f35415e = false;
                                    return 52;
                                }
                                if (intValue == 3) {
                                    InputStream inputStream5 = z12.f34451c;
                                    if (inputStream5 != null) {
                                        inputStream5.close();
                                    }
                                    f35414d = false;
                                    f35415e = false;
                                    return 53;
                                }
                                g0.f34465j.q(3, "SyncHelper", "Start invoke local sync proc");
                                k.a();
                                try {
                                    j10.h();
                                    InputStream inputStream6 = z12.f34451c;
                                    if (inputStream6 != null) {
                                        inputStream6.close();
                                    }
                                    g0.f34465j.q(3, "SyncHelper", "End invoke local sync proc");
                                    g0.f34465j.q(3, "SyncHelper", "Local sync commit changes");
                                    for (Map.Entry entry : j10.j().entrySet()) {
                                        w10.put((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    f(w10);
                                    JSONArray u10 = u(w10);
                                    x(u10);
                                    g0.f34465j.q(3, "SyncHelper", "DATABASE SYNCHRONIZATION FINISHED");
                                    g0.f34465j.q(3, "SyncHelper", "Database file: " + b2.a.f5233a.n());
                                    g0.f34465j.q(3, "SyncHelper", "Hashes file: " + b2.a.f5233a.l());
                                    InputStream inputStream7 = g0.f34461f.z(a10 + "&event=gxconfirmsync", u10, i10).f34451c;
                                    if (inputStream7 != null) {
                                        inputStream7.close();
                                    }
                                    n(new Date().getTime());
                                    k.c();
                                    InputStream inputStream8 = z12.f34451c;
                                    if (inputStream8 != null) {
                                        inputStream8.close();
                                    }
                                    return 0;
                                } catch (Throwable th) {
                                    k.c();
                                    throw th;
                                }
                            }
                            g0.f34465j.p(3, "SyncHelper", "Invalid sync response from server");
                            InputStream inputStream9 = z12.f34451c;
                            if (inputStream9 != null) {
                                inputStream9.close();
                            }
                        } catch (IOException e10) {
                            g0.f34465j.o(3, "SyncHelper", "Error calling when receiving the sync's json response from server", e10);
                        }
                    } catch (Throwable th2) {
                        if (0 != 0 && (inputStream = f0Var.f34451c) != null) {
                            inputStream.close();
                        }
                        throw th2;
                    }
                } else {
                    g0.f34465j.p(3, "SyncHelper", "Could not get syncronizer:" + I);
                }
            } catch (IOException e11) {
                g0.f34465j.o(3, "SyncHelper", "Error running callSynchronizer method", e11);
            }
            return 99;
        } finally {
            f35414d = false;
            f35415e = false;
        }
    }

    @Override // u3.b0
    public f h(String str) {
        r3.k kVar = new r3.k();
        kVar.b("PendingEventStatus", str);
        f fVar = new f();
        getpendingeventandcheckpointsbytimestamp getpendingeventandcheckpointsbytimestampVar = new getpendingeventandcheckpointsbytimestamp(this.f35417b.x());
        k.a();
        try {
            getpendingeventandcheckpointsbytimestampVar.a(kVar);
            for (Object obj : (List) kVar.a("ReturnValue")) {
                if (obj instanceof r3.b) {
                    fVar.add((r3.b) obj);
                }
            }
            return fVar;
        } finally {
            k.c();
        }
    }

    @Override // u3.b0
    public f i(String str) {
        r3.k kVar = new r3.k();
        kVar.b("PendingEventStatus", str);
        f fVar = new f();
        getpendingeventbytimestamp getpendingeventbytimestampVar = new getpendingeventbytimestamp(this.f35417b.x());
        k.a();
        try {
            getpendingeventbytimestampVar.a(kVar);
            for (Object obj : (List) kVar.a("ReturnValue")) {
                if (obj instanceof r3.b) {
                    fVar.add((r3.b) obj);
                }
            }
            return fVar;
        } finally {
            k.c();
        }
    }

    @Override // d2.a
    public void j(String str, String str2, String str3, TreeMap treeMap) {
        String replace = str.replace("\\", ".");
        t0 f10 = this.f35417b.h().f(replace);
        if (f10 == null) {
            g0.f34465j.p(3, "SyncHelper", "Error in method processBCBlobsBeforeSaved, BC not found" + replace);
            return;
        }
        for (h hVar : f10.e()) {
            if (hVar.d1()) {
                String name = hVar.getName();
                try {
                    treeMap.put(name, new e(str3).j(name + "_GXI", null));
                } catch (m9.d unused) {
                }
            }
        }
    }

    @Override // u3.b0
    public boolean k() {
        long L = this.f35417b.L();
        long time = new Date().getTime();
        long b10 = b();
        if (b10 == 0 || time - b10 >= L * 1000) {
            w3.b.a().c();
            return true;
        }
        g0.f34465j.q(3, "SyncHelper", "MinTimeBetweenSends time not happened yet.");
        new SynchronizationSendAlarm().b(this.f35416a);
        g0.f34465j.b("set sync Send alarm after elapsed time");
        return true;
    }

    @Override // d2.a
    public String l(String str, String str2, String str3, String str4, TreeMap treeMap, m9.c cVar) {
        String replace = str.replace("\\", ".");
        t0 f10 = this.f35417b.h().f(replace);
        if (f10 != null) {
            int i10 = 0;
            for (h hVar : f10.e()) {
                if (hVar.d1()) {
                    String name = hVar.getName();
                    try {
                        e eVar = new e(str3);
                        String e10 = eVar.e(name);
                        String str5 = (String) treeMap.get(name);
                        String j10 = new e(str4).j(name + "_GXI", null);
                        if (j10 == null || str5 == null || !j10.equalsIgnoreCase(str5) || !str2.equalsIgnoreCase("upd")) {
                            Uri parse = Uri.parse(e10);
                            if ("file".equalsIgnoreCase(parse.getScheme())) {
                                e10 = parse.getPath();
                            }
                            File file = new File(e10);
                            if (file.exists()) {
                                String name2 = file.getName();
                                String str6 = b2.a.f5233a.g("upload") + o2.f23978c + name2;
                                try {
                                    FileUtils.copyFile(file, new File(str6));
                                } catch (IOException unused) {
                                }
                                if (new File(str6).exists()) {
                                    eVar.k(name, String.format("<!gxfile%s!>", String.valueOf(i10)));
                                    cVar.n("./" + name2);
                                    i10++;
                                    str3 = eVar.toString();
                                }
                            }
                        } else {
                            eVar.m(name);
                            str3 = eVar.toString();
                        }
                    } catch (m9.d unused2) {
                    }
                }
            }
        } else {
            g0.f34465j.p(3, "SyncHelper", "Error in method replaceBCBlobsAfterSave, BC not found" + replace);
        }
        return str3;
    }

    @Override // u3.b0
    public void m(String str, String str2) {
        if (!v.d(str)) {
            str = b2.a.f5233a.l();
        }
        d0.c(str);
        if (v.d(str2)) {
            d0.c(str2);
        } else {
            d0.c(b2.a.f5233a.d());
        }
    }

    @Override // u3.b0
    public void n(long j10) {
        this.f35418c.setLong("sync_last_time", j10);
    }

    @Override // u3.b0
    public void o(long j10) {
        this.f35418c.setLong("send_last_time", j10);
    }

    @Override // u3.b0
    public int p() {
        String I = this.f35417b.I();
        if (!g0.f34473r.i(I)) {
            g0.f34465j.p(3, "SyncHelper", "Could not get syncronizer:" + I);
            return 3;
        }
        String a10 = this.f35417b.f27247h.a(I);
        try {
            f0 z10 = g0.f34461f.z(a10 + "&event=gxchecksync", u(w()), v4.d.j(v.i(I)).i());
            StringWriter stringWriter = new StringWriter();
            IOUtils.copy(z10.f34451c, stringWriter);
            m9.c k10 = new m9.c(stringWriter.toString()).k(0);
            if (k10 != null) {
                return Integer.parseInt(k10.l(4));
            }
        } catch (IOException | NumberFormatException | m9.d unused) {
        }
        return 3;
    }

    @Override // u3.b0
    public JSONArray q() {
        JSONArray jSONArray = new JSONArray();
        String l10 = b2.a.f5233a.l();
        try {
            if (!new File(l10).exists()) {
                return jSONArray;
            }
            FileInputStream fileInputStream = new FileInputStream(l10);
            String str = "";
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, "UTF-8");
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                str = str + readLine;
            }
            JSONArray jSONArray2 = new JSONArray(str);
            try {
                inputStreamReader.close();
            } catch (IOException | JSONException unused) {
            }
            return jSONArray2;
        } catch (IOException | JSONException unused2) {
            return jSONArray;
        }
    }

    @Override // u3.b0
    public LinkedHashMap r(JSONArray jSONArray) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONArray optJSONArray = jSONArray.optJSONArray(i10);
            if (optJSONArray != null) {
                linkedHashMap.put(optJSONArray.optString(0), optJSONArray.optString(1));
            }
        }
        return linkedHashMap;
    }

    @Override // u3.b0
    public void s(f fVar) {
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            SdtGxPendingEvent sdtGxPendingEvent = new SdtGxPendingEvent(this.f35417b.x());
            UUID fromString = UUID.fromString(bVar.k("EventId"));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventid(fromString);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventaction(Short.parseShort(bVar.k("EventAction")));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(h2.d0.charToTimeREST(bVar.k("EventTimestamp")));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventbc(bVar.k("EventBC"));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventdata(bVar.k("EventData"));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventextras(bVar.k("EventExtras"));
            String k10 = bVar.k("EventStatus");
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus(Short.parseShort(k10));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventerrors(bVar.k("EventErrors"));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventfiles(bVar.k("EventFiles"));
            if (sdtGxPendingEvent.q() != null) {
                try {
                    k.a();
                    sdtGxPendingEvent.q().j("INS");
                    sdtGxPendingEvent.q().g();
                    if (sdtGxPendingEvent.a()) {
                        k.b();
                    }
                    g0.f34465j.q(3, "SyncHelper", "Save sucessfully " + fromString + " , " + k10);
                    k.c();
                } catch (Throwable th) {
                    k.c();
                    throw th;
                }
            }
        }
    }

    @Override // u3.b0
    public void t(boolean z10) {
        if (z10) {
            new Reorganization().c();
        } else {
            try {
                new reorg(-1).i();
            } catch (SQLException unused) {
            }
        }
    }
}
