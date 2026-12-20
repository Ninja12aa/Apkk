package p011ab;

import Ka.h;
import android.content.ContentValues;
import android.content.Context;
import java.util.ArrayList;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p075eb.i;
import p075eb.j;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.C3279g;
import p316te.X;
import p343v9.c;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lab/b;", "LZa/b;", "Ln9/e;", "_applicationService", "LZa/a;", "_queryHelper", "Lv9/c;", "_databaseProvider", "LN9/a;", "_time", "LPa/a;", "_badgeCountUpdater", "<init>", "(Ln9/e;LZa/a;Lv9/c;LN9/a;LPa/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements Za.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f10656f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String[] f10657g = {"title", "message", "notification_id", "android_notification_id", "full_data", "created_time"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f10658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Za.a f10659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f10660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final N9.a f10661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pa.a f10662e;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lab/b$a;", "", "<init>", "()V", "", "NOTIFICATION_CACHE_DATA_LIFETIME", "J", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(@NotNull e _applicationService, @NotNull Za.a _queryHelper, @NotNull c _databaseProvider, @NotNull N9.a _time, @NotNull Pa.a _badgeCountUpdater) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_queryHelper, "_queryHelper");
        Intrinsics.checkNotNullParameter(_databaseProvider, "_databaseProvider");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_badgeCountUpdater, "_badgeCountUpdater");
        this.f10658a = _applicationService;
        this.f10659b = _queryHelper;
        this.f10660c = _databaseProvider;
        this.f10661d = _time;
        this.f10662e = _badgeCountUpdater;
    }

    public static final boolean p(b bVar, int i10, boolean z10) {
        bVar.getClass();
        String str = "android_notification_id = " + i10 + " AND opened = 0 AND dismissed = 0";
        ContentValues contentValues = new ContentValues();
        contentValues.put("dismissed", (Integer) 1);
        boolean z11 = bVar.f10660c.a().n("notification", contentValues, str, null) > 0;
        bVar.f10662e.b();
        if (z10) {
            Ya.e eVar = Ya.e.f10116a;
            Context contextF = bVar.f10658a.f();
            eVar.getClass();
            Ya.e.e(contextF).cancel(i10);
        }
        return z11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Za.b
    @Nullable
    public final Object a(@Nullable String str, @NotNull p077ed.c cVar) {
        g gVar;
        F f10;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f10687d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f10687d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object obj = gVar.f10685b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f10687d;
        if (i11 == 0) {
            q.b(obj);
            if (str == null || "".equals(str)) {
                return Boolean.FALSE;
            }
            F f11 = new F();
            Ae.b bVar = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            h hVar = new h(str, this, f11, null);
            gVar.f10684a = f11;
            gVar.f10687d = 1;
            if (C3279g.h(aVar, hVar, gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = gVar.f10684a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    @Override // Za.b
    @Nullable
    public final Object b(@NotNull String str, boolean z10, @NotNull p077ed.c cVar) {
        i iVar;
        I i10;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i11 = iVar.f10696d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f10696d = i11 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj = iVar.f10694b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = iVar.f10696d;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            boolean zA = Intrinsics.a(str, "os_group_undefined");
            I i14 = new I();
            i14.f31220a = zA ? "group_id IS NULL" : "group_id = ?";
            i14.f31220a = p246p8.a.h((String) i14.f31220a, " AND dismissed = 0 AND opened = 0 AND ", new StringBuilder());
            StringBuilder sb2 = new StringBuilder();
            sb2.append((String) i14.f31220a);
            sb2.append(z10 ? "is_summary = 1" : "is_summary = 0");
            i14.f31220a = sb2.toString();
            String[] strArr = zA ? null : new String[]{str};
            Ae.b bVar = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            j jVar = new j(this, i14, strArr, i13, null);
            iVar.f10693a = i13;
            iVar.f10696d = 1;
            if (C3279g.h(aVar, jVar, iVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = iVar.f10693a;
            q.b(obj);
        }
        return i10.f31220a;
    }

    @Override // Za.b
    @Nullable
    public final Object c(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, int i10, @Nullable String str4, @Nullable String str5, long j10, @NotNull String str6, @NotNull i iVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new d(str, z10, i10, this, str2, str3, z11, str4, str5, j10, str6, null), iVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Za.b
    @Nullable
    public final Object d(@Nullable ArrayList arrayList, @NotNull p077ed.c cVar) {
        q qVar;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f10730d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f10730d = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object obj = qVar.f10728b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = qVar.f10730d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = qVar.f10727a;
            q.b(obj);
            return arrayList2;
        }
        q.b(obj);
        ArrayList arrayList3 = new ArrayList();
        Ae.b bVar = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        r rVar = new r(this, arrayList, arrayList3, null);
        qVar.f10727a = arrayList3;
        qVar.f10730d = 1;
        return C3279g.h(aVar, rVar, qVar) == coroutineSingletons ? coroutineSingletons : arrayList3;
    }

    @Override // Za.b
    @Nullable
    public final Object e(@NotNull String str, @NotNull h.d dVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new v(this, str, null), dVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Za.b
    @Nullable
    public final Object f(int i10, boolean z10, @Nullable String str, boolean z11, @NotNull p077ed.c cVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new s(str, z10, z11, this, i10, null), cVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Za.b
    @Nullable
    public final Object g(int i10, @NotNull p077ed.c cVar) {
        return q(i10, true, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Za.b
    @Nullable
    public final Object h(@NotNull String str, @NotNull p077ed.c cVar) {
        o oVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f10721d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f10721d = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object obj = oVar.f10719b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f10721d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList = oVar.f10718a;
            q.b(obj);
            return arrayList;
        }
        q.b(obj);
        ArrayList arrayList2 = new ArrayList();
        Ae.b bVar = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        p pVar = new p(str, this, arrayList2, null);
        oVar.f10718a = arrayList2;
        oVar.f10721d = 1;
        return C3279g.h(aVar, pVar, oVar) == coroutineSingletons ? coroutineSingletons : arrayList2;
    }

    @Override // Za.b
    @Nullable
    public final Object i(@NotNull h.b bVar) {
        Ae.b bVar2 = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new w(this, null), bVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Za.b
    @Nullable
    public final Object j(int i10, @NotNull j jVar) {
        return q(i10, false, jVar);
    }

    @Override // Za.b
    @Nullable
    public final Object k(int i10, @NotNull p077ed.c cVar, @NotNull String str) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new e(i10, str, this, null), cVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Za.b
    @Nullable
    public final Object l(int i10, int i11, @NotNull p138ib.a aVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new c(i11, this, i10, null), aVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Za.b
    @Nullable
    public final Object m(int i10, @NotNull p077ed.c cVar) {
        m mVar;
        I i11;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i12 = mVar.f10713d;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                mVar.f10713d = i12 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f10711b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = mVar.f10713d;
        if (i13 == 0) {
            q.b(obj);
            I i14 = new I();
            Ae.b bVar = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            n nVar = new n(this, i10, i14, null);
            mVar.f10710a = i14;
            mVar.f10713d = 1;
            if (C3279g.h(aVar, nVar, mVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i11 = i14;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = mVar.f10710a;
            q.b(obj);
        }
        return i11.f31220a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Za.b
    @Nullable
    public final Object n(@NotNull String str, @NotNull p077ed.c cVar) {
        k kVar;
        I i10;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f10705d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f10705d = i11 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object obj = kVar.f10703b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = kVar.f10705d;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            Ae.b bVar = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            l lVar = new l(this, str, i13, null);
            kVar.f10702a = i13;
            kVar.f10705d = 1;
            if (C3279g.h(aVar, lVar, kVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = kVar.f10702a;
            q.b(obj);
        }
        return i10.f31220a;
    }

    @Override // Za.b
    @Nullable
    public final Object o(@NotNull h.a aVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new f(this, null), aVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(int i10, boolean z10, p077ed.c cVar) {
        t tVar;
        F f10;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i11 = tVar.f10746d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tVar.f10746d = i11 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object obj = tVar.f10744b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = tVar.f10746d;
        if (i12 == 0) {
            q.b(obj);
            F f11 = new F();
            Ae.b bVar = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            u uVar = new u(f11, this, i10, z10, null);
            tVar.f10743a = f11;
            tVar.f10746d = 1;
            if (C3279g.h(aVar, uVar, tVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = tVar.f10743a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }
}
