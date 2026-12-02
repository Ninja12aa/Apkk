package i2;

import a0.k;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.TotalCaptureResult;
import l2.AbstractC1382a;
import u.C1752l;
import u.InterfaceC1751k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1050e implements f, k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ long f7723H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f7724L;

    public /* synthetic */ C1050e(long j, b2.i iVar) {
        this.f7723H = j;
        this.f7724L = iVar;
    }

    @Override // i2.f, K.a
    public Object apply(Object obj) {
        b2.i iVar = (b2.i) this.f7724L;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f7723H));
        String str = iVar.f6206a;
        Y1.d dVar = iVar.f6208c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC1382a.a(dVar))}) < 1) {
            contentValues.put("backend_name", iVar.f6206a);
            contentValues.put("priority", Integer.valueOf(AbstractC1382a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // a0.k
    public Object d(final a0.i iVar) {
        C1752l c1752l = (C1752l) this.f7724L;
        final long j = this.f7723H;
        c1752l.l(new InterfaceC1751k() { // from class: u.h
            @Override // u.InterfaceC1751k
            public final boolean b(TotalCaptureResult totalCaptureResult) {
                if (C1752l.t(totalCaptureResult, j)) {
                    iVar.a(null);
                    return true;
                }
                return false;
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    public /* synthetic */ C1050e(C1752l c1752l, long j) {
        this.f7724L = c1752l;
        this.f7723H = j;
    }
}
