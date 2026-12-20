package X;

import U4.c;
import W5.C1237b;
import W5.C1246k;
import W5.InterfaceC1238c;
import W5.InterfaceC1240e;
import W5.InterfaceC1241f;
import android.app.Activity;
import android.content.IntentSender;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.camera.core.F;
import androidx.camera.core.t0;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p005a5.e;
import p069e5.n;
import p174kotlin.jvm.internal.I;
import p234oc.m;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h0.b.c, InterfaceC1241f, n.b, InterfaceC1240e, InterfaceC1238c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f9215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9217c;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3) {
        this.f9215a = obj;
        this.f9216b = obj2;
        this.f9217c = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030 A[PHI: r5
      0x0030: PHI (r5v16 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason) = 
      (r5v9 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v10 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v11 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v12 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v13 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v14 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
     binds: [B:9:0x002e, B:12:0x0038, B:15:0x0041, B:18:0x004a, B:21:0x0053, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // e5.n.b
    public Object apply(Object obj) {
        HashMap map;
        Cursor cursor = (Cursor) obj;
        U4.c cVar = n.f26713f;
        n nVar = (n) this.f9215a;
        nVar.getClass();
        while (true) {
            boolean zMoveToNext = cursor.moveToNext();
            map = (HashMap) this.f9216b;
            if (!zMoveToNext) {
                break;
            }
            String string = cursor.getString(0);
            int i10 = cursor.getInt(1);
            LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
            if (i10 != reason.getNumber()) {
                LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
                if (i10 == reason2.getNumber()) {
                    reason = reason2;
                } else {
                    reason2 = LogEventDropped.Reason.CACHE_FULL;
                    if (i10 == reason2.getNumber()) {
                        reason = reason2;
                    } else {
                        reason2 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
                        if (i10 == reason2.getNumber()) {
                            reason = reason2;
                        } else {
                            reason2 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
                            if (i10 == reason2.getNumber()) {
                                reason = reason2;
                            } else {
                                reason2 = LogEventDropped.Reason.INVALID_PAYLOD;
                                if (i10 == reason2.getNumber()) {
                                    reason = reason2;
                                } else {
                                    reason2 = LogEventDropped.Reason.SERVER_ERROR;
                                    if (i10 == reason2.getNumber()) {
                                        reason = reason2;
                                    } else {
                                        p021b5.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            List list = (List) map.get(string);
            int i11 = LogEventDropped.f17085c;
            LogEventDropped.a aVar = new LogEventDropped.a();
            aVar.f17089b = reason;
            aVar.f17088a = j10;
            list.add(new LogEventDropped(aVar.f17088a, aVar.f17089b));
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            p005a5.a.C0145a c0145a = (p005a5.a.C0145a) this.f9217c;
            if (!zHasNext) {
                final long jA = nVar.f26715b.a();
                SQLiteDatabase sQLiteDatabaseJ = nVar.j();
                sQLiteDatabaseJ.beginTransaction();
                try {
                    U4.c cVar2 = n.f26713f;
                    p005a5.e eVar = (p005a5.e) n.o(sQLiteDatabaseJ.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new n.b() { // from class: e5.k
                        @Override // e5.n.b
                        public final Object apply(Object obj2) {
                            Cursor cursor2 = (Cursor) obj2;
                            c cVar3 = n.f26713f;
                            cursor2.moveToNext();
                            long j11 = cursor2.getLong(0);
                            int i12 = e.f10532c;
                            e.a aVar2 = new e.a();
                            aVar2.f10535a = j11;
                            aVar2.f10536b = jA;
                            return new e(aVar2.f10535a, aVar2.f10536b);
                        }
                    });
                    sQLiteDatabaseJ.setTransactionSuccessful();
                    sQLiteDatabaseJ.endTransaction();
                    c0145a.f10515a = eVar;
                    int i12 = p005a5.b.f10519b;
                    a5.b.a aVar2 = new a5.b.a();
                    int i13 = p005a5.d.f10527c;
                    a5.d.a aVar3 = new a5.d.a();
                    aVar3.f10530a = nVar.j().compileStatement("PRAGMA page_size").simpleQueryForLong() * nVar.j().compileStatement("PRAGMA page_count").simpleQueryForLong();
                    aVar3.f10531b = p069e5.e.f26702a.f26689b;
                    aVar2.f10521a = new p005a5.d(aVar3.f10530a, aVar3.f10531b);
                    c0145a.f10517c = new p005a5.b(aVar2.f10521a);
                    c0145a.f10518d = nVar.f26718e.get();
                    return new p005a5.a(c0145a.f10515a, Collections.unmodifiableList(c0145a.f10516b), c0145a.f10517c, c0145a.f10518d);
                } catch (Throwable th) {
                    sQLiteDatabaseJ.endTransaction();
                    throw th;
                }
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i14 = p005a5.c.f10522c;
            a5.c.a aVar4 = new a5.c.a();
            aVar4.f10525a = (String) entry.getKey();
            aVar4.f10526b = (List) entry.getValue();
            c0145a.f10516b.add(new p005a5.c(aVar4.f10525a, Collections.unmodifiableList(aVar4.f10526b)));
        }
    }

    @Override // W5.InterfaceC1240e
    public void b() throws Exception {
        m.a((AtomicBoolean) this.f9215a, (I) this.f9216b, (t0) this.f9217c);
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        h hVar = (h) this.f9215a;
        hVar.getClass();
        hVar.e(new U2.d(hVar, (F) this.f9216b, (Map) this.f9217c, aVar, 1), new Cc.d(1));
        return "Init GlRenderer";
    }

    @Override // W5.InterfaceC1241f
    public void onFailure(Exception exc) {
        p050d2.e eVar = (p050d2.e) this.f9215a;
        eVar.getClass();
        boolean z10 = exc instanceof p243p5.m;
        p034c2.a aVar = (p034c2.a) this.f9217c;
        if (!z10) {
            if (((p243p5.b) exc).f34408a.f17122a == 8502) {
                eVar.h(eVar.f26399f);
                return;
            } else {
                aVar.b(ErrorCodes.locationServicesDisabled);
                return;
            }
        }
        Activity activity = (Activity) this.f9216b;
        if (activity == null) {
            aVar.b(ErrorCodes.locationServicesDisabled);
            return;
        }
        p243p5.m mVar = (p243p5.m) exc;
        if (mVar.f34408a.f17122a != 6) {
            aVar.b(ErrorCodes.locationServicesDisabled);
            return;
        }
        try {
            mVar.a(activity, eVar.f26398e);
        } catch (IntentSender.SendIntentException unused) {
            aVar.b(ErrorCodes.locationServicesDisabled);
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        C1246k c1246k = (C1246k) this.f9215a;
        if (zIsSuccessful) {
            c1246k.d(task.getResult());
        } else if (task.getException() != null) {
            c1246k.c(task.getException());
        } else if (((AtomicBoolean) this.f9216b).getAndSet(true)) {
            ((C1237b) this.f9217c).a();
        }
        return W5.m.e(null);
    }
}
