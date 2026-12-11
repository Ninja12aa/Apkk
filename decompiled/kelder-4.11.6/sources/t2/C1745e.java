package t2;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.TotalCaptureResult;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.l;
import j2.EnumC1468d;
import u.C1772l;
import u.InterfaceC1771k;
import w2.AbstractC1843a;

/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1745e implements InterfaceC1746f, l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ long f11822S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f11823T;

    public /* synthetic */ C1745e(long j, m2.j jVar) {
        this.f11822S = j;
        this.f11823T = jVar;
    }

    @Override // t2.InterfaceC1746f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f11822S));
        m2.j jVar = (m2.j) this.f11823T;
        String str = jVar.f10895a;
        EnumC1468d enumC1468d = jVar.f10897c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC1843a.a(enumC1468d))}) < 1) {
            contentValues.put("backend_name", jVar.f10895a);
            contentValues.put("priority", Integer.valueOf(AbstractC1843a.a(enumC1468d)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(final k kVar) {
        C1772l c1772l = (C1772l) this.f11823T;
        c1772l.getClass();
        final long j = this.f11822S;
        c1772l.p(new InterfaceC1771k() { // from class: u.f
            @Override // u.InterfaceC1771k
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                if (!C1772l.x(totalCaptureResult, j)) {
                    return false;
                }
                kVar.b(null);
                return true;
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    public /* synthetic */ C1745e(C1772l c1772l, long j) {
        this.f11823T = c1772l;
        this.f11822S = j;
    }
}
