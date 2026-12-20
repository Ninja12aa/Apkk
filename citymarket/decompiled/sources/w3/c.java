package w3;

import c3.g;
import com.artech.base.synchronization.bc.SdtGxPendingEvent;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.android.websockets.WebSocketClient;
import e3.s0;
import e3.t0;
import e3.u0;
import h2.d0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r3.f;
import u3.g0;
import u3.q;
import v4.k;
import x3.r;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f35430a = false;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f35431b = false;

    private static boolean a(StringBuilder sb2, JSONArray jSONArray, String str, ArrayList arrayList) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString(PropertyTypeAPI.PROPERTY_KEY);
                String string2 = jSONObject.getString(PropertyTypeAPI.PROPERTY_VALUE);
                if (i10 > 0) {
                    sb2.append(str);
                }
                sb2.append("[");
                sb2.append(string);
                sb2.append("] = ?");
                arrayList.add(string2);
            } catch (JSONException unused) {
                g0.f34465j.p(3, "SyncSendHelper", "items must have a Key-Value pair.");
                return false;
            }
        }
        return true;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private static boolean b(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static int c() {
        int f10;
        if (f35431b) {
            g0.f34465j.k(3, "SyncSendHelper", "callOfflineReplicator not run because Send is already running");
            return 8;
        }
        a.f35414d = true;
        f35431b = true;
        c3.c a10 = g0.f34456a.s(f3.b.Online).a("GeneXus.SD.Synchronization.OfflineEventReplicator");
        g0.f34465j.q(3, "SyncSendHelper", "Call OfflineEventReplicator.");
        if (g0.f34474s.i("51").size() > 0) {
            g0.f34465j.q(3, "SyncSendHelper", "Has Checkpoint, sent by batches.");
            f h10 = g0.f34474s.h(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            f10 = 0;
            while (true) {
                if ((f10 != 0 && f10 != 6 && f10 != 7) || h10.size() <= 0) {
                    break;
                }
                ArrayList arrayList = new ArrayList();
                f fVar = new f();
                Iterator<E> it = h10.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    r3.b bVar = (r3.b) it.next();
                    if (Short.valueOf(Short.parseShort(bVar.a("EventStatus").toString())).shortValue() == 51) {
                        arrayList.add(bVar.a("EventId").toString());
                        if (z10) {
                            break;
                        }
                    } else {
                        fVar.add(bVar);
                        z10 = true;
                    }
                }
                g0.f34465j.q(3, "SyncSendHelper", "Process Batch send. Events. " + fVar.size() + " checkpoints " + arrayList.size());
                if (fVar.size() > 0) {
                    f10 = f(a10, fVar);
                }
                if (f10 == 0 || f10 == 6 || f10 == 7) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        e((String) it2.next());
                    }
                }
                h10 = g0.f34474s.h(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
        } else {
            f10 = f(a10, g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
        }
        g0.f34465j.q(3, "SyncSendHelper", "End Call ProcedureReplicator.");
        a.f35414d = false;
        f35431b = false;
        return f10;
    }

    private static void d(SdtGxPendingEvent sdtGxPendingEvent, Short sh) {
        if (sh.shortValue() == 3) {
            String str = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventfiles();
            if (g0.f34473r.i(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() > 0) {
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            String string = jSONArray.getString(i10);
                            if (string != null && string.startsWith("./")) {
                                string = b2.a.f5233a.g("upload") + string.substring(1);
                            }
                            File file = new File(string);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    private static void e(String str) {
        UUID strToGuid = d0.strToGuid(str);
        SdtGxPendingEvent sdtGxPendingEvent = new SdtGxPendingEvent(g0.f34456a.m().x());
        k.a();
        try {
            sdtGxPendingEvent.x(strToGuid);
            if (!sdtGxPendingEvent.p()) {
                g0.f34465j.p(3, "SyncSendHelper", "Pending event not found" + str);
            } else if (sdtGxPendingEvent.q() != null) {
                sdtGxPendingEvent.q().j("DLT");
                sdtGxPendingEvent.q().g();
                if (sdtGxPendingEvent.a()) {
                    k.b();
                } else {
                    g0.f34465j.p(3, "SyncSendHelper", "Delete pending failed, not commit " + sdtGxPendingEvent.q().a().toString());
                }
                g0.f34465j.q(3, "SyncSendHelper", "Delete sucessfully " + str);
            }
            k.c();
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }

    public static int f(c3.c cVar, f fVar) {
        int i10;
        r3.k kVar = new r3.k();
        g0.f34465j.q(3, "SyncSendHelper", "OfflineEventReplicator sending " + fVar.size() + " events.");
        if (fVar.size() > 0) {
            g0.f34465j.q(3, "SyncSendHelper", "Call ProcedureReplicator. input: " + String.valueOf(fVar.size()));
            Iterator<E> it = fVar.iterator();
            while (it.hasNext()) {
                if (!g((r3.b) it.next())) {
                    g0.f34465j.p(3, "SyncSendHelper", "uploadFilesFromPendingEvents failed, cannot send.");
                    return 2;
                }
            }
            kVar.b("GxPendingEvents", fVar);
            String str = g0.f34456a.get().o() + "." + g0.f34456a.get().p();
            r3.b j10 = r3.d.j("GeneXus.SD.Synchronization.SynchronizationInfo");
            j10.b("GxAppVersion", str);
            j10.b("Synchronizer", g0.f34456a.get().I());
            kVar.b("GxSyncroInfo", j10);
            g d10 = cVar.d(kVar);
            if (!d10.f()) {
                g0.f34465j.p(3, "SyncSendHelper", "Error calling ProcedureReplicator " + d10.b());
                return 3;
            }
            g0.f34474s.o(new Date().getTime());
            s0 v10 = g0.f34456a.get().h().v("GeneXus.SD.Synchronization.SynchronizationEventResultList");
            if (v10 == null) {
                g0.f34465j.p(3, "SyncSendHelper", "Error calling ProcedureReplicator , output SDT not found");
                f35430a = false;
                a.f35414d = false;
                f35431b = false;
                return 3;
            }
            u0 u0Var = new u0("PedingsEvents", true, v10.i());
            t0 t0Var = new t0("");
            t0Var.f27214c.f27142s.add(u0Var);
            r3.b f10 = r3.d.f(t0Var);
            f10.b(u0Var.getName(), kVar.a("EventResults"));
            f fVar2 = (f) f10.a(u0Var.getName());
            f fVar3 = new f();
            Iterator<E> it2 = fVar2.iterator();
            while (it2.hasNext()) {
                r3.b bVar = (r3.b) it2.next();
                String obj = bVar.a("EventId").toString();
                UUID strToGuid = d0.strToGuid(obj);
                SdtGxPendingEvent sdtGxPendingEvent = new SdtGxPendingEvent(g0.f34456a.m().x());
                k.a();
                try {
                    sdtGxPendingEvent.x(strToGuid);
                    if (sdtGxPendingEvent.p()) {
                        String obj2 = bVar.a("EventStatus").toString();
                        Short valueOf = Short.valueOf(Short.parseShort(obj2));
                        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus(valueOf.shortValue());
                        String obj3 = bVar.a("EventErrors").toString();
                        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventerrors(obj3);
                        if (sdtGxPendingEvent.q() != null) {
                            f t02 = bVar.t0("Mappings");
                            if (t02 != null && t02.size() > 0) {
                                b(t02, fVar3);
                            }
                            if (valueOf.shortValue() == 3) {
                                sdtGxPendingEvent.q().j("DLT");
                            }
                            sdtGxPendingEvent.q().g();
                            if (sdtGxPendingEvent.a()) {
                                k.b();
                                d(sdtGxPendingEvent, valueOf);
                            } else {
                                g0.f34465j.p(3, "SyncSendHelper", "Save failed, not commit " + sdtGxPendingEvent.q().a().toString());
                            }
                            g0.f34465j.q(3, "SyncSendHelper", "Save sucessfully " + obj + " , " + obj2 + " , " + obj3);
                        }
                    } else {
                        g0.f34465j.p(3, "SyncSendHelper", "Result not found" + bVar.toString());
                    }
                    k.c();
                } catch (Throwable th) {
                    k.c();
                    throw th;
                }
            }
            if (fVar3.size() > 0) {
                try {
                    k.a();
                    f fVar4 = new f();
                    if (b(fVar3, fVar4)) {
                        g0.f34465j.q(3, "SyncSendHelper", "Applying All mappings ok");
                        i10 = 0;
                    } else {
                        g0.f34465j.p(3, "SyncSendHelper", "Error applying some mappings " + fVar4.size());
                        i10 = 7;
                    }
                    k.b();
                    a.f35414d = false;
                    f35431b = false;
                    k.c();
                    return i10;
                } catch (Throwable th2) {
                    a.f35414d = false;
                    f35431b = false;
                    k.c();
                    throw th2;
                }
            }
        }
        return 0;
    }

    private static boolean g(r3.b bVar) {
        String obj = bVar.a("EventFiles").toString();
        if (g0.f34473r.i(obj)) {
            try {
                JSONArray jSONArray = new JSONArray(obj);
                if (jSONArray.length() > 0) {
                    String obj2 = bVar.a("EventData").toString();
                    int i10 = 0;
                    while (i10 < jSONArray.length()) {
                        q qVar = g0.f34465j;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Uploading blob : ");
                        int i11 = i10 + 1;
                        sb2.append(String.valueOf(i11));
                        sb2.append(" of ");
                        sb2.append(String.valueOf(jSONArray.length()));
                        qVar.q(3, "SyncSendHelper", sb2.toString());
                        String string = jSONArray.getString(i10);
                        g0.f34465j.q(3, "SyncSendHelper", "Uploading blob file to send: " + string);
                        if (string.startsWith("./")) {
                            string = b2.a.f5233a.g("upload") + string.substring(1);
                        }
                        r b10 = g0.f34456a.s(f3.b.Online).b(new File(string), g0.f34456a.get().I(), null);
                        String format = String.format("<!gxfile%s!>", String.valueOf(i10));
                        if (!b10.f()) {
                            g0.f34465j.p(3, "SyncSendHelper", "Error uploading binary file! " + b10.e());
                            return false;
                        }
                        obj2 = obj2.replace(format, (String) b10.d());
                        i10 = i11;
                    }
                    bVar.b("EventData", obj2);
                }
            } catch (IOException e10) {
                e = e10;
                g0.f34465j.p(3, "SyncSendHelper", "Exception uploading binary file! " + e.getMessage());
                return false;
            } catch (JSONException e11) {
                e = e11;
                g0.f34465j.p(3, "SyncSendHelper", "Exception uploading binary file! " + e.getMessage());
                return false;
            }
        }
        return true;
    }
}
