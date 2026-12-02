package K;

import O2.O0;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import d3.InterfaceFutureC0908a;
import e2.EnumC0921c;
import f3.p;
import i2.C1050e;
import i2.InterfaceC1049d;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k2.InterfaceC1369a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements a0.k, j2.b, i2.f {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ long f1601H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f1602L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f1603M;

    public /* synthetic */ e(long j, Object obj, Object obj2) {
        this.f1602L = obj;
        this.f1603M = obj2;
        this.f1601H = j;
    }

    @Override // i2.f, K.a
    public Object apply(Object obj) {
        String str = (String) this.f1602L;
        EnumC0921c enumC0921c = (EnumC0921c) this.f1603M;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        boolean booleanValue = ((Boolean) i2.h.E(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(enumC0921c.a())}), new p(7))).booleanValue();
        long j = this.f1601H;
        if (!booleanValue) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(enumC0921c.a()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        } else {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(enumC0921c.a())});
        }
        return null;
    }

    @Override // a0.k
    public Object d(final a0.i iVar) {
        final InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) this.f1602L;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f1603M;
        i.e(interfaceFutureC0908a, iVar);
        if (!interfaceFutureC0908a.isDone()) {
            final long j = this.f1601H;
            interfaceFutureC0908a.a(new A.d(11, scheduledExecutorService.schedule(new Callable() { // from class: K.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(a0.i.this.b(new TimeoutException("Future[" + interfaceFutureC0908a + "] is not done within " + j + " ms.")));
                }
            }, j, TimeUnit.MILLISECONDS)), O0.a());
        }
        return "TimeoutFuture[" + interfaceFutureC0908a + "]";
    }

    @Override // j2.b
    public Object e() {
        L4.a aVar = (L4.a) this.f1602L;
        b2.i iVar = (b2.i) this.f1603M;
        InterfaceC1049d interfaceC1049d = (InterfaceC1049d) aVar.f1919c;
        long d6 = ((InterfaceC1369a) aVar.f1923g).d() + this.f1601H;
        i2.h hVar = (i2.h) interfaceC1049d;
        hVar.getClass();
        hVar.c(new C1050e(d6, iVar));
        return null;
    }
}
