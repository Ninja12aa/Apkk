package com.onesignal.notifications.internal.generation.impl;

import N1.o;
import N1.w;
import Ya.i;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.k;
import androidx.work.m;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.internal.common.NotificationRestoreReason;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p025b9.f;
import p059db.b;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationGenerationWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;", "Ldb/b;", "<init>", "()V", "a", "NotificationGenerationWorker", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotificationGenerationWorkManager implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25918a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, Boolean> f25919b = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: NotificationGenerationWorkManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NotificationGenerationWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationGenerationWorker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
            super(context, workerParams);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        @Override // androidx.work.CoroutineWorker
        @Nullable
        public final Object a(@NotNull c cVar) throws Throwable {
            com.onesignal.notifications.internal.generation.impl.a aVar;
            NotificationGenerationWorker notificationGenerationWorker;
            String str;
            Object c0206a;
            String str2 = "NotificationWorker running doWork with data: ";
            if (cVar instanceof com.onesignal.notifications.internal.generation.impl.a) {
                aVar = (com.onesignal.notifications.internal.generation.impl.a) cVar;
                int i10 = aVar.f25923d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f25923d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new com.onesignal.notifications.internal.generation.impl.a(this, cVar);
                }
            } else {
                aVar = new com.onesignal.notifications.internal.generation.impl.a(this, cVar);
            }
            com.onesignal.notifications.internal.generation.impl.a aVar2 = aVar;
            Object objF = aVar2.f25921b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar2.f25923d;
            try {
                if (i11 == 0) {
                    q.b(objF);
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    aVar2.f25920a = this;
                    aVar2.f25923d = 1;
                    objF = f.f(applicationContext, aVar2);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    notificationGenerationWorker = this;
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) aVar2.f25920a;
                        try {
                            q.b(objF);
                            c0206a = new k.a.c();
                        } catch (JSONException e10) {
                            e = e10;
                            S9.a.c("Error occurred doing work for job with id: " + str, e);
                            c0206a = new k.a.C0206a();
                        }
                        a aVar3 = NotificationGenerationWorkManager.f25918a;
                        Intrinsics.c(str);
                        aVar3.getClass();
                        a.b(str);
                        return c0206a;
                    }
                    notificationGenerationWorker = (NotificationGenerationWorker) aVar2.f25920a;
                    q.b(objF);
                }
                if (!((Boolean) objF).booleanValue()) {
                    S9.a.i("NotificationWorker skipped due to failed OneSignal initialization", null);
                    k.a.c cVar2 = new k.a.c();
                    Intrinsics.checkNotNullExpressionValue(cVar2, "success(...)");
                    return cVar2;
                }
                f.f16367a.getClass();
                p059db.a aVar4 = (p059db.a) f.d().g(p059db.a.class);
                d inputData = notificationGenerationWorker.getInputData();
                Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                String strB = inputData.b("os_notif_id");
                if (strB == null) {
                    k.a.C0206a c0206a2 = new k.a.C0206a();
                    Intrinsics.checkNotNullExpressionValue(c0206a2, "failure(...)");
                    return c0206a2;
                }
                try {
                    S9.a.b("NotificationWorker running doWork with data: " + inputData);
                    HashMap map = inputData.f16081a;
                    Object obj = map.get("android_notif_id");
                    int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                    JSONObject jSONObject = new JSONObject(inputData.b("json_payload"));
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    Object obj2 = map.get(Constants.TIMESTAMP);
                    if (obj2 instanceof Long) {
                        jCurrentTimeMillis = ((Long) obj2).longValue();
                    }
                    Context applicationContext2 = notificationGenerationWorker.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    NotificationGenerationWorkManager.f25918a.getClass();
                    NotificationRestoreReason notificationRestoreReasonA = a.a(inputData);
                    aVar2.f25920a = strB;
                    aVar2.f25923d = 2;
                    if (aVar4.a(applicationContext2, iIntValue, jSONObject, notificationRestoreReasonA, jCurrentTimeMillis, aVar2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str = strB;
                    c0206a = new k.a.c();
                    a aVar5 = NotificationGenerationWorkManager.f25918a;
                    Intrinsics.c(str);
                    aVar5.getClass();
                    a.b(str);
                    return c0206a;
                } catch (JSONException e11) {
                    e = e11;
                    str = strB;
                    S9.a.c("Error occurred doing work for job with id: " + str, e);
                    c0206a = new k.a.C0206a();
                } catch (Throwable th) {
                    th = th;
                    str2 = strB;
                    a aVar6 = NotificationGenerationWorkManager.f25918a;
                    Intrinsics.c(str2);
                    aVar6.getClass();
                    a.b(str2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: compiled from: NotificationGenerationWorkManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;", "", "<init>", "()V", "", "ANDROID_NOTIF_ID_WORKER_DATA_PARAM", "Ljava/lang/String;", "", "ENQUEUE_TIMEOUT_MS", "J", "JSON_PAYLOAD_WORKER_DATA_PARAM", "LEGACY_IS_RESTORING_WORKER_DATA_PARAM", "OS_ID_DATA_PARAM", "RESTORE_REASON_WORKER_DATA_PARAM", "TIMESTAMP_WORKER_DATA_PARAM", "Ljava/util/concurrent/ConcurrentHashMap;", "", "notificationIds", "Ljava/util/concurrent/ConcurrentHashMap;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static NotificationRestoreReason a(@NotNull d inputData) {
            NotificationRestoreReason notificationRestoreReason;
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            String strB = inputData.b("restore_reason");
            int i10 = 0;
            if (strB == null) {
                Object obj = inputData.f16081a.get("is_restoring");
                if (obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false) {
                    return NotificationRestoreReason.SHADE_RESTORE;
                }
                return null;
            }
            NotificationRestoreReason[] notificationRestoreReasonArrValues = NotificationRestoreReason.values();
            int length = notificationRestoreReasonArrValues.length;
            while (true) {
                if (i10 >= length) {
                    notificationRestoreReason = null;
                    break;
                }
                notificationRestoreReason = notificationRestoreReasonArrValues[i10];
                if (Intrinsics.a(notificationRestoreReason.name(), strB)) {
                    break;
                }
                i10++;
            }
            if (notificationRestoreReason == null) {
                S9.a.i("Unknown restore_reason \"" + strB + "\", treating it as SHADE_RESTORE", null);
            }
            return notificationRestoreReason == null ? NotificationRestoreReason.SHADE_RESTORE : notificationRestoreReason;
        }

        public static void b(@NotNull String osNotificationId) {
            Intrinsics.checkNotNullParameter(osNotificationId, "osNotificationId");
            AndroidUtils.f25600a.getClass();
            if (TextUtils.isEmpty(osNotificationId)) {
                return;
            }
            NotificationGenerationWorkManager.f25919b.remove(osNotificationId);
        }
    }

    @Override // p059db.b
    public final boolean a(@NotNull Context context, @NotNull String osNotificationId, int i10, @Nullable JSONObject jSONObject, long j10, @Nullable NotificationRestoreReason notificationRestoreReason) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(osNotificationId, "osNotificationId");
        Ya.c.f10110a.getClass();
        String osNotificationId2 = Ya.c.a(jSONObject);
        if (osNotificationId2 == null) {
            S9.a.b("Notification beginEnqueueingWork with id null");
            return false;
        }
        f25918a.getClass();
        Intrinsics.checkNotNullParameter(osNotificationId2, "osNotificationId");
        AndroidUtils.f25600a.getClass();
        if (!TextUtils.isEmpty(osNotificationId2)) {
            ConcurrentHashMap<String, Boolean> concurrentHashMap = f25919b;
            if (concurrentHashMap.contains(osNotificationId2)) {
                S9.a.b("OSNotificationWorkManager notification with notificationId: " + osNotificationId2 + " already queued");
                S9.a.b("Notification beginEnqueueingWork with id duplicated");
                return true;
            }
            concurrentHashMap.put(osNotificationId2, Boolean.TRUE);
        }
        try {
            d.a aVar = new d.a();
            aVar.c("os_notif_id", osNotificationId2);
            aVar.f16082a.put("android_notif_id", Integer.valueOf(i10));
            aVar.c("json_payload", String.valueOf(jSONObject));
            aVar.f16082a.put(Constants.TIMESTAMP, Long.valueOf(j10));
            aVar.c("restore_reason", notificationRestoreReason != null ? notificationRestoreReason.name() : null);
            d inputData = aVar.a();
            Intrinsics.checkNotNullExpressionValue(inputData, "build(...)");
            m.a aVar2 = new m.a(NotificationGenerationWorker.class);
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            aVar2.f16176c.f8453e = inputData;
            m mVarA = aVar2.a();
            S9.a.b("NotificationWorkManager enqueueing notification work with notificationId: " + osNotificationId + " and jsonPayload: " + jSONObject);
            ((o) new w(i.f10121a.a(context), osNotificationId, ExistingWorkPolicy.KEEP, Collections.singletonList(mVarA)).a()).f4937d.get(10000L, TimeUnit.MILLISECONDS);
            return true;
        } catch (Exception e10) {
            a.b(osNotificationId2);
            throw e10;
        } catch (LinkageError e11) {
            a.b(osNotificationId2);
            throw e11;
        }
    }
}
