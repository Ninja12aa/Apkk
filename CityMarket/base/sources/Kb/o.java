package Kb;

import io.flutter.plugins.firebase.analytics.Constants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKb/o;", "LJb/d;", "LA9/b;", "_httpClient", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class o implements Jb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f4395a;

    public o(@NotNull A9.b _httpClient) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        this.f4395a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Jb.d
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Jb.f fVar, boolean z10, @NotNull Jb.e propertiesDeltas, @Nullable String str4, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        n nVar;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f4394c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f4394c = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object objA = nVar.f4392a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f4394c;
        if (i11 == 0) {
            q.b(objA);
            JSONObject jSONObjectPut = new JSONObject().put("refresh_device_metadata", z10);
            if (fVar.f3864a != null || fVar.f3865b != null || fVar.f3866c != null || fVar.f3867d != null || fVar.f3868e != null || fVar.f3869f != null) {
                d.f4367a.getClass();
                jSONObjectPut.put("properties", d.b(fVar));
            }
            Long l9 = propertiesDeltas.f3860a;
            List<Jb.g> list = propertiesDeltas.f3863d;
            BigDecimal bigDecimal = propertiesDeltas.f3862c;
            Integer num = propertiesDeltas.f3861b;
            if (l9 != null || num != null || bigDecimal != null || list != null) {
                d.f4367a.getClass();
                Intrinsics.checkNotNullParameter(propertiesDeltas, "propertiesDeltas");
                JSONObject jSONObject = new JSONObject();
                p041c9.h.c(propertiesDeltas.f3860a, "session_time", jSONObject);
                p041c9.h.c(num, "session_count", jSONObject);
                p041c9.h.c(bigDecimal != null ? bigDecimal.toString() : null, "amount_spent", jSONObject);
                e create = e.f4369a;
                Intrinsics.checkNotNullParameter(jSONObject, "<this>");
                Intrinsics.checkNotNullParameter("purchases", Constants.NAME);
                Intrinsics.checkNotNullParameter(create, "create");
                if (list != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject2 = (JSONObject) create.invoke(it.next());
                        if (jSONObject2 != null) {
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("purchases", jSONArray);
                }
                jSONObjectPut.put("deltas", jSONObject);
            }
            Intrinsics.c(jSONObjectPut);
            B9.i iVar = new B9.i(null, null, null, null, str4, 15, null);
            nVar.f4394c = 1;
            objA = this.f4395a.a("apps/" + str + "/users/by/" + str2 + '/' + str3, jSONObjectPut, iVar, nVar);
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
        JSONObject jSONObject3 = str5 != null ? new JSONObject(str5) : null;
        String strI = jSONObject3 != null ? p041c9.h.i("ryw_token", jSONObject3) : null;
        Long lH = jSONObject3 != null ? p041c9.h.h("ryw_delay", jSONObject3) : null;
        if (strI != null) {
            return new p057d9.b(strI, lH);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // Jb.d
    @Nullable
    public final Object b(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull p077ed.c cVar) throws p120h9.a {
        m mVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f4391c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f4391c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objE = mVar.f4389a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f4391c;
        if (i11 == 0) {
            q.b(objE);
            B9.i iVar = new B9.i(null, null, null, null, str4, 15, null);
            mVar.f4391c = 1;
            objE = this.f4395a.e("apps/" + str + "/users/by/" + str2 + '/' + str3, iVar, mVar);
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
        String str5 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str5, aVar.f180c);
        }
        d dVar = d.f4367a;
        JSONObject jSONObject = new JSONObject(str5);
        dVar.getClass();
        return d.a(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Jb.d
    @Nullable
    public final Object c(@NotNull String str, @NotNull LinkedHashMap linkedHashMap, @NotNull ArrayList subscriptions, @NotNull Jb.f fVar, @Nullable String str2, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        l lVar;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f4388c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f4388c = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object objD = lVar.f4386a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = lVar.f4388c;
        if (i11 == 0) {
            q.b(objD);
            JSONObject jSONObject = new JSONObject();
            if (!linkedHashMap.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                p041c9.h.b(jSONObject2, linkedHashMap);
                jSONObject.put("identity", jSONObject2);
            }
            if (!subscriptions.isEmpty()) {
                d.f4367a.getClass();
                Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
                JSONArray jSONArray = new JSONArray();
                Iterator it = subscriptions.iterator();
                while (it.hasNext()) {
                    jSONArray.put(d.c((Jb.h) it.next()));
                }
                jSONObject.put("subscriptions", jSONArray);
            }
            if (fVar.f3864a != null || fVar.f3865b != null || fVar.f3866c != null || fVar.f3867d != null || fVar.f3868e != null || fVar.f3869f != null) {
                d.f4367a.getClass();
                jSONObject.put("properties", d.b(fVar));
            }
            jSONObject.put("refresh_device_metadata", true);
            B9.i iVar = new B9.i(null, null, null, null, str2, 15, null);
            lVar.f4388c = 1;
            objD = this.f4395a.d("apps/" + str + "/users", jSONObject, iVar, lVar);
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
        String str3 = aVar.f179b;
        if (!zA) {
            throw new p120h9.a(aVar.f178a, str3, aVar.f180c);
        }
        d dVar = d.f4367a;
        Intrinsics.c(str3);
        JSONObject jSONObject3 = new JSONObject(str3);
        dVar.getClass();
        return d.a(jSONObject3);
    }
}
