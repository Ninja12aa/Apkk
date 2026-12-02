package H;

import O2.AbstractC0291n6;
import O2.F6;
import O2.V7;
import O3.C0421i;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.common.api.Status;
import com.google.firebase.messaging.FirebaseMessaging;
import d3.InterfaceFutureC0908a;
import e2.C0919a;
import e2.C0920b;
import e2.EnumC0921c;
import g2.C1004a;
import i2.C1046a;
import i2.C1047b;
import io.sentry.B1;
import io.sentry.CompositePerformanceCollector;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.Session;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.s1;
import io.sentry.u1;
import io.sentry.x1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import l2.AbstractC1382a;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import t.C1688a;
import t2.C1709e;
import t2.C1717m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class Z implements a0.k, b3.h, j2.b, i2.f, Scope.IWithSession, x1, Scope.IWithTransaction, b3.e, K.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1265H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f1266L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f1267M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f1268Q;

    public /* synthetic */ Z(Object obj, Object obj2, Object obj3, int i6) {
        this.f1265H = i6;
        this.f1266L = obj;
        this.f1267M = obj2;
        this.f1268Q = obj3;
    }

    @Override // b3.e
    public void P(Exception exc) {
        n1.e eVar = (n1.e) this.f1266L;
        Activity activity = (Activity) this.f1267M;
        InterfaceC1395a interfaceC1395a = (InterfaceC1395a) this.f1268Q;
        if (exc instanceof C1717m) {
            if (activity == null) {
                interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
                return;
            }
            Status status = ((C1717m) exc).f13020H;
            if (status.f6536H == 6) {
                try {
                    status.c(activity, eVar.f12119e);
                    return;
                } catch (IntentSender.SendIntentException unused) {
                    interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
                    return;
                }
            }
            interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            return;
        }
        if (((C1709e) exc).f13020H.f6536H == 8502) {
            eVar.h(eVar.f12120f);
        } else {
            interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
        }
    }

    @Override // b3.h
    public b3.o a(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f1266L;
        String str = (String) this.f1267M;
        O3.z zVar = (O3.z) this.f1268Q;
        String str2 = (String) obj;
        O3.A d6 = FirebaseMessaging.d(firebaseMessaging.f7090b);
        String e5 = firebaseMessaging.e();
        String a6 = firebaseMessaging.f7097i.a();
        synchronized (d6) {
            String a7 = O3.z.a(str2, a6, System.currentTimeMillis());
            if (a7 != null) {
                SharedPreferences.Editor edit = d6.f3153a.edit();
                edit.putString(O3.A.a(e5, str), a7);
                edit.commit();
            }
        }
        if (zVar == null || !str2.equals(zVar.f3289a)) {
            t3.f fVar = firebaseMessaging.f7089a;
            fVar.a();
            if ("[DEFAULT]".equals(fVar.f13052b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    fVar.a();
                    sb.append(fVar.f13052b);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str2);
                new C0421i(firebaseMessaging.f7090b).b(intent);
            }
        }
        return AbstractC0291n6.e(str2);
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        io.sentry.android.core.internal.gestures.g gVar = (io.sentry.android.core.internal.gestures.g) this.f1266L;
        IScope iScope = (IScope) this.f1267M;
        ITransaction iTransaction2 = (ITransaction) this.f1268Q;
        if (iTransaction == null) {
            iScope.setTransaction(iTransaction2);
        } else {
            gVar.f9174c.getLogger().r(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction2.getName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x014a A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:4:0x0019, B:12:0x002b, B:13:0x0043, B:16:0x0048, B:17:0x004f, B:19:0x0055, B:21:0x006b, B:22:0x00cd, B:24:0x00d3, B:26:0x00e8, B:28:0x00f8, B:30:0x00fc, B:31:0x0108, B:32:0x0120, B:34:0x0126, B:36:0x0134, B:38:0x013c, B:40:0x014a, B:42:0x015c, B:44:0x0172, B:51:0x017d, B:53:0x019f, B:55:0x01a3, B:57:0x01ac, B:58:0x01cd, B:60:0x01d3, B:62:0x01e3, B:64:0x01fb, B:66:0x0200, B:67:0x0208, B:70:0x020b, B:71:0x0211, B:73:0x0213, B:74:0x022c), top: B:3:0x0019, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0170  */
    @Override // i2.f, K.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceFutureC0908a apply(Object obj) {
        InputConfiguration inputConfiguration;
        boolean z3;
        w.h hVar;
        String str;
        u.T t6 = (u.T) this.f1266L;
        G0 g02 = (G0) this.f1267M;
        CameraDevice cameraDevice = (CameraDevice) this.f1268Q;
        List list = (List) obj;
        synchronized (t6.f13149a) {
            try {
                int ordinal = t6.j.ordinal();
                if (ordinal == 0 || ordinal == 7 || ordinal == 2) {
                    return new K.k(1, new IllegalStateException("openCaptureSession() should not be possible in state: " + t6.j));
                }
                if (ordinal != 3) {
                    return new K.k(1, new CancellationException("openCaptureSession() not execute in state: " + t6.j));
                }
                t6.f13155g.clear();
                int i6 = 0;
                for (int i7 = 0; i7 < list.size(); i7++) {
                    t6.f13155g.put((Y) t6.f13156h.get(i7), (Surface) list.get(i7));
                }
                t6.p(u.Q.OPENING);
                E1.x.a("CaptureSession", "Opening capture session.");
                u.S s6 = new u.S(2, Arrays.asList(t6.f13151c, new u.S(1, g02.f1164d)));
                S s7 = g02.f1167g;
                A.j jVar = new A.j(i6, s7.f1220b);
                HashSet hashSet = new HashSet();
                C0090n0.k();
                ArrayList arrayList = new ArrayList();
                C0094p0.a();
                hashSet.addAll(s7.f1219a);
                C0090n0 p6 = C0090n0.p(s7.f1220b);
                int i8 = s7.f1221c;
                arrayList.addAll(s7.f1222d);
                boolean z4 = s7.f1223e;
                R0 r02 = s7.f1224f;
                ArrayMap arrayMap = new ArrayMap();
                for (String str2 : r02.f1216a.keySet()) {
                    arrayMap.put(str2, r02.f1216a.get(str2));
                }
                R0 r03 = new R0(arrayMap);
                HashMap hashMap = new HashMap();
                if (t6.f13166s && Build.VERSION.SDK_INT >= 35) {
                    hashMap = u.T.d(u.T.h(g02.f1161a), t6.f13155g);
                }
                ArrayList arrayList2 = new ArrayList();
                String str3 = (String) ((U) jVar.f24L).h(C1688a.f12860a0, null);
                Iterator it = g02.f1161a.iterator();
                while (it.hasNext()) {
                    C0081j c0081j = (C0081j) it.next();
                    C0090n0 c0090n0 = p6;
                    if (t6.f13166s) {
                        z3 = z4;
                        if (Build.VERSION.SDK_INT >= 35) {
                            hVar = (w.h) hashMap.get(c0081j);
                            if (hVar != null) {
                                hVar = t6.f(c0081j, t6.f13155g, str3);
                                str = str3;
                                if (t6.f13160m.containsKey(c0081j.f1331a)) {
                                    hVar.f13858a.j(((Long) t6.f13160m.get(c0081j.f1331a)).longValue());
                                }
                            } else {
                                str = str3;
                            }
                            arrayList2.add(hVar);
                            p6 = c0090n0;
                            z4 = z3;
                            str3 = str;
                        }
                    } else {
                        z3 = z4;
                    }
                    hVar = null;
                    if (hVar != null) {
                    }
                    arrayList2.add(hVar);
                    p6 = c0090n0;
                    z4 = z3;
                    str3 = str;
                }
                C0090n0 c0090n02 = p6;
                boolean z6 = z4;
                ArrayList g6 = u.T.g(arrayList2);
                u.o0 o0Var = t6.f13152d;
                int i9 = g02.f1168h;
                o0Var.f13345f = s6;
                w.s sVar = new w.s(i9, g6, o0Var.f13343d, new u.J(1, o0Var));
                if (g02.f1167g.f1221c == 5 && (inputConfiguration = g02.f1169i) != null) {
                    sVar.f13876a.g(w.g.a(inputConfiguration));
                }
                try {
                    ArrayList arrayList3 = new ArrayList(hashSet);
                    C0099s0 c6 = C0099s0.c(c0090n02);
                    ArrayList arrayList4 = new ArrayList(arrayList);
                    R0 r04 = R0.f1215b;
                    ArrayMap arrayMap2 = new ArrayMap();
                    for (String str4 : r03.f1216a.keySet()) {
                        arrayMap2.put(str4, r03.f1216a.get(str4));
                    }
                    CaptureRequest e5 = V7.e(new S(arrayList3, c6, i8, arrayList4, z6, new R0(arrayMap2), null), cameraDevice, t6.f13165r);
                    if (e5 != null) {
                        sVar.f13876a.h(e5);
                    }
                    return t6.f13152d.m(cameraDevice, sVar, t6.f13156h);
                } catch (CameraAccessException e6) {
                    return new K.k(1, e6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        a0.m mVar = (a0.m) this.f1266L;
        J.i iVar2 = (J.i) this.f1267M;
        Collection collection = (Collection) this.f1268Q;
        A.d dVar = new A.d(9, mVar);
        a0.n nVar = iVar.f5386c;
        if (nVar != null) {
            nVar.a(dVar, iVar2);
        }
        mVar.a(new K.h(mVar, 0, new A2.f(5, iVar)), iVar2);
        return "surfaceList[" + collection + "]";
    }

    @Override // j2.b
    public Object e() {
        C1004a c1004a = (C1004a) this.f1266L;
        b2.i iVar = (b2.i) this.f1267M;
        b2.h hVar = (b2.h) this.f1268Q;
        i2.h hVar2 = (i2.h) c1004a.f7602d;
        hVar2.getClass();
        Y1.d dVar = iVar.f6208c;
        String str = hVar.f6200a;
        String str2 = iVar.f6206a;
        String c6 = F6.c("SQLiteEventStore");
        if (Log.isLoggable(c6, 3)) {
            Log.d(c6, "Storing event with priority=" + dVar + ", name=" + str + " for destination " + str2);
        }
        ((Long) hVar2.c(new Z(hVar2, hVar, iVar, 3))).getClass();
        c1004a.f7599a.S(iVar, 1, false);
        return null;
    }

    @Override // io.sentry.x1
    public void g(u1 u1Var) {
        s1 s1Var = (s1) this.f1266L;
        x1 x1Var = (x1) this.f1267M;
        AtomicReference atomicReference = (AtomicReference) this.f1268Q;
        if (x1Var != null) {
            x1Var.g(u1Var);
        }
        B1 b1 = s1Var.f10331r.f8759i;
        if (b1 != null) {
            b1.a(s1Var);
        }
        CompositePerformanceCollector compositePerformanceCollector = s1Var.f10330q;
        if (compositePerformanceCollector != null) {
            atomicReference.set(compositePerformanceCollector.e(s1Var));
        }
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
        io.sentry.N0 n02 = (io.sentry.N0) this.f1266L;
        SentryEvent sentryEvent = (SentryEvent) this.f1267M;
        Hint hint = (Hint) this.f1268Q;
        if (session != null) {
            String str = null;
            Session.State state = sentryEvent.isCrashed() ? Session.State.Crashed : null;
            boolean z3 = Session.State.Crashed == state || sentryEvent.isErrored();
            String str2 = (sentryEvent.getRequest() == null || sentryEvent.getRequest().f10028Y == null || !sentryEvent.getRequest().f10028Y.containsKey("user-agent")) ? null : (String) sentryEvent.getRequest().f10028Y.get("user-agent");
            Object obj = hint.get("sentry:typeCheckHint");
            if (obj instanceof io.sentry.hints.a) {
                str = ((io.sentry.hints.a) obj).d();
                state = Session.State.Abnormal;
            }
            if (!session.c(state, str2, z3, str) || session.f8715Z == Session.State.Ok) {
                return;
            }
            session.b(new Date());
            return;
        }
        n02.f8593b.getLogger().r(SentryLevel.INFO, "Session is null on scope.withSession", new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [u.f0, java.lang.Object] */
    @Override // i2.f, K.a
    public Object apply(Object obj) {
        long insert;
        Y1.c cVar;
        Y1.c cVar2;
        int i6 = this.f1265H;
        int i7 = 2;
        int i8 = 1;
        Object obj2 = this.f1268Q;
        Object obj3 = this.f1267M;
        Object obj4 = this.f1266L;
        int i9 = 0;
        switch (i6) {
            case 3:
                i2.h hVar = (i2.h) obj4;
                b2.h hVar2 = (b2.h) obj3;
                b2.l lVar = hVar2.f6202c;
                String str = hVar2.f6200a;
                b2.i iVar = (b2.i) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = hVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C1046a c1046a = hVar.f7731Q;
                if (simpleQueryForLong >= c1046a.f7715a) {
                    hVar.q(1L, EnumC0921c.CACHE_FULL, str);
                    return -1L;
                }
                Long b6 = i2.h.b(sQLiteDatabase, iVar);
                if (b6 != null) {
                    insert = b6.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", iVar.f6206a);
                    contentValues.put("priority", Integer.valueOf(AbstractC1382a.a(iVar.f6208c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = iVar.f6207b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i10 = c1046a.f7719e;
                byte[] bArr2 = lVar.f6216b;
                boolean z3 = bArr2.length <= i10;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(hVar2.f6203d));
                contentValues2.put("uptime_ms", Long.valueOf(hVar2.f6204e));
                contentValues2.put("payload_encoding", lVar.f6215a.f5281a);
                contentValues2.put("code", hVar2.f6201b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z3));
                contentValues2.put(RRWebOptionsEvent.JsonKeys.PAYLOAD, z3 ? bArr2 : new byte[0]);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z3) {
                    int ceil = (int) Math.ceil(bArr2.length / i10);
                    for (int i11 = 1; i11 <= ceil; i11++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i11 - 1) * i10, Math.min(i11 * i10, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put(SentryBaseEvent.JsonKeys.EVENT_ID, Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i11));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(hVar2.f6205f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put(SentryBaseEvent.JsonKeys.EVENT_ID, Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 4:
                i2.h hVar3 = (i2.h) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                b2.i iVar2 = (b2.i) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(i9);
                    int i12 = cursor.getInt(7) != 0 ? i8 : i9;
                    ?? obj5 = new Object();
                    obj5.f13244Y = new HashMap();
                    String string = cursor.getString(i8);
                    if (string != null) {
                        obj5.f13239H = string;
                        obj5.f13242Q = Long.valueOf(cursor.getLong(i7));
                        obj5.f13243X = Long.valueOf(cursor.getLong(3));
                        if (i12 != 0) {
                            String string2 = cursor.getString(4);
                            if (string2 == null) {
                                cVar2 = i2.h.f7727Y;
                            } else {
                                cVar2 = new Y1.c(string2);
                            }
                            obj5.f13241M = new b2.l(cVar2, cursor.getBlob(5));
                        } else {
                            String string3 = cursor.getString(4);
                            if (string3 == null) {
                                cVar = i2.h.f7727Y;
                            } else {
                                cVar = new Y1.c(string3);
                            }
                            Cursor query = hVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                int i13 = i9;
                                while (query.moveToNext()) {
                                    byte[] blob = query.getBlob(i9);
                                    arrayList2.add(blob);
                                    i13 += blob.length;
                                }
                                byte[] bArr3 = new byte[i13];
                                int i14 = i9;
                                int i15 = i14;
                                while (i15 < arrayList2.size()) {
                                    byte[] bArr4 = (byte[]) arrayList2.get(i15);
                                    ArrayList arrayList3 = arrayList2;
                                    int i16 = i15;
                                    System.arraycopy(bArr4, 0, bArr3, i14, bArr4.length);
                                    i14 += bArr4.length;
                                    i15 = i16 + 1;
                                    arrayList2 = arrayList3;
                                }
                                query.close();
                                obj5.f13241M = new b2.l(cVar, bArr3);
                            } catch (Throwable th) {
                                query.close();
                                throw th;
                            }
                        }
                        if (!cursor.isNull(6)) {
                            obj5.f13240L = Integer.valueOf(cursor.getInt(6));
                        }
                        arrayList.add(new C1047b(j, iVar2, obj5.d()));
                        i7 = 2;
                        i8 = 1;
                        i9 = 0;
                    } else {
                        throw new NullPointerException("Null transportName");
                    }
                }
                return null;
            default:
                i2.h hVar4 = (i2.h) obj4;
                HashMap hashMap = (HashMap) obj3;
                O3.y yVar = (O3.y) obj2;
                ArrayList arrayList4 = (ArrayList) yVar.f3286M;
                Cursor cursor2 = (Cursor) obj;
                hVar4.getClass();
                while (cursor2.moveToNext()) {
                    String string4 = cursor2.getString(0);
                    int i17 = cursor2.getInt(1);
                    EnumC0921c enumC0921c = EnumC0921c.REASON_UNKNOWN;
                    if (i17 != enumC0921c.a()) {
                        EnumC0921c enumC0921c2 = EnumC0921c.MESSAGE_TOO_OLD;
                        if (i17 != enumC0921c2.a()) {
                            enumC0921c2 = EnumC0921c.CACHE_FULL;
                            if (i17 != enumC0921c2.a()) {
                                enumC0921c2 = EnumC0921c.PAYLOAD_TOO_BIG;
                                if (i17 != enumC0921c2.a()) {
                                    enumC0921c2 = EnumC0921c.MAX_RETRIES_REACHED;
                                    if (i17 != enumC0921c2.a()) {
                                        enumC0921c2 = EnumC0921c.INVALID_PAYLOD;
                                        if (i17 != enumC0921c2.a()) {
                                            enumC0921c2 = EnumC0921c.SERVER_ERROR;
                                            if (i17 != enumC0921c2.a()) {
                                                F6.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i17));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        enumC0921c = enumC0921c2;
                    }
                    long j6 = cursor2.getLong(2);
                    if (!hashMap.containsKey(string4)) {
                        hashMap.put(string4, new ArrayList());
                    }
                    ((List) hashMap.get(string4)).add(new e2.d(j6, enumC0921c));
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i18 = e2.e.f7313c;
                    new ArrayList();
                    arrayList4.add(new e2.e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long d6 = hVar4.f7729L.d();
                SQLiteDatabase a6 = hVar4.a();
                a6.beginTransaction();
                try {
                    Cursor rawQuery = a6.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        e2.g gVar = new e2.g(rawQuery.getLong(0), d6);
                        rawQuery.close();
                        a6.setTransactionSuccessful();
                        a6.endTransaction();
                        yVar.f3285L = gVar;
                        yVar.f3287Q = new C0920b(new e2.f(hVar4.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar4.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), C1046a.f7714f.f7715a));
                        yVar.f3284H = (String) hVar4.f7732X.get();
                        return new C0919a((e2.g) yVar.f3285L, Collections.unmodifiableList(arrayList4), (C0920b) yVar.f3287Q, (String) yVar.f3284H);
                    } catch (Throwable th2) {
                        rawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    a6.endTransaction();
                    throw th3;
                }
        }
    }
}
