package H;

import B.RunnableC0008c;
import X2.AbstractC0329u;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import p2.EnumC1677c;
import t2.C1745e;
import t2.C1748h;
import t2.InterfaceC1746f;
import u2.InterfaceC1789b;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements androidx.concurrent.futures.l, InterfaceC1489b, InterfaceC1789b, InterfaceC1746f {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1739S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f1740T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f1741U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f1742V;

    public /* synthetic */ e(ConfigFetchHandler configFetchHandler, long j, HashMap hashMap) {
        this.f1739S = 2;
        this.f1742V = configFetchHandler;
        this.f1741U = j;
        this.f1740T = hashMap;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        s2.g gVar = (s2.g) this.f1742V;
        long a3 = gVar.f11739g.a() + this.f1741U;
        C1748h c1748h = (C1748h) gVar.f11735c;
        m2.j jVar = (m2.j) this.f1740T;
        c1748h.getClass();
        c1748h.d(new C1745e(a3, jVar));
        return null;
    }

    @Override // t2.InterfaceC1746f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i5 = ((EnumC1677c) this.f1740T).f11499S;
        String num = Integer.toString(i5);
        String str = (String) this.f1742V;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, num});
        try {
            boolean z2 = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.f1741U;
            if (z2) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i5)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put(Constants.REASON, Integer.valueOf(i5));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$fetch$0;
        lambda$fetch$0 = ((ConfigFetchHandler) this.f1742V).lambda$fetch$0(this.f1741U, (HashMap) this.f1740T, abstractC1497j);
        return lambda$fetch$0;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f1739S) {
            case 0:
                ListenableFuture listenableFuture = (ListenableFuture) this.f1742V;
                l.g(listenableFuture, kVar);
                if (!listenableFuture.isDone()) {
                    long j = this.f1741U;
                    final ScheduledFuture schedule = ((G.e) this.f1740T).schedule(new f(kVar, listenableFuture, j), j, TimeUnit.MILLISECONDS);
                    final int i5 = 0;
                    listenableFuture.addListener(new Runnable() { // from class: H.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i5) {
                                case 0:
                                    schedule.cancel(true);
                                    break;
                                default:
                                    schedule.cancel(true);
                                    break;
                            }
                        }
                    }, AbstractC0329u.a());
                }
                return "TimeoutFuture[" + listenableFuture + "]";
            default:
                androidx.concurrent.futures.n nVar = (androidx.concurrent.futures.n) this.f1742V;
                l.g(nVar, kVar);
                if (!nVar.f5597T.isDone()) {
                    final ScheduledFuture schedule2 = ((G.e) this.f1740T).schedule(new RunnableC0008c(16, kVar, nVar), this.f1741U, TimeUnit.MILLISECONDS);
                    final int i6 = 1;
                    nVar.addListener(new Runnable() { // from class: H.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i6) {
                                case 0:
                                    schedule2.cancel(true);
                                    break;
                                default:
                                    schedule2.cancel(true);
                                    break;
                            }
                        }
                    }, AbstractC0329u.a());
                }
                return "TimeoutFuture[" + nVar + "]";
        }
    }

    public /* synthetic */ e(Object obj, Object obj2, long j, int i5) {
        this.f1739S = i5;
        this.f1742V = obj;
        this.f1740T = obj2;
        this.f1741U = j;
    }
}
