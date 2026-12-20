package p137ia;

import M9.a;
import Ya.d;
import android.app.Activity;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p027bb.b;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: InAppMessagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lia/c;", "LM9/a;", "Lfb/a;", "Lba/a;", "_iamDisplayer", "Ln9/e;", "_applicationService", "Lbb/b;", "_notificationDisplayer", "LKa/a;", "_notificationActivityOpener", "Lfb/b;", "_notificationLifeCycle", "Lna/a;", "_state", "LN9/a;", "_time", "<init>", "(Lba/a;Ln9/e;Lbb/b;LKa/a;Lfb/b;Lna/a;LN9/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements a, p090fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p026ba.a f28851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f28852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f28853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Ka.a f28854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p090fb.b f28855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p216na.a f28856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final N9.a f28857g;

    public c(@NotNull p026ba.a _iamDisplayer, @NotNull e _applicationService, @NotNull b _notificationDisplayer, @NotNull Ka.a _notificationActivityOpener, @NotNull p090fb.b _notificationLifeCycle, @NotNull p216na.a _state, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_iamDisplayer, "_iamDisplayer");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationDisplayer, "_notificationDisplayer");
        Intrinsics.checkNotNullParameter(_notificationActivityOpener, "_notificationActivityOpener");
        Intrinsics.checkNotNullParameter(_notificationLifeCycle, "_notificationLifeCycle");
        Intrinsics.checkNotNullParameter(_state, "_state");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f28851a = _iamDisplayer;
        this.f28852b = _applicationService;
        this.f28853c = _notificationDisplayer;
        this.f28854d = _notificationActivityOpener;
        this.f28855e = _notificationLifeCycle;
        this.f28856f = _state;
        this.f28857g = _time;
    }

    public static String c(JSONObject jsonObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            Ya.e.f10116a.getClass();
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            JSONObject jSONObject = new JSONObject(jsonObject.optString("custom"));
            if (jSONObject.has("a") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("a")) != null && jSONObjectOptJSONObject.has("os_in_app_message_preview_id")) {
                return jSONObjectOptJSONObject.optString("os_in_app_message_preview_id");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p090fb.a
    @Nullable
    public final Object a(@NotNull Activity activity, @NotNull JSONObject jSONObject, @NotNull p077ed.c cVar) {
        a aVar;
        String strC;
        c cVar2;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f28846e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f28846e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objC = aVar.f28844c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f28846e;
        if (i11 != 0) {
            if (i11 == 1) {
                String str = aVar.f28843b;
                c cVar3 = aVar.f28842a;
                q.b(objC);
                strC = str;
                cVar2 = cVar3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar2 = aVar.f28842a;
                q.b(objC);
            }
            if (!((Boolean) objC).booleanValue()) {
                cVar2.f28856f.f33678b = null;
            }
            return Boolean.FALSE;
        }
        q.b(objC);
        strC = c(jSONObject);
        if (strC == null) {
            return Boolean.TRUE;
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        aVar.f28842a = this;
        aVar.f28843b = strC;
        aVar.f28846e = 1;
        if (this.f28854d.d(activity, jSONArrayPut, aVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        cVar2 = this;
        cVar2.f28856f.f33678b = strC;
        aVar.f28842a = cVar2;
        aVar.f28843b = null;
        aVar.f28846e = 2;
        objC = cVar2.f28851a.c(strC, aVar);
        if (objC == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (!((Boolean) objC).booleanValue()) {
            cVar2.f28856f.f33678b = null;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p090fb.a
    @Nullable
    public final Object b(@NotNull JSONObject jSONObject, @NotNull p077ed.c cVar) {
        b bVar;
        c cVar2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f28850d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f28850d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objC = bVar.f28848b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f28850d;
        if (i11 == 0) {
            q.b(objC);
            String strC = c(jSONObject);
            if (strC == null) {
                return Boolean.TRUE;
            }
            if (this.f28852b.a()) {
                this.f28856f.f33678b = strC;
                bVar.f28847a = this;
                bVar.f28850d = 1;
                objC = this.f28851a.c(strC, bVar);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                cVar2 = this;
                if (!((Boolean) objC).booleanValue()) {
                    cVar2.f28856f.f33678b = null;
                }
            } else {
                d dVar = new d(jSONObject, this.f28857g);
                bVar.f28850d = 2;
                if (this.f28853c.a(dVar, bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i11 == 1) {
            cVar2 = bVar.f28847a;
            q.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                cVar2.f28856f.f33678b = null;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objC);
        }
        return Boolean.FALSE;
    }

    @Override // M9.a
    public final void l() {
        this.f28855e.l(this);
    }
}
