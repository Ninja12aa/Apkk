package p186lb;

import Ya.c;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p025b9.e;
import p041c9.i;
import p170kb.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationOpenedProcessorHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Llb/h;", "Lkb/b;", "Lfb/b;", "_lifecycleService", "<init>", "(Lfb/b;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p090fb.b f33148a;

    public h(@NotNull p090fb.b _lifecycleService) {
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        this.f33148a = _lifecycleService;
    }

    @Override // p170kb.b
    @Nullable
    public final Object a(@NotNull Activity activity, @Nullable Intent intent, @NotNull e eVar) {
        JSONObject jsonObject;
        Object objB;
        if (intent == null) {
            return Unit.f31176a;
        }
        c.f10110a.getClass();
        if (c.c(intent.getExtras())) {
            Bundle extras = intent.getExtras();
            i iVar = i.f16544a;
            Intrinsics.c(extras);
            iVar.getClass();
            jsonObject = i.a(extras);
            try {
                Ya.e.f10116a.getClass();
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                String str = (String) new JSONObject(jsonObject.optString("custom")).remove("actionId");
                if (str != null) {
                    jsonObject.put("actionId", str);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        } else {
            jsonObject = null;
        }
        return (jsonObject != null && (objB = b(activity, jsonObject, eVar)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objB : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Activity activity, JSONObject jSONObject, p077ed.c cVar) {
        g gVar;
        h hVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f33147f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f33147f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objA = gVar.f33145d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f33147f;
        if (i11 != 0) {
            if (i11 == 1) {
                jSONObject = gVar.f33144c;
                activity = gVar.f33143b;
                hVar = gVar.f33142a;
                q.b(objA);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objA);
            }
            return Unit.f31176a;
        }
        q.b(objA);
        gVar.f33142a = this;
        gVar.f33143b = activity;
        gVar.f33144c = jSONObject;
        gVar.f33147f = 1;
        objA = this.f33148a.a(activity, jSONObject, gVar);
        if (objA == coroutineSingletons) {
            return coroutineSingletons;
        }
        hVar = this;
        if (!((Boolean) objA).booleanValue()) {
            return Unit.f31176a;
        }
        p090fb.b bVar = hVar.f33148a;
        i.f16544a.getClass();
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        gVar.f33142a = null;
        gVar.f33143b = null;
        gVar.f33144c = null;
        gVar.f33147f = 2;
        if (bVar.h(activity, jSONArrayPut, gVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
