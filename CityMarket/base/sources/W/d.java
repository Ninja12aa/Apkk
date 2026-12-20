package W;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.camera.core.F;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import io.flutter.plugins.firebase.analytics.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h0.b.c, e5.n.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8629d;

    public /* synthetic */ d(int i10, Object obj, Object obj2, Object obj3) {
        this.f8626a = i10;
        this.f8627b = obj;
        this.f8628c = obj2;
        this.f8629d = obj3;
    }

    @Override // e5.n.b
    public Object apply(Object obj) {
        long jInsert;
        byte[] bArrArray;
        p069e5.n nVar;
        ArrayList arrayList;
        int i10;
        Object obj2 = this.f8628c;
        Object obj3 = this.f8629d;
        int i11 = 4;
        int i12 = 0;
        Object obj4 = this.f8627b;
        int i13 = 1;
        switch (this.f8626a) {
            case 1:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                U4.c cVar = p069e5.n.f26713f;
                p069e5.n nVar2 = (p069e5.n) obj4;
                long jSimpleQueryForLong = nVar2.j().compileStatement("PRAGMA page_size").simpleQueryForLong() * nVar2.j().compileStatement("PRAGMA page_count").simpleQueryForLong();
                p069e5.e eVar = nVar2.f26717d;
                X4.i iVar = (X4.i) obj2;
                if (jSimpleQueryForLong >= eVar.e()) {
                    nVar2.e(1L, LogEventDropped.Reason.CACHE_FULL, iVar.m());
                    return -1L;
                }
                X4.n nVar3 = (X4.n) obj3;
                Long lK = p069e5.n.k(sQLiteDatabase, nVar3);
                if (lK != null) {
                    jInsert = lK.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", nVar3.b());
                    contentValues.put("priority", Integer.valueOf(p116h5.a.a(nVar3.d())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (nVar3.c() != null) {
                        contentValues.put("extras", Base64.encodeToString(nVar3.c(), 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int iD = eVar.d();
                byte[] bArr = iVar.d().f9406b;
                boolean z10 = bArr.length <= iD;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", iVar.m());
                contentValues2.put("timestamp_ms", Long.valueOf(iVar.e()));
                contentValues2.put("uptime_ms", Long.valueOf(iVar.n()));
                contentValues2.put("payload_encoding", iVar.d().f9405a.f8316a);
                contentValues2.put("code", iVar.c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z10));
                contentValues2.put("payload", z10 ? bArr : new byte[0]);
                contentValues2.put("product_id", iVar.j());
                contentValues2.put("pseudonymous_id", iVar.k());
                contentValues2.put("experiment_ids_clear_blob", iVar.f());
                contentValues2.put("experiment_ids_encrypted_blob", iVar.g());
                List<byte[]> listH = iVar.h();
                if (listH == null) {
                    bArrArray = new byte[0];
                } else {
                    byte[][] bArr2 = (byte[][]) listH.toArray(new byte[0][]);
                    int length = bArr2.length * 4;
                    int length2 = 0;
                    for (byte[] bArr3 : bArr2) {
                        length2 += bArr3.length;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2 + length);
                    for (byte[] bArr4 : bArr2) {
                        byteBufferAllocate.putInt(bArr4.length);
                        byteBufferAllocate.put(bArr4);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                contentValues2.put("experiment_ids_encrypted_list_blob", bArrArray);
                contentValues2.put("pseudonymous_id_update_receiver_class_name", iVar.l());
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z10) {
                    int iCeil = (int) Math.ceil(((double) bArr.length) / ((double) iD));
                    for (int i14 = 1; i14 <= iCeil; i14++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i14 - 1) * iD, Math.min(i14 * iD, bArr.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i14));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(iVar.b()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put(Constants.NAME, (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                Cursor cursor = (Cursor) obj;
                U4.c cVar2 = p069e5.n.f26713f;
                p069e5.n nVar4 = (p069e5.n) obj4;
                nVar4.getClass();
                while (cursor.moveToNext()) {
                    long j10 = cursor.getLong(i12);
                    int i15 = cursor.getInt(7) != 0 ? i13 : i12;
                    X4.b.C0127b c0127b = new X4.b.C0127b();
                    c0127b.f9373f = new HashMap();
                    String string = cursor.getString(i13);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c0127b.f9368a = string;
                    c0127b.f9371d = Long.valueOf(cursor.getLong(2));
                    c0127b.f9372e = Long.valueOf(cursor.getLong(3));
                    if (i15 != 0) {
                        String string2 = cursor.getString(i11);
                        c0127b.f9370c = new X4.h(string2 == null ? p069e5.n.f26713f : U4.c.a(string2), cursor.getBlob(5));
                        nVar = nVar4;
                    } else {
                        String string3 = cursor.getString(i11);
                        U4.c cVarA = string3 == null ? p069e5.n.f26713f : U4.c.a(string3);
                        Cursor cursorQuery = nVar4.j().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num");
                        try {
                            U4.c cVar3 = p069e5.n.f26713f;
                            ArrayList arrayList2 = new ArrayList();
                            int length3 = i12;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(i12);
                                arrayList2.add(blob);
                                length3 += blob.length;
                            }
                            byte[] bArr5 = new byte[length3];
                            int length4 = i12;
                            int i16 = length4;
                            while (i16 < arrayList2.size()) {
                                byte[] bArr6 = (byte[]) arrayList2.get(i16);
                                ArrayList arrayList3 = arrayList2;
                                p069e5.n nVar5 = nVar4;
                                System.arraycopy(bArr6, 0, bArr5, length4, bArr6.length);
                                length4 += bArr6.length;
                                i16++;
                                arrayList2 = arrayList3;
                                nVar4 = nVar5;
                            }
                            nVar = nVar4;
                            cursorQuery.close();
                            c0127b.f9370c = new X4.h(cVarA, bArr5);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c0127b.f9369b = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        c0127b.f9374g = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        c0127b.f9375h = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        c0127b.f9376i = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        c0127b.f9377j = cursor.getBlob(11);
                    }
                    if (!cursor.isNull(12)) {
                        byte[] blob2 = cursor.getBlob(12);
                        if (blob2 == null || blob2.length == 0) {
                            arrayList = null;
                        } else {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob2);
                            arrayList = new ArrayList();
                            while (byteBufferWrap.hasRemaining() && (i10 = byteBufferWrap.getInt()) <= byteBufferWrap.remaining()) {
                                byte[] bArr7 = new byte[i10];
                                byteBufferWrap.get(bArr7);
                                arrayList.add(bArr7);
                            }
                        }
                        c0127b.f9378k = arrayList;
                    }
                    if (!cursor.isNull(13)) {
                        c0127b.f9379l = cursor.getString(13);
                    }
                    ((ArrayList) obj2).add(new p069e5.b(j10, (X4.n) obj3, c0127b.c()));
                    nVar4 = nVar;
                    i11 = 4;
                    i12 = 0;
                    i13 = 1;
                }
                return null;
        }
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        h hVar = (h) this.f8627b;
        hVar.getClass();
        hVar.e(new Cc.e(hVar, (F) this.f8628c, (Map) this.f8629d, aVar, 2), new Cc.d(1));
        return "Init GlRenderer";
    }
}
