package Db;

import com.onesignal.session.internal.influence.InfluenceChannel;
import com.onesignal.session.internal.influence.InfluenceType;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.X;

/* JADX INFO: compiled from: OutcomeEventsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDb/q;", "LDb/d;", "Lv9/c;", "_databaseProvider", "<init>", "(Lv9/c;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p343v9.c f1265a;

    /* JADX INFO: compiled from: OutcomeEventsRepository.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1266a;

        static {
            int[] iArr = new int[InfluenceType.values().length];
            try {
                iArr[InfluenceType.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InfluenceType.INDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1266a = iArr;
        }
    }

    public q(@NotNull p343v9.c _databaseProvider) {
        Intrinsics.checkNotNullParameter(_databaseProvider, "_databaseProvider");
        this.f1265a = _databaseProvider;
    }

    public static final void g(q qVar, InfluenceType influenceType, A a10, A a11, String str, z zVar) {
        qVar.getClass();
        int i10 = a.f1266a[influenceType.ordinal()];
        if (i10 == 1) {
            a10.f1201b = new JSONArray(str);
            if (zVar != null) {
                zVar.f1294a = a10;
                return;
            } else {
                new z(a10, null);
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        a11.f1201b = new JSONArray(str);
        if (zVar != null) {
            zVar.f1295b = a11;
        } else {
            new z(null, a11);
        }
    }

    public static void h(ArrayList arrayList, JSONArray jSONArray, InfluenceChannel influenceChannel) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    Intrinsics.c(string);
                    arrayList.add(new C0558a(string, influenceChannel));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Db.d
    @Nullable
    public final Object a(@NotNull String str, @NotNull ArrayList arrayList, @NotNull p077ed.c cVar) {
        v vVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i10 = vVar.f1283d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.f1283d = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object obj = vVar.f1281b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = vVar.f1283d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = vVar.f1280a;
            kotlin.q.b(obj);
            return arrayList2;
        }
        kotlin.q.b(obj);
        ArrayList arrayList3 = new ArrayList();
        Ae.b bVar = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        w wVar = new w(arrayList, str, this, arrayList3, null);
        vVar.f1280a = arrayList3;
        vVar.f1283d = 1;
        return C3279g.h(aVar, wVar, vVar) == coroutineSingletons ? coroutineSingletons : arrayList3;
    }

    @Override // Db.d
    @Nullable
    public final Object b(@NotNull f fVar, @NotNull l lVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new x(fVar, this, null), lVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Db.d
    @Nullable
    public final Object c(@NotNull f fVar, @NotNull k kVar) {
        S9.a.b("OutcomeEventsCache.saveUniqueOutcomeEventParams(eventParams: " + fVar + ')');
        Object objH = C3279g.h(Ae.a.f186c, new y(fVar, this, null), kVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Db.d
    @Nullable
    public final Object d(@NotNull p077ed.c cVar) {
        t tVar;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f1275d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f1275d = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object obj = tVar.f1273b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar.f1275d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList = tVar.f1272a;
            kotlin.q.b(obj);
            return arrayList;
        }
        kotlin.q.b(obj);
        ArrayList arrayList2 = new ArrayList();
        Ae.b bVar = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        u uVar = new u(this, arrayList2, null);
        tVar.f1272a = arrayList2;
        tVar.f1275d = 1;
        return C3279g.h(aVar, uVar, tVar) == coroutineSingletons ? coroutineSingletons : arrayList2;
    }

    @Override // Db.d
    @Nullable
    public final Object e(@NotNull f fVar, @NotNull p077ed.c cVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new s(this, fVar, null), cVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Db.d
    @Nullable
    public final Object f(@NotNull i.b bVar) {
        Ae.b bVar2 = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new r("notification", "notification_id", this, null), bVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }
}
