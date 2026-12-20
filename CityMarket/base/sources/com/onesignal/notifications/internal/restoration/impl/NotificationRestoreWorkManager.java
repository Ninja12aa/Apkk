package com.onesignal.notifications.internal.restoration.impl;

import N1.w;
import Ya.e;
import Ya.i;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkerParameters;
import androidx.work.k;
import androidx.work.m;
import androidx.work.n;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.f;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p313tb.b;

/* JADX INFO: compiled from: NotificationRestoreWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager;", "Ltb/b;", "<init>", "()V", "a", "NotificationRestoreWorker", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotificationRestoreWorkManager implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25977a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f25978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f25979c;

    /* JADX INFO: compiled from: NotificationRestoreWorkManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager$NotificationRestoreWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NotificationRestoreWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationRestoreWorker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
            super(context, workerParams);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.work.CoroutineWorker
        @Nullable
        public final Object a(@NotNull c cVar) {
            com.onesignal.notifications.internal.restoration.impl.a aVar;
            Context applicationContext;
            NotificationRestoreWorker notificationRestoreWorker;
            NotificationRestoreWorker notificationRestoreWorker2;
            if (cVar instanceof com.onesignal.notifications.internal.restoration.impl.a) {
                aVar = (com.onesignal.notifications.internal.restoration.impl.a) cVar;
                int i10 = aVar.f25984e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f25984e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new com.onesignal.notifications.internal.restoration.impl.a(this, cVar);
                }
            } else {
                aVar = new com.onesignal.notifications.internal.restoration.impl.a(this, cVar);
            }
            Object objF = aVar.f25982c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f25984e;
            if (i11 != 0) {
                if (i11 == 1) {
                    applicationContext = aVar.f25981b;
                    notificationRestoreWorker = aVar.f25980a;
                    q.b(objF);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    notificationRestoreWorker2 = aVar.f25980a;
                    q.b(objF);
                }
                if (((Boolean) objF).booleanValue()) {
                    k.a.c cVar2 = new k.a.c();
                    Intrinsics.checkNotNullExpressionValue(cVar2, "success(...)");
                    return cVar2;
                }
                if (notificationRestoreWorker2.getRunAttemptCount() + 1 >= 3) {
                    k.a.C0206a c0206a = new k.a.C0206a();
                    Intrinsics.checkNotNullExpressionValue(c0206a, "failure(...)");
                    return c0206a;
                }
                k.a.b bVar = new k.a.b();
                Intrinsics.checkNotNullExpressionValue(bVar, "retry(...)");
                return bVar;
            }
            q.b(objF);
            applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            aVar.f25980a = this;
            aVar.f25981b = applicationContext;
            aVar.f25984e = 1;
            objF = f.f(applicationContext, aVar);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            notificationRestoreWorker = this;
            if (!((Boolean) objF).booleanValue()) {
                S9.a.i("NotificationRestoreWorker skipped due to failed OneSignal init", null);
                k.a.c cVar3 = new k.a.c();
                Intrinsics.checkNotNullExpressionValue(cVar3, "success(...)");
                return cVar3;
            }
            e.f10116a.getClass();
            if (!e.a(applicationContext, null)) {
                S9.a.b("NotificationRestoreWorker failed: Notifications disabled");
                k.a.C0206a c0206a2 = new k.a.C0206a();
                Intrinsics.checkNotNullExpressionValue(c0206a2, "failure(...)");
                return c0206a2;
            }
            f.f16367a.getClass();
            p313tb.a aVar2 = (p313tb.a) f.d().g(p313tb.a.class);
            aVar.f25980a = notificationRestoreWorker;
            aVar.f25981b = null;
            aVar.f25984e = 2;
            objF = aVar2.b(aVar);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            notificationRestoreWorker2 = notificationRestoreWorker;
            if (((Boolean) objF).booleanValue()) {
                k.a.c cVar4 = new k.a.c();
                Intrinsics.checkNotNullExpressionValue(cVar4, "success(...)");
                return cVar4;
            }
            if (notificationRestoreWorker2.getRunAttemptCount() + 1 >= 3) {
                k.a.C0206a c0206a3 = new k.a.C0206a();
                Intrinsics.checkNotNullExpressionValue(c0206a3, "failure(...)");
                return c0206a3;
            }
            k.a.b bVar2 = new k.a.b();
            Intrinsics.checkNotNullExpressionValue(bVar2, "retry(...)");
            return bVar2;
        }
    }

    /* JADX INFO: compiled from: NotificationRestoreWorkManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager$a;", "", "<init>", "()V", "", "DELAYED_RESTORE_SECONDS", "J", "", "MAX_RESTORE_ATTEMPTS", "I", "", "kotlin.jvm.PlatformType", "NOTIFICATION_RESTORE_WORKER_IDENTIFIER", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "restored", "Ljava/util/concurrent/atomic/AtomicBoolean;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static n a(@NotNull Context context, boolean z10) throws Exception {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!NotificationRestoreWorkManager.f25979c.compareAndSet(false, true)) {
                return null;
            }
            try {
                return new w(i.f10121a.a(context), NotificationRestoreWorkManager.f25978b, ExistingWorkPolicy.KEEP, Collections.singletonList(new m.a(NotificationRestoreWorker.class).d(z10 ? 15L : 0L, TimeUnit.SECONDS).a())).a();
            } catch (Exception e10) {
                NotificationRestoreWorkManager.f25979c.set(false);
                throw e10;
            } catch (LinkageError e11) {
                NotificationRestoreWorkManager.f25979c.set(false);
                throw e11;
            }
        }
    }

    static {
        String canonicalName = NotificationRestoreWorker.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = NotificationRestoreWorker.class.getName();
        }
        f25978b = canonicalName;
        f25979c = new AtomicBoolean(false);
    }

    @Override // p313tb.b
    public final void a(@NotNull Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        f25977a.getClass();
        a.a(context, false);
    }
}
