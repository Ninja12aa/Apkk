package Kb;

import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKb/k;", "LJb/c;", "LA9/b;", "_httpClient", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class k implements Jb.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f4385a;

    public k(@NotNull A9.b _httpClient) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        this.f4385a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // Jb.c
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull p077ed.c cVar) throws p120h9.a {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f4375c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f4375c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objB = gVar.f4373a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f4375c;
        if (i11 == 0) {
            q.b(objB);
            B9.i iVar = new B9.i(null, null, null, null, str3, 15, null);
            gVar.f4375c = 1;
            objB = this.f4385a.b("apps/" + str + "/subscriptions/" + str2, iVar, gVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objB);
        }
        A9.a aVar = (A9.a) objB;
        if (aVar.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar.f178a, aVar.f179b, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // Jb.c
    @Nullable
    public final Object b(@NotNull String str, @NotNull String str2, @NotNull Jb.h hVar, @Nullable String str3, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        j jVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f4384c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f4384c = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objA = jVar.f4382a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f4384c;
        if (i11 == 0) {
            q.b(objA);
            JSONObject jSONObject = new JSONObject();
            d.f4367a.getClass();
            JSONObject jSONObjectPut = jSONObject.put("subscription", d.c(hVar));
            Intrinsics.c(jSONObjectPut);
            B9.i iVar = new B9.i(null, null, null, null, str3, 15, null);
            jVar.f4384c = 1;
            objA = this.f4385a.a("apps/" + str + "/subscriptions/" + str2, jSONObjectPut, iVar, jVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objA);
        }
        A9.a aVar = (A9.a) objA;
        boolean zA = aVar.a();
        String str4 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str4, aVar.f180c);
        }
        JSONObject jSONObject2 = str4 != null ? new JSONObject(str4) : null;
        String strI = jSONObject2 != null ? p041c9.h.i("ryw_token", jSONObject2) : null;
        Long lH = jSONObject2 != null ? p041c9.h.h("ryw_delay", jSONObject2) : null;
        if (strI != null) {
            return new p057d9.b(strI, lH);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // Jb.c
    @Nullable
    public final Object c(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        i iVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f4381c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f4381c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objA = iVar.f4379a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f4381c;
        if (i11 == 0) {
            q.b(objA);
            JSONObject jSONObjectPut = new JSONObject().put("identity", new JSONObject().put(str3, str4));
            String strN = androidx.camera.camera2.pipe.internal.j.n("apps/", str, "/subscriptions/", str2, "/owner");
            Intrinsics.c(jSONObjectPut);
            B9.i iVar2 = new B9.i(null, null, null, null, str5, 15, null);
            iVar.f4381c = 1;
            objA = this.f4385a.a(strN, jSONObjectPut, iVar2, iVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objA);
        }
        A9.a aVar = (A9.a) objA;
        if (aVar.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar.f178a, aVar.f179b, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // Jb.c
    @Nullable
    public final Serializable d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Jb.h hVar, @Nullable String str4, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f4372c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f4372c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objD = fVar.f4370a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f4372c;
        if (i11 == 0) {
            q.b(objD);
            d.f4367a.getClass();
            JSONObject jSONObjectPut = new JSONObject().put("subscription", d.c(hVar));
            Intrinsics.c(jSONObjectPut);
            B9.i iVar = new B9.i(null, null, null, null, str4, 15, null);
            fVar.f4372c = 1;
            objD = this.f4385a.d("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions", jSONObjectPut, iVar, fVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objD);
        }
        A9.a aVar = (A9.a) objD;
        boolean zA = aVar.a();
        String str5 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str5, aVar.f180c);
        }
        JSONObject jSONObject = str5 != null ? new JSONObject(str5) : null;
        JSONObject jSONObjectG = jSONObject != null ? p041c9.h.g("subscription", jSONObject) : null;
        if (jSONObjectG == null || !jSONObjectG.has("id")) {
            return null;
        }
        String strI = p041c9.h.i("ryw_token", jSONObject);
        return new Pair(jSONObjectG.getString("id"), strI != null ? new p057d9.b(strI, p041c9.h.h("ryw_delay", jSONObject)) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Jb.c
    @Nullable
    public final Serializable e(@NotNull String str, @NotNull String str2, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        h hVar;
        Map mapF;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f4378c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f4378c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objE = hVar.f4376a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f4378c;
        if (i11 == 0) {
            q.b(objE);
            hVar.f4378c = 1;
            objE = this.f4385a.e("apps/" + str + "/subscriptions/" + str2 + "/user/identity", null, hVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objE);
        }
        A9.a aVar = (A9.a) objE;
        boolean zA = aVar.a();
        String str3 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str3, aVar.f180c);
        }
        Intrinsics.c(str3);
        JSONObject jSONObjectG = p041c9.h.g("identity", new JSONObject(str3));
        if (jSONObjectG != null) {
            HashMap mapK = p041c9.h.k(jSONObjectG);
            mapF = new LinkedHashMap(H.c(mapK.size()));
            for (Map.Entry entry : mapK.entrySet()) {
                mapF.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            mapF = I.f();
        }
        return (Serializable) mapF;
    }
}
