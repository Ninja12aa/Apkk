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
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKb/c;", "LJb/b;", "LA9/b;", "_httpClient", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements Jb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f4366a;

    public c(@NotNull A9.b _httpClient) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        this.f4366a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // Jb.b
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull p077ed.c cVar) throws p120h9.a {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f4362c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4362c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objB = aVar.f4360a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f4362c;
        if (i11 == 0) {
            q.b(objB);
            B9.i iVar = new B9.i(null, null, null, null, str5, 15, null);
            aVar.f4362c = 1;
            objB = this.f4366a.b("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/identity/" + str4, iVar, aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objB);
        }
        A9.a aVar2 = (A9.a) objB;
        if (aVar2.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar2.f178a, aVar2.f179b, aVar2.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // Jb.b
    @Nullable
    public final Serializable b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Map map, @Nullable String str4, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f4365c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f4365c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objA = bVar.f4363a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f4365c;
        if (i11 == 0) {
            q.b(objA);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            p041c9.h.b(jSONObject2, map);
            JSONObject jSONObjectPut = jSONObject.put("identity", jSONObject2);
            Intrinsics.c(jSONObjectPut);
            B9.i iVar = new B9.i(null, null, null, null, str4, 15, null);
            bVar.f4365c = 1;
            objA = this.f4366a.a("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/identity", jSONObjectPut, iVar, bVar);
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
        String str5 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str5, aVar.f180c);
        }
        Intrinsics.c(str5);
        JSONObject jSONObject3 = new JSONObject(str5).getJSONObject("identity");
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
        HashMap mapK = p041c9.h.k(jSONObject3);
        LinkedHashMap linkedHashMap = new LinkedHashMap(H.c(mapK.size()));
        for (Map.Entry entry : mapK.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }
}
