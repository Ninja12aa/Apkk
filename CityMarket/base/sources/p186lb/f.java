package p186lb;

import Ya.e;
import Za.b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import java.util.Iterator;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.i;
import p077ed.c;
import p170kb.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.E;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Llb/f;", "Lkb/a;", "Lvb/a;", "_summaryManager", "LZa/b;", "_dataController", "Lt9/b;", "_configModelStore", "Lfb/b;", "_lifecycleService", "<init>", "(Lvb/a;LZa/b;Lt9/b;Lfb/b;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p345vb.a f33138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f33139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f33140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p090fb.b f33141d;

    public f(@NotNull p345vb.a _summaryManager, @NotNull b _dataController, @NotNull p311t9.b _configModelStore, @NotNull p090fb.b _lifecycleService) {
        Intrinsics.checkNotNullParameter(_summaryManager, "_summaryManager");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        this.f33138a = _summaryManager;
        this.f33139b = _dataController;
        this.f33140c = _configModelStore;
        this.f33141d = _lifecycleService;
    }

    @Override // p170kb.a
    @Nullable
    public final Object a(@NotNull Context context, @NotNull Intent intent, @NotNull c cVar) {
        if (!intent.hasExtra("onesignalData") && !intent.hasExtra("summary") && !intent.hasExtra("androidNotificationId")) {
            return Unit.f31176a;
        }
        if (intent.getBooleanExtra("action_button", false)) {
            Intrinsics.c(context);
            E.b(context).a(intent.getIntExtra("androidNotificationId", 0), null);
            if (Build.VERSION.SDK_INT < 31) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
        Object objD = d(context, intent, cVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(JSONArray jSONArray, String str, c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f33114d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f33114d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objH = bVar.f33112b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f33114d;
        if (i11 == 0) {
            q.b(objH);
            bVar.f33111a = jSONArray;
            bVar.f33114d = 1;
            objH = this.f33139b.h(str, bVar);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONArray = bVar.f33111a;
            q.b(objH);
        }
        Iterator it = ((List) objH).iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject(((b.a) it.next()).f10309c));
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(Context context, Intent intent, boolean z10, c cVar) {
        c cVar2;
        Object objB;
        f fVar;
        String str;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f33121g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f33121g = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        c cVar3 = cVar2;
        Object obj = cVar3.f33119e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar3.f33121g;
        if (i11 != 0) {
            if (i11 == 1) {
                z10 = cVar3.f33118d;
                str = cVar3.f33117c;
                intent = cVar3.f33116b;
                fVar = cVar3.f33115a;
                q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
        q.b(obj);
        String stringExtra = intent.getStringExtra("summary");
        cVar3.f33115a = this;
        cVar3.f33116b = intent;
        cVar3.f33117c = stringExtra;
        cVar3.f33118d = z10;
        cVar3.f33121g = 1;
        if (stringExtra != null) {
            objB = this.f33138a.b(stringExtra, cVar3);
            if (objB != coroutineSingletons) {
                objB = Unit.f31176a;
            }
        } else {
            e.f10116a.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            int i12 = 0;
            for (StatusBarNotification statusBarNotification : e.c(context)) {
                if ((statusBarNotification.getNotification().flags & 512) == 0 && "os_group_undefined".equals(statusBarNotification.getNotification().getGroup())) {
                    i12++;
                }
            }
            if (i12 < 1) {
                e.f10116a.getClass();
                e.e(context).cancel(-718463522);
            }
            objB = Unit.f31176a;
        }
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        fVar = this;
        str = stringExtra;
        b bVar = fVar.f33139b;
        int intExtra = intent.getIntExtra("androidNotificationId", 0);
        boolean clearGroupOnSummaryClick = fVar.f33140c.f().getClearGroupOnSummaryClick();
        cVar3.f33115a = null;
        cVar3.f33116b = null;
        cVar3.f33117c = null;
        cVar3.f33121g = 2;
        if (bVar.f(intExtra, z10, str, clearGroupOnSummaryClick, cVar3) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0104, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x011f, please report this as an issue */
    public final Object d(Context context, Intent intent, c cVar) {
        d dVar;
        String stringExtra;
        boolean booleanExtra;
        f fVar;
        a aVar;
        Object objE;
        Context context2;
        boolean z10;
        String str;
        Intent intent2;
        a aVar2;
        String stringExtra2;
        p345vb.a aVar3;
        Intent intent3;
        Context context3;
        f fVar2;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f33130i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f33130i = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f33128g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f33130i;
        if (i11 == 0) {
            q.b(obj);
            stringExtra = intent.getStringExtra("summary");
            booleanExtra = intent.getBooleanExtra("dismissed", false);
            if (booleanExtra) {
                fVar = this;
                aVar = null;
            } else {
                dVar.f33122a = this;
                dVar.f33123b = context;
                dVar.f33124c = intent;
                dVar.f33125d = stringExtra;
                dVar.f33127f = booleanExtra;
                dVar.f33130i = 1;
                objE = e(context, intent, stringExtra, dVar);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fVar = this;
            }
            dVar.f33122a = fVar;
            dVar.f33123b = context;
            dVar.f33124c = intent;
            dVar.f33125d = stringExtra;
            dVar.f33126e = aVar;
            dVar.f33127f = booleanExtra;
            dVar.f33130i = 2;
            if (fVar.c(context, intent, booleanExtra, dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            context2 = context;
            z10 = booleanExtra;
            str = stringExtra;
            a aVar4 = aVar;
            intent2 = intent;
            aVar2 = aVar4;
            if (str == null) {
                aVar3 = fVar.f33138a;
                dVar.f33122a = fVar;
                dVar.f33123b = context2;
                dVar.f33124c = intent2;
                dVar.f33125d = aVar2;
                dVar.f33126e = null;
                dVar.f33127f = z10;
                dVar.f33130i = 3;
                if (aVar3.a(stringExtra2, z10, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                intent3 = intent2;
                context3 = context2;
                fVar2 = fVar;
                context2 = context3;
                fVar = fVar2;
                intent2 = intent3;
            }
            S9.a.b("processIntent from context: " + context2 + " and intent: " + intent2);
            if (intent2.getExtras() != null) {
                S9.a.b("processIntent intent extras: " + intent2.getExtras());
            }
            if (!z10) {
                if (!(context2 instanceof Activity)) {
                    Intrinsics.c(aVar2);
                    dVar.f33122a = null;
                    dVar.f33123b = null;
                    dVar.f33124c = null;
                    dVar.f33125d = null;
                    dVar.f33126e = null;
                    dVar.f33130i = 4;
                    if (fVar.f33141d.h((Activity) context2, aVar2.f33109a, dVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return Unit.f31176a;
                }
                S9.a.c("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null);
            }
            return Unit.f31176a;
        }
        if (i11 == 1) {
            boolean z11 = dVar.f33127f;
            String str2 = (String) dVar.f33125d;
            Intent intent4 = dVar.f33124c;
            Context context4 = dVar.f33123b;
            fVar = dVar.f33122a;
            q.b(obj);
            booleanExtra = z11;
            context = context4;
            objE = obj;
            stringExtra = str2;
            intent = intent4;
        } else {
            if (i11 == 2) {
                z10 = dVar.f33127f;
                aVar2 = dVar.f33126e;
                str = (String) dVar.f33125d;
                intent2 = dVar.f33124c;
                context2 = dVar.f33123b;
                fVar = dVar.f33122a;
                q.b(obj);
                if (str == null && (stringExtra2 = intent2.getStringExtra("grp")) != null) {
                    aVar3 = fVar.f33138a;
                    dVar.f33122a = fVar;
                    dVar.f33123b = context2;
                    dVar.f33124c = intent2;
                    dVar.f33125d = aVar2;
                    dVar.f33126e = null;
                    dVar.f33127f = z10;
                    dVar.f33130i = 3;
                    if (aVar3.a(stringExtra2, z10, dVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    intent3 = intent2;
                    context3 = context2;
                    fVar2 = fVar;
                    context2 = context3;
                    fVar = fVar2;
                    intent2 = intent3;
                }
                S9.a.b("processIntent from context: " + context2 + " and intent: " + intent2);
                if (intent2.getExtras() != null) {
                    S9.a.b("processIntent intent extras: " + intent2.getExtras());
                }
                if (!z10) {
                    if (!(context2 instanceof Activity)) {
                        S9.a.c("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null);
                    } else {
                        Intrinsics.c(aVar2);
                        dVar.f33122a = null;
                        dVar.f33123b = null;
                        dVar.f33124c = null;
                        dVar.f33125d = null;
                        dVar.f33126e = null;
                        dVar.f33130i = 4;
                        if (fVar.f33141d.h((Activity) context2, aVar2.f33109a, dVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Unit.f31176a;
            }
            if (i11 == 3) {
                z10 = dVar.f33127f;
                aVar2 = (a) dVar.f33125d;
                intent3 = dVar.f33124c;
                context3 = dVar.f33123b;
                fVar2 = dVar.f33122a;
                q.b(obj);
                context2 = context3;
                fVar = fVar2;
                intent2 = intent3;
                S9.a.b("processIntent from context: " + context2 + " and intent: " + intent2);
                if (intent2.getExtras() != null) {
                    S9.a.b("processIntent intent extras: " + intent2.getExtras());
                }
                if (!z10) {
                    if (!(context2 instanceof Activity)) {
                        S9.a.c("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null);
                    } else {
                        Intrinsics.c(aVar2);
                        dVar.f33122a = null;
                        dVar.f33123b = null;
                        dVar.f33124c = null;
                        dVar.f33125d = null;
                        dVar.f33126e = null;
                        dVar.f33130i = 4;
                        if (fVar.f33141d.h((Activity) context2, aVar2.f33109a, dVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Unit.f31176a;
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
        aVar = (a) objE;
        if (aVar == null) {
            return Unit.f31176a;
        }
        dVar.f33122a = fVar;
        dVar.f33123b = context;
        dVar.f33124c = intent;
        dVar.f33125d = stringExtra;
        dVar.f33126e = aVar;
        dVar.f33127f = booleanExtra;
        dVar.f33130i = 2;
        if (fVar.c(context, intent, booleanExtra, dVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        context2 = context;
        z10 = booleanExtra;
        str = stringExtra;
        a aVar5 = aVar;
        intent2 = intent;
        aVar2 = aVar5;
        if (str == null) {
            aVar3 = fVar.f33138a;
            dVar.f33122a = fVar;
            dVar.f33123b = context2;
            dVar.f33124c = intent2;
            dVar.f33125d = aVar2;
            dVar.f33126e = null;
            dVar.f33127f = z10;
            dVar.f33130i = 3;
            if (aVar3.a(stringExtra2, z10, dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            intent3 = intent2;
            context3 = context2;
            fVar2 = fVar;
            context2 = context3;
            fVar = fVar2;
            intent2 = intent3;
        }
        S9.a.b("processIntent from context: " + context2 + " and intent: " + intent2);
        if (intent2.getExtras() != null) {
            S9.a.b("processIntent intent extras: " + intent2.getExtras());
        }
        if (!z10) {
            if (!(context2 instanceof Activity)) {
                Intrinsics.c(aVar2);
                dVar.f33122a = null;
                dVar.f33123b = null;
                dVar.f33124c = null;
                dVar.f33125d = null;
                dVar.f33126e = null;
                dVar.f33130i = 4;
                if (fVar.f33141d.h((Activity) context2, aVar2.f33109a, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            S9.a.c("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(Context context, Intent intent, String str, c cVar) {
        e eVar;
        f fVar;
        JSONObject jSONObject;
        JSONArray jSONArrayPut;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f33137g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f33137g = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f33135e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f33137g;
        if (i11 != 0) {
            if (i11 == 1) {
                jSONObject = eVar.f33134d;
                str = eVar.f33133c;
                intent = (Intent) eVar.f33132b;
                fVar = (f) eVar.f33131a;
                try {
                    q.b(obj);
                } catch (JSONException e10) {
                    e = e10;
                    e.printStackTrace();
                    jSONArrayPut = null;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject = (JSONObject) eVar.f33132b;
                jSONArrayPut = (JSONArray) eVar.f33131a;
                q.b(obj);
            }
            Intrinsics.c(jSONArrayPut);
            Intrinsics.c(jSONObject);
            return new a(jSONArrayPut, jSONObject);
        }
        q.b(obj);
        try {
            JSONObject jSONObject2 = new JSONObject(intent.getStringExtra("onesignalData"));
            try {
                if (context instanceof Activity) {
                    eVar.f33131a = this;
                    eVar.f33132b = intent;
                    eVar.f33133c = str;
                    eVar.f33134d = jSONObject2;
                    eVar.f33137g = 1;
                    Object objA = this.f33141d.a((Activity) context, jSONObject2, eVar);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    fVar = this;
                    obj = objA;
                    jSONObject = jSONObject2;
                } else {
                    S9.a.c("NotificationOpenedProcessor processIntent from an non Activity context: " + context, null);
                    fVar = this;
                    jSONObject = jSONObject2;
                }
                jSONObject.put("androidNotificationId", intent.getIntExtra("androidNotificationId", 0));
                intent.putExtra("onesignalData", jSONObject.toString());
                i iVar = i.f16544a;
                JSONObject jSONObject3 = new JSONObject(intent.getStringExtra("onesignalData"));
                iVar.getClass();
                jSONArrayPut = new JSONArray().put(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
            } catch (JSONException e11) {
                e = e11;
                fVar = this;
                jSONObject = jSONObject2;
                e.printStackTrace();
                jSONArrayPut = null;
            }
        } catch (JSONException e12) {
            e = e12;
            fVar = this;
            jSONObject = null;
        }
        if (str != null) {
            Intrinsics.c(jSONArrayPut);
            eVar.f33131a = jSONArrayPut;
            eVar.f33132b = jSONObject;
            eVar.f33133c = null;
            eVar.f33134d = null;
            eVar.f33137g = 2;
            if (fVar.b(jSONArrayPut, str, eVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Intrinsics.c(jSONArrayPut);
        Intrinsics.c(jSONObject);
        return new a(jSONArrayPut, jSONObject);
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        jSONObject.put("androidNotificationId", intent.getIntExtra("androidNotificationId", 0));
        intent.putExtra("onesignalData", jSONObject.toString());
        i iVar2 = i.f16544a;
        JSONObject jSONObject4 = new JSONObject(intent.getStringExtra("onesignalData"));
        iVar2.getClass();
        jSONArrayPut = new JSONArray().put(jSONObject4);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        if (str != null) {
            Intrinsics.c(jSONArrayPut);
            eVar.f33131a = jSONArrayPut;
            eVar.f33132b = jSONObject;
            eVar.f33133c = null;
            eVar.f33134d = null;
            eVar.f33137g = 2;
            if (fVar.b(jSONArrayPut, str, eVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Intrinsics.c(jSONArrayPut);
        Intrinsics.c(jSONObject);
        return new a(jSONArrayPut, jSONObject);
    }
}
