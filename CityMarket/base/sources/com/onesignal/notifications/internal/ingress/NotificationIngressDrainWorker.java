package com.onesignal.notifications.internal.ingress;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.medallia.digital.mobilesdk.C2527f4;
import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/NotificationIngressDrainWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotificationIngressDrainWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f25924i = 0;

    /* JADX INFO: compiled from: NotificationIngress.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/NotificationIngressDrainWorker$a;", "", "<init>", "()V", "", "MAX_INIT_ATTEMPTS", "I", "", "MAX_RECORD_AGE_MS", "J", "MAX_RECORD_ATTEMPTS", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: NotificationIngress.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25925a;

        static {
            int[] iArr = new int[IngressKind.values().length];
            try {
                iArr[IngressKind.FCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IngressKind.DISMISS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25925a = iArr;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIngressDrainWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
    }

    /* JADX WARN: Code duplicated, block: B:57:0x013e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0153 -> B:60:0x0156). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.work.CoroutineWorker
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull p077ed.c r24) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker.a(ed.c):java.lang.Object");
    }

    public final Object b(com.onesignal.notifications.internal.ingress.b bVar, l lVar) {
        Intent intent = new Intent(bVar.f25929c);
        com.onesignal.notifications.internal.ingress.a.f25926a.getClass();
        Intent intentPutExtras = intent.putExtras(com.onesignal.notifications.internal.ingress.a.a(bVar.f25930d));
        Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
        p025b9.f.f16367a.getClass();
        p170kb.a aVar = (p170kb.a) p025b9.f.d().g(p170kb.a.class);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Object objA = aVar.a(applicationContext, intentPutExtras, lVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
    }

    public final void c(com.onesignal.notifications.internal.ingress.b bVar) throws JSONException {
        com.onesignal.notifications.internal.ingress.a aVar = com.onesignal.notifications.internal.ingress.a.f25926a;
        String str = bVar.f25930d;
        aVar.getClass();
        Bundle bundleA = com.onesignal.notifications.internal.ingress.a.a(str);
        p025b9.f.f16367a.getClass();
        Ua.a aVar2 = (Ua.a) p025b9.f.d().g(Ua.a.class);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aVar2.a(applicationContext, bundleA);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00c2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00e2, please report this as an issue */
    public final Object f(c cVar, com.onesignal.notifications.internal.ingress.b bVar, p077ed.c cVar2) {
        l lVar;
        NotificationIngressDrainWorker notificationIngressDrainWorker;
        int i10;
        String id2;
        if (cVar2 instanceof l) {
            lVar = (l) cVar2;
            int i11 = lVar.f25969f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lVar.f25969f = i11 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar2);
            }
        } else {
            lVar = new l(this, cVar2);
        }
        Object obj = lVar.f25967d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = lVar.f25969f;
        boolean z10 = false;
        try {
            if (i12 == 0) {
                q.b(obj);
                IngressKind ingressKind = bVar.f25928b;
                String str = bVar.f25927a;
                if (ingressKind == null) {
                    S9.a.i("Dropping notification ingress " + str + " with unknown kind", null);
                    cVar.a(str);
                } else if (System.currentTimeMillis() - bVar.f25931e >= C2527f4.b.f24738d) {
                    S9.a.i("Dropping expired notification ingress " + str, null);
                    cVar.a(str);
                } else {
                    try {
                        IngressKind ingressKind2 = bVar.f25928b;
                        int i13 = ingressKind2 == null ? -1 : b.f25925a[ingressKind2.ordinal()];
                        if (i13 == 1) {
                            c(bVar);
                        } else if (i13 == 2) {
                            lVar.f25964a = this;
                            lVar.f25965b = cVar;
                            lVar.f25966c = bVar;
                            lVar.f25969f = 1;
                            if (b(bVar, lVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        notificationIngressDrainWorker = this;
                    } catch (Exception e10) {
                        e = e10;
                        notificationIngressDrainWorker = this;
                        notificationIngressDrainWorker.getClass();
                        i10 = bVar.f25932f + 1;
                        id2 = bVar.f25927a;
                        if (i10 >= 3) {
                            S9.a.c("Dropping notification ingress " + id2 + " after " + i10 + " attempts", e);
                            cVar.a(id2);
                        } else {
                            S9.a.i("Notification ingress " + id2 + " failed attempt " + i10, e);
                            cVar.getClass();
                            Intrinsics.checkNotNullParameter(id2, "id");
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("attempt_count", Integer.valueOf(i10));
                            cVar.getWritableDatabase().update("notification_ingress", contentValues, "id = ?", new String[]{id2});
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = lVar.f25966c;
            cVar = lVar.f25965b;
            notificationIngressDrainWorker = lVar.f25964a;
            try {
                q.b(obj);
            } catch (Exception e11) {
                e = e11;
                notificationIngressDrainWorker.getClass();
                i10 = bVar.f25932f + 1;
                id2 = bVar.f25927a;
                if (i10 >= 3) {
                    S9.a.c("Dropping notification ingress " + id2 + " after " + i10 + " attempts", e);
                    cVar.a(id2);
                } else {
                    S9.a.i("Notification ingress " + id2 + " failed attempt " + i10, e);
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(id2, "id");
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("attempt_count", Integer.valueOf(i10));
                    cVar.getWritableDatabase().update("notification_ingress", contentValues2, "id = ?", new String[]{id2});
                    z10 = true;
                }
            }
            cVar.a(bVar.f25927a);
            return Boolean.valueOf(z10);
        } catch (CancellationException e12) {
            throw e12;
        }
    }
}
