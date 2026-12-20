package com.onesignal.notifications.internal.ingress;

import N1.w;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.ExistingWorkPolicy;
import androidx.work.m;
import androidx.work.n;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import com.onesignal.notifications.receivers.NotificationDismissReceiver;
import java.util.Collections;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.V0;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/i;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f25954a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f25955b = 5000;

    private i() {
    }

    @Nullable
    public static n a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m mVarA = new m.a(NotificationIngressDrainWorker.class).a();
        Ya.i iVar = Ya.i.f10121a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new w(iVar.a(applicationContext), "OneSignalNotificationIngressDrain", ExistingWorkPolicy.APPEND_OR_REPLACE, Collections.singletonList(mVarA)).a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull Context context, @NotNull p077ed.c cVar) throws Exception {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f25937c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f25937c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objC = dVar.f25935a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f25937c;
        try {
            if (i11 == 0) {
                q.b(objC);
                NotificationRestoreWorkManager.f25977a.getClass();
                n nVarA = NotificationRestoreWorkManager.a.a(context, true);
                if (nVarA == null) {
                    return Unit.f31176a;
                }
                long j10 = f25955b;
                e eVar = new e(nVarA, null);
                dVar.f25937c = 1;
                objC = V0.c(j10, eVar, dVar);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objC);
            }
            boolean z10 = objC != null;
            if (!z10) {
                NotificationRestoreWorkManager.f25977a.getClass();
                NotificationRestoreWorkManager.f25979c.set(false);
            }
            if (z10) {
                return Unit.f31176a;
            }
            throw new IllegalStateException(android.support.v4.media.session.c.l(new StringBuilder("Notification restore enqueue not confirmed within "), f25955b, "ms").toString());
        } catch (Throwable th) {
            NotificationRestoreWorkManager.f25977a.getClass();
            NotificationRestoreWorkManager.f25979c.set(false);
            throw th;
        }
    }

    @Nullable
    public final Object c(@NotNull Context context, @NotNull Intent intent, @NotNull NotificationDismissReceiver.a aVar) throws JSONException {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        int i10 = extras.getInt("androidNotificationId", 0);
        String string = extras.getString("summary");
        if (string == null) {
            string = "";
        }
        a.f25926a.getClass();
        String strB = a.b(extras);
        c.f25933a.a(context).b(new b("dismiss:" + i10 + ':' + string + ':' + strB.hashCode(), IngressKind.DISMISS, intent.getAction(), strB, System.currentTimeMillis(), 0, 32, null));
        Object objE = e(context, aVar);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Nullable
    public final Object d(@NotNull Context context, @NotNull Intent intent, @NotNull Bundle bundle, @NotNull p077ed.c cVar) throws JSONException {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f25945c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f25945c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj = fVar.f25943a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f25945c;
        if (i11 == 0) {
            q.b(obj);
            Ya.c cVar2 = Ya.c.f10110a;
            a.f25926a.getClass();
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            cVar2.getClass();
            String strA = Ya.c.a(jSONObject);
            if (strA == null) {
                return Boolean.FALSE;
            }
            String strConcat = "fcm:".concat(strA);
            IngressKind ingressKind = IngressKind.FCM;
            String action = intent.getAction();
            a.f25926a.getClass();
            c.f25933a.a(context).b(new b(strConcat, ingressKind, action, a.b(bundle), System.currentTimeMillis(), 0, 32, null));
            fVar.f25945c = 1;
            if (e(context, fVar) == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, p077ed.c cVar) {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f25948c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f25948c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objC = gVar.f25946a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f25948c;
        if (i11 == 0) {
            q.b(objC);
            n nVarA = a(context);
            if (nVarA == null) {
                return Unit.f31176a;
            }
            long j10 = f25955b;
            h hVar = new h(nVarA, null);
            gVar.f25948c = 1;
            objC = V0.c(j10, hVar, gVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objC);
        }
        if (objC == null) {
            S9.a.i("Notification ingress drain enqueue not confirmed within " + f25955b + "ms", null);
        }
        return Unit.f31176a;
    }
}
