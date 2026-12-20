package com.onesignal.notifications.internal.receivereceipt.impl;

import N1.w;
import Ya.i;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.k;
import androidx.work.m;
import com.onesignal.common.AndroidUtils;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.f;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p249pb.b;

/* JADX INFO: compiled from: ReceiveReceiptWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager;", "Lpb/b;", "Ln9/e;", "_applicationService", "Lt9/b;", "_configModelStore", "LYb/b;", "_subscriptionManager", "<init>", "(Ln9/e;Lt9/b;LYb/b;)V", "a", "ReceiveReceiptWorker", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReceiveReceiptWorkManager implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f25970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f25971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Yb.b f25972c;

    /* JADX INFO: compiled from: ReceiveReceiptWorkManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager$ReceiveReceiptWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ReceiveReceiptWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveReceiptWorker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
            super(context, workerParams);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.work.CoroutineWorker
        @Nullable
        public final Object a(@NotNull c cVar) {
            com.onesignal.notifications.internal.receivereceipt.impl.a aVar;
            ReceiveReceiptWorker receiveReceiptWorker;
            if (cVar instanceof com.onesignal.notifications.internal.receivereceipt.impl.a) {
                aVar = (com.onesignal.notifications.internal.receivereceipt.impl.a) cVar;
                int i10 = aVar.f25976d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f25976d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new com.onesignal.notifications.internal.receivereceipt.impl.a(this, cVar);
                }
            } else {
                aVar = new com.onesignal.notifications.internal.receivereceipt.impl.a(this, cVar);
            }
            Object objF = aVar.f25974b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f25976d;
            if (i11 != 0) {
                if (i11 == 1) {
                    receiveReceiptWorker = aVar.f25973a;
                    q.b(objF);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(objF);
                }
                k.a.c cVar2 = new k.a.c();
                Intrinsics.checkNotNullExpressionValue(cVar2, "success(...)");
                return cVar2;
            }
            q.b(objF);
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            aVar.f25973a = this;
            aVar.f25976d = 1;
            objF = f.f(applicationContext, aVar);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            receiveReceiptWorker = this;
            if (!((Boolean) objF).booleanValue()) {
                S9.a.i("ReceiveReceiptWorker skipped due to failed OneSignal initialization", null);
                k.a.c cVar3 = new k.a.c();
                Intrinsics.checkNotNullExpressionValue(cVar3, "success(...)");
                return cVar3;
            }
            String strB = receiveReceiptWorker.getInputData().b("os_notification_id");
            if (strB == null) {
                k.a.C0206a c0206a = new k.a.C0206a();
                Intrinsics.checkNotNullExpressionValue(c0206a, "failure(...)");
                return c0206a;
            }
            String strB2 = receiveReceiptWorker.getInputData().b("os_app_id");
            if (strB2 == null) {
                k.a.C0206a c0206a2 = new k.a.C0206a();
                Intrinsics.checkNotNullExpressionValue(c0206a2, "failure(...)");
                return c0206a2;
            }
            String strB3 = receiveReceiptWorker.getInputData().b("os_subscription_id");
            if (strB3 == null) {
                k.a.C0206a c0206a3 = new k.a.C0206a();
                Intrinsics.checkNotNullExpressionValue(c0206a3, "failure(...)");
                return c0206a3;
            }
            f.f16367a.getClass();
            p249pb.a aVar2 = (p249pb.a) f.d().g(p249pb.a.class);
            aVar.f25973a = null;
            aVar.f25976d = 2;
            if (aVar2.a(strB2, strB3, strB, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            k.a.c cVar4 = new k.a.c();
            Intrinsics.checkNotNullExpressionValue(cVar4, "success(...)");
            return cVar4;
        }
    }

    /* JADX INFO: compiled from: ReceiveReceiptWorkManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager$a;", "", "<init>", "()V", "", "OS_APP_ID", "Ljava/lang/String;", "OS_NOTIFICATION_ID", "OS_SUBSCRIPTION_ID", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public ReceiveReceiptWorkManager(@NotNull e _applicationService, @NotNull p311t9.b _configModelStore, @NotNull Yb.b _subscriptionManager) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        this.f25970a = _applicationService;
        this.f25971b = _configModelStore;
        this.f25972c = _subscriptionManager;
    }

    @Override // p249pb.b
    public final void a(@NotNull String notificationId) throws Throwable {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        p311t9.b bVar = this.f25971b;
        if (!bVar.f().getReceiveReceiptEnabled()) {
            S9.a.b("sendReceiveReceipt disabled");
            return;
        }
        String appId = bVar.f().getAppId();
        String id2 = this.f25972c.E().a().getId();
        if (id2.length() == 0 || appId.length() == 0) {
            S9.a.b("ReceiveReceiptWorkManager: No push subscription or appId!");
        }
        AndroidUtils.f25600a.getClass();
        int iNextInt = new Random().nextInt(26);
        d.a aVar = new d.a();
        aVar.c("os_notification_id", notificationId);
        aVar.c("os_app_id", appId);
        aVar.c("os_subscription_id", id2);
        d inputData = aVar.a();
        Intrinsics.checkNotNullExpressionValue(inputData, "build(...)");
        androidx.work.c.a aVar2 = new androidx.work.c.a();
        NetworkType networkType = NetworkType.CONNECTED;
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        aVar2.f16071c = networkType;
        androidx.work.c constraints = new androidx.work.c(aVar2.f16071c, aVar2.f16069a, aVar2.f16070b, aVar2.f16072d, aVar2.f16073e, aVar2.f16074f, aVar2.f16075g, CollectionsKt.l0(aVar2.f16076h));
        m.a aVar3 = new m.a(ReceiveReceiptWorker.class);
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        aVar3.f16176c.f8458j = constraints;
        m.a aVarD = aVar3.d(iNextInt, TimeUnit.SECONDS);
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        aVarD.f16176c.f8453e = inputData;
        m mVarA = aVarD.a();
        S9.a.b("OSReceiveReceiptController enqueueing send receive receipt work with notificationId: " + notificationId + " and delay: " + iNextInt + " seconds");
        new w(i.f10121a.a(this.f25970a.f()), notificationId.concat("_receive_receipt"), ExistingWorkPolicy.KEEP, Collections.singletonList(mVarA)).a();
    }
}
