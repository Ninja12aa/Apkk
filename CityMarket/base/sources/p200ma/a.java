package p200ma;

import Ae.b;
import X9.C1277a;
import X9.h;
import X9.u;
import X9.x;
import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.X;
import p343v9.c;

/* JADX INFO: compiled from: InAppRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lma/a;", "Lla/a;", "Lv9/c;", "_databaseProvider", "LN9/a;", "_time", "Lga/a;", "_prefs", "<init>", "(Lv9/c;LN9/a;Lga/a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p185la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f33401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f33402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p105ga.a f33403c;

    /* JADX INFO: renamed from: ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppRepository.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lma/a$a;", "", "<init>", "()V", "", "IAM_CACHE_DATA_LIFETIME", "J", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0416a {
        private C0416a() {
        }

        public /* synthetic */ C0416a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0416a(null);
    }

    public a(@NotNull c _databaseProvider, @NotNull N9.a _time, @NotNull p105ga.a _prefs) {
        Intrinsics.checkNotNullParameter(_databaseProvider, "_databaseProvider");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f33401a = _databaseProvider;
        this.f33402b = _time;
        this.f33403c = _prefs;
    }

    @Override // p185la.a
    @Nullable
    public final Object a(@NotNull C1277a c1277a, @NotNull x xVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("message_id", c1277a.f9625a);
        h hVar = c1277a.f9629e;
        contentValues.put("display_quantity", new Integer(hVar.f9662c));
        contentValues.put("last_display", new Long(hVar.f9661b));
        contentValues.put("click_ids", c1277a.f9628d.toString());
        contentValues.put("displayed_in_session", Boolean.valueOf(c1277a.f9631g));
        b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new e(this, contentValues, c1277a, null), xVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p185la.a
    @Nullable
    public final Object b(@NotNull p077ed.c cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f33410d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f33410d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f33408b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f33410d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList = cVar2.f33407a;
            q.b(obj);
            return arrayList;
        }
        q.b(obj);
        ArrayList arrayList2 = new ArrayList();
        b bVar = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        d dVar = new d(this, arrayList2, null);
        cVar2.f33407a = arrayList2;
        cVar2.f33410d = 1;
        return C3279g.h(aVar, dVar, cVar2) == coroutineSingletons ? coroutineSingletons : arrayList2;
    }

    @Override // p185la.a
    @Nullable
    public final Object c(@NotNull u.o oVar) {
        b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new b(this, null), oVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }
}
