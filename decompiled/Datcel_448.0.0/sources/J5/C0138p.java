package J5;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import b3.C0436a;
import b3.C0437b;
import b3.C0439d;
import b3.C0440e;
import b3.C0441f;
import b3.C0442g;
import b3.EnumC0438c;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import d3.C0652a;
import f3.C0722a;
import g3.InterfaceC0754b;
import i3.AbstractC0810a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import v0.C1353P;
import w0.AbstractC1404c;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.InterfaceC1511f;

/* renamed from: J5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0138p implements SuccessContinuation, InterfaceC1511f, V0.m, InterfaceC0754b, f3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3937b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3938c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3939d;

    public /* synthetic */ C0138p(Object obj, Object obj2, Object obj3, int i9) {
        this.f3936a = i9;
        this.f3937b = obj;
        this.f3938c = obj2;
        this.f3939d = obj3;
    }

    @Override // V0.m
    public i0 a(int i9, C1353P c1353p, int[] iArr) {
        C1447H C8 = AbstractC1451L.C();
        int i10 = 0;
        while (i10 < c1353p.f16804a) {
            int i11 = i9;
            C1353P c1353p2 = c1353p;
            C8.a(new V0.l(i11, c1353p2, i10, (V0.j) this.f3937b, iArr[i10], (String) this.f3938c, (String) this.f3939d));
            i10++;
            i9 = i11;
            c1353p = c1353p2;
        }
        return C8.f();
    }

    @Override // y0.InterfaceC1511f
    public void accept(Object obj) {
        ((S0.P) obj).v(((H0.f) this.f3937b).f2487a, (S0.J) this.f3938c, (P0.g) this.f3939d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a A[SYNTHETIC] */
    @Override // f3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        Cursor cursor;
        int i9;
        String str;
        long insert;
        EnumC0438c enumC0438c;
        EnumC0438c enumC0438c2;
        String str2 = "bytes";
        int i10 = 5;
        int i11 = 4;
        int i12 = 3;
        EnumC0438c enumC0438c3 = EnumC0438c.CACHE_FULL;
        int i13 = 2;
        Object obj2 = this.f3939d;
        int i14 = 0;
        Object obj3 = this.f3938c;
        Object obj4 = this.f3937b;
        int i15 = 1;
        switch (this.f3936a) {
            case 4:
                Cursor cursor2 = (Cursor) obj;
                f3.h hVar = (f3.h) obj4;
                hVar.getClass();
                while (cursor2.moveToNext()) {
                    long j9 = cursor2.getLong(0);
                    int i16 = cursor2.getInt(7) != 0 ? i15 : 0;
                    com.google.crypto.tink.internal.r rVar = new com.google.crypto.tink.internal.r();
                    rVar.f10780e = new HashMap();
                    String string = cursor2.getString(i15);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    rVar.f10776a = string;
                    rVar.f10778c = Long.valueOf(cursor2.getLong(i13));
                    rVar.f10779d = Long.valueOf(cursor2.getLong(3));
                    if (i16 != 0) {
                        String string2 = cursor2.getString(4);
                        rVar.f10777b = new Y2.k(string2 == null ? f3.h.f11956f : new V2.c(string2), cursor2.getBlob(5));
                        str = str2;
                        i9 = i15;
                    } else {
                        String string3 = cursor2.getString(4);
                        V2.c cVar = string3 == null ? f3.h.f11956f : new V2.c(string3);
                        Cursor query = hVar.a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j9)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList = new ArrayList();
                            int i17 = 0;
                            while (query.moveToNext()) {
                                int i18 = i15;
                                byte[] blob = query.getBlob(0);
                                arrayList.add(blob);
                                i17 += blob.length;
                                i15 = i18;
                            }
                            i9 = i15;
                            byte[] bArr = new byte[i17];
                            str = str2;
                            int i19 = 0;
                            int i20 = 0;
                            while (i19 < arrayList.size()) {
                                byte[] bArr2 = (byte[]) arrayList.get(i19);
                                cursor = query;
                                try {
                                    System.arraycopy(bArr2, 0, bArr, i20, bArr2.length);
                                    i20 += bArr2.length;
                                    i19++;
                                    query = cursor;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            query.close();
                            rVar.f10777b = new Y2.k(cVar, bArr);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        rVar.f10781f = Integer.valueOf(cursor2.getInt(6));
                    }
                    ((ArrayList) obj3).add(new f3.b(j9, (Y2.i) obj2, rVar.d()));
                    i15 = i9;
                    str2 = str;
                    i13 = 2;
                }
                return null;
            case 5:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                f3.h hVar2 = (f3.h) obj4;
                long simpleQueryForLong = hVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C0722a c0722a = hVar2.f11960d;
                long j10 = c0722a.f11944a;
                Y2.h hVar3 = (Y2.h) obj3;
                String str3 = hVar3.f7858a;
                if (simpleQueryForLong >= j10) {
                    hVar2.e(1L, enumC0438c3, str3);
                    return -1L;
                }
                Y2.i iVar = (Y2.i) obj2;
                Long b9 = f3.h.b(sQLiteDatabase, iVar);
                if (b9 != null) {
                    insert = b9.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", iVar.f7864a);
                    contentValues.put(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, Integer.valueOf(AbstractC0810a.a(iVar.f7866c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = iVar.f7865b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                Y2.k kVar = hVar3.f7860c;
                byte[] bArr4 = kVar.f7874b;
                int length = bArr4.length;
                int i21 = c0722a.f11948e;
                boolean z8 = length <= i21;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str3);
                contentValues2.put("timestamp_ms", Long.valueOf(hVar3.f7861d));
                contentValues2.put("uptime_ms", Long.valueOf(hVar3.f7862e));
                contentValues2.put("payload_encoding", kVar.f7873a.f7028a);
                contentValues2.put("code", hVar3.f7859b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z8));
                contentValues2.put("payload", z8 ? bArr4 : new byte[0]);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z8) {
                    int ceil = (int) Math.ceil(bArr4.length / i21);
                    for (int i22 = 1; i22 <= ceil; i22++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr4, (i22 - 1) * i21, Math.min(i22 * i21, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i22));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(hVar3.f7863f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            default:
                Cursor cursor3 = (Cursor) obj;
                f3.h hVar4 = (f3.h) obj4;
                hVar4.getClass();
                while (true) {
                    HashMap hashMap = (HashMap) obj3;
                    if (cursor3.moveToNext()) {
                        String string4 = cursor3.getString(i14);
                        int i23 = cursor3.getInt(1);
                        EnumC0438c enumC0438c4 = EnumC0438c.REASON_UNKNOWN;
                        if (i23 != 0) {
                            if (i23 == 1) {
                                enumC0438c4 = EnumC0438c.MESSAGE_TOO_OLD;
                            } else if (i23 == 2) {
                                enumC0438c = enumC0438c3;
                                enumC0438c2 = enumC0438c;
                                long j11 = cursor3.getLong(2);
                                if (hashMap.containsKey(string4)) {
                                    hashMap.put(string4, new ArrayList());
                                }
                                ((List) hashMap.get(string4)).add(new C0439d(j11, enumC0438c));
                                enumC0438c3 = enumC0438c2;
                                i10 = 5;
                                i11 = 4;
                                i12 = 3;
                                i14 = 0;
                            } else if (i23 == i12) {
                                enumC0438c4 = EnumC0438c.PAYLOAD_TOO_BIG;
                            } else if (i23 == i11) {
                                enumC0438c4 = EnumC0438c.MAX_RETRIES_REACHED;
                            } else if (i23 == i10) {
                                enumC0438c4 = EnumC0438c.INVALID_PAYLOD;
                            } else if (i23 == 6) {
                                enumC0438c4 = EnumC0438c.SERVER_ERROR;
                            } else {
                                AbstractC1404c.d(Integer.valueOf(i23), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                            }
                        }
                        enumC0438c2 = enumC0438c3;
                        enumC0438c = enumC0438c4;
                        long j112 = cursor3.getLong(2);
                        if (hashMap.containsKey(string4)) {
                        }
                        ((List) hashMap.get(string4)).add(new C0439d(j112, enumC0438c));
                        enumC0438c3 = enumC0438c2;
                        i10 = 5;
                        i11 = 4;
                        i12 = 3;
                        i14 = 0;
                    } else {
                        Iterator it = hashMap.entrySet().iterator();
                        while (true) {
                            B b10 = (B) obj2;
                            if (!it.hasNext()) {
                                long d4 = hVar4.f11958b.d();
                                SQLiteDatabase a2 = hVar4.a();
                                a2.beginTransaction();
                                try {
                                    Cursor rawQuery = a2.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                                    try {
                                        rawQuery.moveToNext();
                                        C0442g c0442g = new C0442g(rawQuery.getLong(0), d4);
                                        rawQuery.close();
                                        a2.setTransactionSuccessful();
                                        a2.endTransaction();
                                        b10.f3831c = c0442g;
                                        b10.f3833e = new C0437b(new C0441f(hVar4.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar4.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), C0722a.f11943f.f11944a));
                                        b10.f3830b = (String) hVar4.f11961e.get();
                                        return new C0436a((C0442g) b10.f3831c, Collections.unmodifiableList((ArrayList) b10.f3832d), (C0437b) b10.f3833e, (String) b10.f3830b);
                                    } catch (Throwable th3) {
                                        rawQuery.close();
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    a2.endTransaction();
                                    throw th4;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i24 = C0440e.f9410c;
                            new ArrayList();
                            ((ArrayList) b10.f3832d).add(new C0440e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
        }
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        C0652a c0652a = (C0652a) this.f3937b;
        f3.h hVar = (f3.h) c0652a.f11438d;
        hVar.getClass();
        Y2.i iVar = (Y2.i) this.f3938c;
        Y2.h hVar2 = (Y2.h) this.f3939d;
        String o8 = AbstractC1404c.o("SQLiteEventStore");
        if (Log.isLoggable(o8, 3)) {
            Log.d(o8, "Storing event with priority=" + iVar.f7866c + ", name=" + hVar2.f7858a + " for destination " + iVar.f7864a);
        }
        ((Long) hVar.c(new C0138p(hVar, hVar2, iVar, 5))).getClass();
        c0652a.f11435a.a(iVar, 1, false);
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f3937b;
        String str = (String) this.f3938c;
        C c3 = (C) this.f3939d;
        String str2 = (String) obj;
        D d4 = FirebaseMessaging.d(firebaseMessaging.f10961b);
        String e9 = firebaseMessaging.e();
        String a2 = firebaseMessaging.f10968i.a();
        synchronized (d4) {
            String a4 = C.a(str2, a2, System.currentTimeMillis());
            if (a4 != null) {
                SharedPreferences.Editor edit = d4.f3838a.edit();
                edit.putString(D.a(e9, str), a4);
                edit.commit();
            }
        }
        if (c3 == null || !str2.equals(c3.f3835a)) {
            Q4.i iVar = firebaseMessaging.f10960a;
            iVar.b();
            if ("[DEFAULT]".equals(iVar.f5449b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    iVar.b();
                    sb.append(iVar.f5449b);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str2);
                new C0132j(firebaseMessaging.f10961b).b(intent);
            }
        }
        return Tasks.forResult(str2);
    }
}
