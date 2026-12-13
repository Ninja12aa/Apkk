package a5;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import b3.EnumC0438c;
import g3.InterfaceC0754b;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements h, InterfaceC0754b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8425b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f8426c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8428e;

    public /* synthetic */ b(g gVar, Object obj, long j9, TimeUnit timeUnit, int i9) {
        this.f8424a = i9;
        this.f8425b = gVar;
        this.f8428e = obj;
        this.f8426c = j9;
        this.f8427d = timeUnit;
    }

    @Override // a5.h
    public ScheduledFuture a(final Y6.f fVar) {
        switch (this.f8424a) {
            case 0:
                g gVar = (g) this.f8425b;
                return gVar.f8446b.schedule(new e(gVar, (Runnable) this.f8428e, fVar, 1), this.f8426c, (TimeUnit) this.f8427d);
            default:
                final g gVar2 = (g) this.f8425b;
                final Callable callable = (Callable) this.f8428e;
                return gVar2.f8446b.schedule(new Callable() { // from class: a5.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        g gVar3 = g.this;
                        return gVar3.f8445a.submit(new Z4.d(2, callable, fVar));
                    }
                }, this.f8426c, (TimeUnit) this.f8427d);
        }
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        e3.i iVar = (e3.i) this.f8425b;
        f3.h hVar = (f3.h) iVar.f11561c;
        hVar.getClass();
        Iterable iterable = (Iterable) this.f8428e;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + f3.h.g(iterable);
            SQLiteDatabase a2 = hVar.a();
            a2.beginTransaction();
            try {
                a2.compileStatement(str).execute();
                Cursor rawQuery = a2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        hVar.e(rawQuery.getInt(0), EnumC0438c.MAX_RETRIES_REACHED, rawQuery.getString(1));
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                a2.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a2.setTransactionSuccessful();
            } finally {
                a2.endTransaction();
            }
        }
        hVar.c(new f3.e(iVar.f11565g.d() + this.f8426c, (Y2.i) this.f8427d));
        return null;
    }

    public /* synthetic */ b(e3.i iVar, Iterable iterable, Y2.i iVar2, long j9) {
        this.f8424a = 2;
        this.f8425b = iVar;
        this.f8428e = iterable;
        this.f8427d = iVar2;
        this.f8426c = j9;
    }
}
