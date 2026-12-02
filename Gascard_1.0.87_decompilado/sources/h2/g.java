package h2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import b2.i;
import e2.EnumC0921c;
import i2.C1050e;
import i2.InterfaceC1049d;
import i2.h;
import io.sentry.C1174q;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k2.InterfaceC1369a;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements j2.b, x3.g {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7669H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f7670L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f7671M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f7672Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f7673X;

    public /* synthetic */ g(L4.a aVar, Iterable iterable, i iVar, long j) {
        this.f7669H = 0;
        this.f7671M = aVar;
        this.f7672Q = iterable;
        this.f7673X = iVar;
        this.f7670L = j;
    }

    @Override // x3.g
    public ScheduledFuture a(final C1174q c1174q) {
        switch (this.f7669H) {
            case 1:
                x3.f fVar = (x3.f) this.f7671M;
                Runnable runnable = (Runnable) this.f7672Q;
                return fVar.f14066L.schedule(new x3.d(fVar, runnable, c1174q, 1), this.f7670L, (TimeUnit) this.f7673X);
            default:
                final x3.f fVar2 = (x3.f) this.f7671M;
                final Callable callable = (Callable) this.f7672Q;
                return fVar2.f14066L.schedule(new Callable() { // from class: x3.e
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return f.this.f14065H.submit(new RunnableC1758s(callable, 14, c1174q));
                    }
                }, this.f7670L, (TimeUnit) this.f7673X);
        }
    }

    @Override // j2.b
    public Object e() {
        L4.a aVar = (L4.a) this.f7671M;
        Iterable iterable = (Iterable) this.f7672Q;
        i iVar = (i) this.f7673X;
        h hVar = (h) ((InterfaceC1049d) aVar.f1919c);
        hVar.getClass();
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + h.C(iterable);
            SQLiteDatabase a6 = hVar.a();
            a6.beginTransaction();
            try {
                a6.compileStatement(str).execute();
                Cursor rawQuery = a6.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        hVar.q(rawQuery.getInt(0), EnumC0921c.MAX_RETRIES_REACHED, rawQuery.getString(1));
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                a6.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a6.setTransactionSuccessful();
            } finally {
                a6.endTransaction();
            }
        }
        hVar.c(new C1050e(((InterfaceC1369a) aVar.f1923g).d() + this.f7670L, iVar));
        return null;
    }

    public /* synthetic */ g(x3.f fVar, Object obj, long j, TimeUnit timeUnit, int i6) {
        this.f7669H = i6;
        this.f7671M = fVar;
        this.f7672Q = obj;
        this.f7670L = j;
        this.f7673X = timeUnit;
    }
}
