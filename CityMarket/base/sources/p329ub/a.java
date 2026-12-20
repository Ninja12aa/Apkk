package p329ub;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.onesignal.notifications.internal.common.NotificationRestoreReason;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p059db.b;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.P;

/* JADX INFO: compiled from: NotificationRestoreProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lub/a;", "Ltb/a;", "Ln9/e;", "_applicationService", "Ldb/b;", "_workManager", "LZa/b;", "_dataController", "LPa/a;", "_badgeCountUpdater", "<init>", "(Ln9/e;Ldb/b;LZa/b;LPa/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p313tb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f36559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f36560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Za.b f36561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Pa.a f36562d;

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationRestoreProcessor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lub/a$a;", "", "<init>", "()V", "", "DEFAULT_TTL_IF_NOT_IN_PAYLOAD", "I", "DELAY_BETWEEN_NOTIFICATION_RESTORES_MS", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0475a {
        private C0475a() {
        }

        public /* synthetic */ C0475a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0475a(null);
    }

    public a(@NotNull e _applicationService, @NotNull b _workManager, @NotNull Za.b _dataController, @NotNull Pa.a _badgeCountUpdater) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_workManager, "_workManager");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_badgeCountUpdater, "_badgeCountUpdater");
        this.f36559a = _applicationService;
        this.f36560b = _workManager;
        this.f36561c = _dataController;
        this.f36562d = _badgeCountUpdater;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // p313tb.a
    @Nullable
    public final Object a(@NotNull Za.b.a aVar, @NotNull NotificationRestoreReason notificationRestoreReason, int i10, @NotNull c cVar) {
        c cVar2;
        int i11;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i12 = cVar2.f36572d;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                cVar2.f36572d = i12 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f36570b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = cVar2.f36572d;
        if (i13 == 0) {
            q.b(obj);
            try {
                this.f36560b.a(this.f36559a.f(), aVar.f10308b, aVar.f10307a, new JSONObject(aVar.f10309c), aVar.f10310d, notificationRestoreReason);
                i11 = 1;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                S9.a.i("Failed to enqueue restore for notification " + aVar.f10308b, e11);
                i11 = 0;
            }
            if (i10 > 0) {
                cVar2.f36569a = i11;
                cVar2.f36572d = 1;
                if (P.a(i10, cVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = cVar2.f36569a;
            q.b(obj);
        }
        return Boolean.valueOf(i11 != 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006f A[Catch: all -> 0x0031, CancellationException -> 0x0034, TryCatch #2 {CancellationException -> 0x0034, all -> 0x0031, blocks: (B:13:0x002d, B:36:0x0088, B:31:0x0069, B:33:0x006f, B:41:0x0095, B:22:0x0041, B:29:0x0060, B:25:0x004e), top: B:47:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:36:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p313tb.a
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull p077ed.c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof p329ub.b
            if (r0 == 0) goto L13
            r0 = r11
            ub.b r0 = (p329ub.b) r0
            int r1 = r0.f36568f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36568f = r1
            goto L18
        L13:
            ub.b r0 = new ub.b
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f36566d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f36568f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            int r2 = r0.f36565c
            java.util.Iterator r6 = r0.f36564b
            ub.a r7 = r0.f36563a
            kotlin.q.b(r11)     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            goto L88
        L31:
            r11 = move-exception
            goto L9c
        L34:
            r11 = move-exception
            goto La6
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3f:
            ub.a r2 = r0.f36563a
            kotlin.q.b(r11)     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            goto L60
        L45:
            kotlin.q.b(r11)
            r11 = 0
            java.lang.String r2 = "Restoring notifications"
            S9.a.d(r2, r11)
            java.util.ArrayList r11 = r10.c()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            Za.b r2 = r10.f36561c     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36563a = r10     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36568f = r5     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            java.lang.Object r11 = r2.d(r11, r0)     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            if (r11 != r1) goto L5f
            return r1
        L5f:
            r2 = r10
        L60:
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r6 = r11
            r7 = r2
        L68:
            r2 = r5
        L69:
            boolean r11 = r6.hasNext()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            if (r11 == 0) goto L95
            java.lang.Object r11 = r6.next()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            Za.b$a r11 = (Za.b.a) r11     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            com.onesignal.notifications.internal.common.NotificationRestoreReason r8 = com.onesignal.notifications.internal.common.NotificationRestoreReason.SHADE_RESTORE     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36563a = r7     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36564b = r6     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36565c = r2     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r0.f36568f = r4     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r9 = 200(0xc8, float:2.8E-43)
            java.lang.Object r11 = r7.a(r11, r8, r9, r0)     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            if (r11 != r1) goto L88
            return r1
        L88:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            if (r11 == 0) goto L93
            if (r2 == 0) goto L93
            goto L68
        L93:
            r2 = r3
            goto L69
        L95:
            Pa.a r11 = r7.f36562d     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r11.b()     // Catch: java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L34
            r3 = r2
            goto La1
        L9c:
            java.lang.String r0 = "Error restoring notification records! "
            S9.a.i(r0, r11)
        La1:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r3)
            return r11
        La6:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p329ub.a.b(ed.c):java.lang.Object");
    }

    public final ArrayList c() {
        Ya.e eVar = Ya.e.f10116a;
        Context contextF = this.f36559a.f();
        eVar.getClass();
        StatusBarNotification[] statusBarNotificationArrC = Ya.e.c(contextF);
        if (statusBarNotificationArrC.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrC) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        return arrayList;
    }
}
