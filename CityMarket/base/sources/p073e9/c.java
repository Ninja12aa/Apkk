package p073e9;

import Ce.d;
import Ce.e;
import com.onesignal.common.consistency.enums.IamFetchRywTokenKey;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p057d9.a;
import p057d9.b;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: ConsistencyManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Le9/c;", "Lf9/c;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements p088f9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f26845a = e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f26846b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f26847c = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p088f9.c
    @Nullable
    public final Object a(@NotNull String str, @NotNull IamFetchRywTokenKey iamFetchRywTokenKey, @NotNull b bVar, @NotNull p077ed.c cVar) {
        b bVar2;
        d dVar;
        c cVar2;
        p088f9.b bVar3;
        if (cVar instanceof b) {
            bVar2 = (b) cVar;
            int i10 = bVar2.f26844h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar2.f26844h = i10 - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(this, cVar);
            }
        } else {
            bVar2 = new b(this, cVar);
        }
        Object obj = bVar2.f26842f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f26844h;
        if (i11 == 0) {
            q.b(obj);
            dVar = this.f26845a;
            bVar2.f26837a = this;
            bVar2.f26838b = str;
            bVar2.f26839c = iamFetchRywTokenKey;
            bVar2.f26840d = bVar;
            bVar2.f26841e = dVar;
            bVar2.f26844h = 1;
            if (dVar.a(bVar2, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar2 = this;
            bVar3 = iamFetchRywTokenKey;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar2 = bVar2.f26841e;
            bVar = bVar2.f26840d;
            p088f9.b bVar4 = bVar2.f26839c;
            String str2 = bVar2.f26838b;
            cVar2 = bVar2.f26837a;
            q.b(obj);
            dVar = dVar2;
            str = str2;
            bVar3 = bVar4;
        }
        try {
            LinkedHashMap linkedHashMap = cVar2.f26846b;
            Object linkedHashMap2 = linkedHashMap.get(str);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(str, linkedHashMap2);
            }
            ((Map) linkedHashMap2).put(bVar3, bVar);
            cVar2.d();
            Unit unit = Unit.f31176a;
            return Unit.f31176a;
        } finally {
            dVar.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p088f9.c
    @Nullable
    public final Object b(@NotNull a aVar, @NotNull p077ed.c cVar) {
        a aVar2;
        d dVar;
        c cVar2;
        p088f9.a aVar3;
        if (cVar instanceof a) {
            aVar2 = (a) cVar;
            int i10 = aVar2.f26836f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f26836f = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(this, cVar);
            }
        } else {
            aVar2 = new a(this, cVar);
        }
        Object obj = aVar2.f26834d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f26836f;
        if (i11 == 0) {
            q.b(obj);
            dVar = this.f26845a;
            aVar2.f26831a = this;
            aVar2.f26832b = aVar;
            aVar2.f26833c = dVar;
            aVar2.f26836f = 1;
            if (dVar.a(aVar2, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar2 = this;
            aVar3 = aVar;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar2 = aVar2.f26833c;
            p088f9.a aVar4 = aVar2.f26832b;
            cVar2 = aVar2.f26831a;
            q.b(obj);
            dVar = dVar2;
            aVar3 = aVar4;
        }
        try {
            C3304t c3304tB = C3279g.b();
            cVar2.f26847c.add(new Pair(aVar3, c3304tB));
            cVar2.d();
            return c3304tB;
        } finally {
            dVar.b(null);
        }
    }

    @Override // p088f9.c
    @Nullable
    public final Unit c() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = this.f26847c;
        for (Pair pair : arrayList2) {
            p088f9.a aVar = (p088f9.a) pair.f31174a;
            InterfaceC3302s interfaceC3302s = (InterfaceC3302s) pair.f31175b;
            aVar.getClass();
            if (!interfaceC3302s.B0()) {
                interfaceC3302s.f0(null);
            }
            arrayList.add(new Pair(aVar, interfaceC3302s));
        }
        arrayList2.removeAll(arrayList);
        return Unit.f31176a;
    }

    public final void d() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = this.f26847c;
        for (Pair pair : arrayList2) {
            p088f9.a aVar = (p088f9.a) pair.f31174a;
            InterfaceC3302s interfaceC3302s = (InterfaceC3302s) pair.f31175b;
            LinkedHashMap linkedHashMap = this.f26846b;
            if (aVar.a(linkedHashMap)) {
                b bVarB = aVar.b(linkedHashMap);
                if (!interfaceC3302s.B0()) {
                    interfaceC3302s.f0(bVarB);
                }
                arrayList.add(new Pair(aVar, interfaceC3302s));
            }
        }
        arrayList2.removeAll(arrayList);
    }
}
