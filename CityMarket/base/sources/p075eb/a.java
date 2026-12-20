package p075eb;

import Ka.f;
import Ka.g;
import Ya.d;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.internal.common.NotificationRestoreReason;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p027bb.b;
import p041c9.h;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.P;
import p316te.S0;
import p316te.V0;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Leb/a;", "Ldb/a;", "Ln9/e;", "_applicationService", "Lbb/b;", "_notificationDisplayer", "Lt9/b;", "_configModelStore", "LZa/b;", "_dataController", "Lvb/a;", "_notificationSummaryManager", "Lfb/b;", "_lifecycleService", "LN9/a;", "_time", "<init>", "(Ln9/e;Lbb/b;Lt9/b;LZa/b;Lvb/a;Lfb/b;LN9/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p059db.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f26848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f26849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f26850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Za.b f26851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p345vb.a f26852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p090fb.b f26853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final N9.a f26854g;

    /* JADX INFO: renamed from: eb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    public /* synthetic */ class C0320a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26855a;

        static {
            int[] iArr = new int[NotificationRestoreReason.values().length];
            try {
                iArr[NotificationRestoreReason.SHADE_RESTORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationRestoreReason.GROUP_REGROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26855a = iArr;
        }
    }

    public a(@NotNull e _applicationService, @NotNull b _notificationDisplayer, @NotNull p311t9.b _configModelStore, @NotNull Za.b _dataController, @NotNull p345vb.a _notificationSummaryManager, @NotNull p090fb.b _lifecycleService, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationDisplayer, "_notificationDisplayer");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationSummaryManager, "_notificationSummaryManager");
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f26848a = _applicationService;
        this.f26849b = _notificationDisplayer;
        this.f26850c = _configModelStore;
        this.f26851d = _dataController;
        this.f26852e = _notificationSummaryManager;
        this.f26853f = _lifecycleService;
        this.f26854g = _time;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:115:0x0309 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x030a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0314  */
    /* JADX WARN: Code duplicated, block: B:120:0x0317  */
    /* JADX WARN: Code duplicated, block: B:122:0x031a  */
    /* JADX WARN: Code duplicated, block: B:125:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0322  */
    /* JADX WARN: Code duplicated, block: B:130:0x033a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x033d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0353 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0357  */
    /* JADX WARN: Code duplicated, block: B:139:0x035a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x012f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0139  */
    /* JADX WARN: Code duplicated, block: B:48:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:52:0x0169  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x0182  */
    /* JADX WARN: Code duplicated, block: B:59:0x0184  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x022e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x022f  */
    /* JADX WARN: Code duplicated, block: B:83:0x023b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0241  */
    /* JADX WARN: Code duplicated, block: B:87:0x0249  */
    /* JADX WARN: Code duplicated, block: B:88:0x024f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0253  */
    /* JADX WARN: Code duplicated, block: B:92:0x025c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0295 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0296  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v36 */
    @Override // p059db.a
    @Nullable
    public final Object a(@NotNull Context context, int i10, @NotNull JSONObject jSONObject, @Nullable NotificationRestoreReason notificationRestoreReason, long j10, @NotNull c cVar) {
        f fVar;
        NotificationRestoreReason notificationRestoreReason2;
        a aVar;
        JSONObject jSONObject2;
        int i11;
        long j11;
        Context context2;
        int i12;
        Ka.c cVar2;
        Ka.c cVar3;
        Object objA;
        Context context3;
        NotificationRestoreReason notificationRestoreReason3;
        int i13;
        int i14;
        JSONObject jSONObject3;
        Ka.c cVar4;
        d dVar;
        boolean z10;
        F f10;
        F f11;
        a aVar2;
        int i15;
        NotificationRestoreReason notificationRestoreReason4;
        int i16;
        boolean z11;
        g gVar;
        int i17;
        F f12;
        d dVar2;
        NotificationRestoreReason notificationRestoreReason5;
        int i18;
        a aVar3;
        int i19;
        Boolean bool;
        boolean zBooleanValue;
        int i20;
        a aVar4;
        h hVar;
        int i21;
        d dVar3;
        int i22;
        int i23;
        d dVar4;
        a aVar5;
        int i24;
        Boolean bool2;
        ?? r10;
        boolean z12;
        ?? BooleanValue;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i25 = fVar.f26886k;
            if ((i25 & Integer.MIN_VALUE) != 0) {
                fVar.f26886k = i25 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objE = fVar.f26884i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (fVar.f26886k) {
            case 0:
                q.b(objE);
                fVar.f26876a = this;
                fVar.f26877b = context;
                fVar.f26878c = jSONObject;
                notificationRestoreReason2 = notificationRestoreReason;
                fVar.f26879d = notificationRestoreReason2;
                fVar.f26881f = i10;
                fVar.f26883h = j10;
                fVar.f26886k = 1;
                Object objB = this.f26853f.b(jSONObject, fVar);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = this;
                jSONObject2 = jSONObject;
                i11 = i10;
                j11 = j10;
                context2 = context;
                objE = objB;
                if (!((Boolean) objE).booleanValue()) {
                    return Unit.f31176a;
                }
                if (notificationRestoreReason2 != null) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                cVar2 = new Ka.c(null, jSONObject2, i11, aVar.f26854g);
                if (i12 == 0) {
                    fVar.f26876a = aVar;
                    fVar.f26877b = context2;
                    fVar.f26878c = jSONObject2;
                    fVar.f26879d = notificationRestoreReason2;
                    fVar.f26880e = cVar2;
                    fVar.f26881f = i11;
                    fVar.f26883h = j11;
                    fVar.f26882g = i12;
                    fVar.f26886k = 2;
                    objA = aVar.f26851d.a(cVar2.f4302d, fVar);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    context3 = context2;
                    notificationRestoreReason3 = notificationRestoreReason2;
                    i13 = i11;
                    i14 = i12;
                    objE = objA;
                    jSONObject3 = jSONObject2;
                    cVar4 = cVar2;
                    if (((Boolean) objE).booleanValue()) {
                        return Unit.f31176a;
                    }
                    i12 = i14;
                    i11 = i13;
                    notificationRestoreReason2 = notificationRestoreReason3;
                    context2 = context3;
                    cVar3 = cVar4;
                    jSONObject2 = jSONObject3;
                } else {
                    cVar3 = cVar2;
                }
                dVar = new d(cVar3, jSONObject2);
                dVar.f10115e = new Long(j11);
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                dVar.f10113c = z10;
                f10 = new F();
                f10.f31217a = true;
                S9.a.d("Fire remoteNotificationReceived with androidNotificationId: " + i11 + " and restoreReason: " + notificationRestoreReason2, null);
                try {
                    if (i12 != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    f fVar2 = new f(context2, cVar3, z11);
                    aVar.getClass();
                    gVar = new g(aVar, fVar2, f10, cVar3, null);
                    fVar.f26876a = aVar;
                    fVar.f26877b = notificationRestoreReason2;
                    fVar.f26878c = cVar3;
                    fVar.f26879d = dVar;
                    fVar.f26880e = f10;
                    fVar.f26881f = i12;
                    fVar.f26882g = 0;
                    fVar.f26886k = 3;
                    if (V0.b(30000L, gVar, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    f11 = f10;
                    aVar2 = aVar;
                    i15 = i12;
                    notificationRestoreReason4 = notificationRestoreReason2;
                    i17 = 0;
                    boolean z13 = f11.f31217a;
                    fVar.f26876a = aVar2;
                    fVar.f26877b = notificationRestoreReason4;
                    fVar.f26878c = cVar3;
                    fVar.f26879d = dVar;
                    fVar.f26880e = f11;
                    fVar.f26881f = i15;
                    fVar.f26882g = i17 == true ? 1 : 0;
                    fVar.f26886k = 4;
                    objE = aVar2.e(dVar, z13, notificationRestoreReason4, fVar);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    f12 = f11;
                    dVar2 = dVar;
                    notificationRestoreReason5 = notificationRestoreReason4;
                    a aVar6 = aVar2;
                    i18 = i15;
                    aVar3 = aVar6;
                    i19 = i17;
                    bool = (Boolean) objE;
                    if (bool == null) {
                        return Unit.f31176a;
                    }
                    zBooleanValue = bool.booleanValue();
                    if (zBooleanValue) {
                        if (!aVar3.f26848a.a()) {
                            S9.a.d("App is in background, show notification", null);
                        } else if (dVar2.f10113c) {
                            S9.a.d("Not firing notificationWillShowInForegroundHandler for restored notifications", null);
                        } else {
                            S9.a.d("Fire notificationWillShowInForegroundHandler", null);
                            f12.f31217a = true;
                            try {
                                hVar = new h(aVar3, new g(dVar2.f10112b), f12, cVar3, null);
                                fVar.f26876a = aVar3;
                                fVar.f26877b = notificationRestoreReason5;
                                fVar.f26878c = dVar2;
                                fVar.f26879d = f12;
                                fVar.f26880e = null;
                                fVar.f26881f = i18;
                                fVar.f26882g = i19;
                                fVar.f26886k = 5;
                                if (V0.b(30000L, hVar, fVar) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                aVar4 = aVar3;
                                i22 = i19;
                                int i26 = i22;
                                i23 = i18;
                                dVar4 = dVar2;
                                aVar5 = aVar4;
                                boolean z14 = f12.f31217a;
                                fVar.f26876a = aVar5;
                                fVar.f26877b = dVar4;
                                fVar.f26878c = null;
                                fVar.f26879d = null;
                                fVar.f26880e = null;
                                fVar.f26881f = i23;
                                fVar.f26882g = i26;
                                fVar.f26886k = 6;
                                objE = aVar5.e(dVar4, z14, notificationRestoreReason5, fVar);
                                i24 = i26;
                                if (objE == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                bool2 = (Boolean) objE;
                                if (bool2 == null) {
                                    return Unit.f31176a;
                                }
                                boolean zBooleanValue2 = bool2.booleanValue();
                                i21 = i24;
                                zBooleanValue = zBooleanValue2;
                                a aVar7 = aVar5;
                                i18 = i23;
                                dVar3 = dVar4;
                                aVar3 = aVar7;
                                if (zBooleanValue) {
                                    b bVar = aVar3.f26849b;
                                    fVar.f26876a = aVar3;
                                    fVar.f26877b = dVar3;
                                    fVar.f26878c = null;
                                    fVar.f26879d = null;
                                    fVar.f26880e = null;
                                    fVar.f26881f = i18;
                                    fVar.f26886k = 7;
                                    objE = bVar.a(dVar3, fVar);
                                    if (objE == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    i20 = i18;
                                    dVar2 = dVar3;
                                    BooleanValue = ((Boolean) objE).booleanValue();
                                } else {
                                    dVar2 = dVar3;
                                    i20 = i18;
                                    BooleanValue = i21;
                                }
                                r10 = BooleanValue;
                            } catch (S0 e10) {
                                e = e10;
                                aVar4 = aVar3;
                                S9.a.d("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + f12.f31217a + '.', e);
                                i22 = i19;
                            } catch (Throwable th) {
                                th = th;
                                aVar4 = aVar3;
                                S9.a.d("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                                i22 = i19;
                            }
                        }
                        i21 = i19;
                        dVar3 = dVar2;
                        if (zBooleanValue) {
                            b bVar2 = aVar3.f26849b;
                            fVar.f26876a = aVar3;
                            fVar.f26877b = dVar3;
                            fVar.f26878c = null;
                            fVar.f26879d = null;
                            fVar.f26880e = null;
                            fVar.f26881f = i18;
                            fVar.f26886k = 7;
                            objE = bVar2.a(dVar3, fVar);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            i20 = i18;
                            dVar2 = dVar3;
                            BooleanValue = ((Boolean) objE).booleanValue();
                        } else {
                            dVar2 = dVar3;
                            i20 = i18;
                            BooleanValue = i21;
                        }
                        r10 = BooleanValue;
                    } else {
                        i20 = i18;
                        r10 = i19;
                    }
                    if (!dVar2.f10113c) {
                        z12 = r10 != 0;
                        fVar.f26876a = null;
                        fVar.f26877b = null;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i20;
                        fVar.f26886k = 8;
                        if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    if (i20 == 0) {
                        return Unit.f31176a;
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26886k = 9;
                    if (P.a(100L, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return Unit.f31176a;
                } catch (S0 e11) {
                    e = e11;
                    f11 = f10;
                    aVar2 = aVar;
                    i15 = i12;
                    notificationRestoreReason4 = notificationRestoreReason2;
                    i16 = 0;
                    S9.a.d("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + f11.f31217a + '.', e);
                    i17 = i16;
                } catch (Throwable th2) {
                    th = th2;
                    f11 = f10;
                    aVar2 = aVar;
                    i15 = i12;
                    notificationRestoreReason4 = notificationRestoreReason2;
                    i16 = 0;
                    S9.a.d("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                    i17 = i16;
                }
                break;
            case 1:
                j11 = fVar.f26883h;
                i11 = fVar.f26881f;
                notificationRestoreReason2 = (NotificationRestoreReason) fVar.f26879d;
                jSONObject2 = (JSONObject) fVar.f26878c;
                context2 = (Context) fVar.f26877b;
                a aVar8 = fVar.f26876a;
                q.b(objE);
                aVar = aVar8;
                if (!((Boolean) objE).booleanValue()) {
                    return Unit.f31176a;
                }
                if (notificationRestoreReason2 != null) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                cVar2 = new Ka.c(null, jSONObject2, i11, aVar.f26854g);
                if (i12 == 0) {
                    fVar.f26876a = aVar;
                    fVar.f26877b = context2;
                    fVar.f26878c = jSONObject2;
                    fVar.f26879d = notificationRestoreReason2;
                    fVar.f26880e = cVar2;
                    fVar.f26881f = i11;
                    fVar.f26883h = j11;
                    fVar.f26882g = i12;
                    fVar.f26886k = 2;
                    objA = aVar.f26851d.a(cVar2.f4302d, fVar);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    context3 = context2;
                    notificationRestoreReason3 = notificationRestoreReason2;
                    i13 = i11;
                    i14 = i12;
                    objE = objA;
                    jSONObject3 = jSONObject2;
                    cVar4 = cVar2;
                    if (((Boolean) objE).booleanValue()) {
                        return Unit.f31176a;
                    }
                    i12 = i14;
                    i11 = i13;
                    notificationRestoreReason2 = notificationRestoreReason3;
                    context2 = context3;
                    cVar3 = cVar4;
                    jSONObject2 = jSONObject3;
                } else {
                    cVar3 = cVar2;
                }
                dVar = new d(cVar3, jSONObject2);
                dVar.f10115e = new Long(j11);
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                dVar.f10113c = z10;
                f10 = new F();
                f10.f31217a = true;
                S9.a.d("Fire remoteNotificationReceived with androidNotificationId: " + i11 + " and restoreReason: " + notificationRestoreReason2, null);
                if (i12 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                f fVar3 = new f(context2, cVar3, z11);
                aVar.getClass();
                gVar = new g(aVar, fVar3, f10, cVar3, null);
                fVar.f26876a = aVar;
                fVar.f26877b = notificationRestoreReason2;
                fVar.f26878c = cVar3;
                fVar.f26879d = dVar;
                fVar.f26880e = f10;
                fVar.f26881f = i12;
                fVar.f26882g = 0;
                fVar.f26886k = 3;
                if (V0.b(30000L, gVar, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f11 = f10;
                aVar2 = aVar;
                i15 = i12;
                notificationRestoreReason4 = notificationRestoreReason2;
                i17 = 0;
                boolean z15 = f11.f31217a;
                fVar.f26876a = aVar2;
                fVar.f26877b = notificationRestoreReason4;
                fVar.f26878c = cVar3;
                fVar.f26879d = dVar;
                fVar.f26880e = f11;
                fVar.f26881f = i15;
                fVar.f26882g = i17 == true ? 1 : 0;
                fVar.f26886k = 4;
                objE = aVar2.e(dVar, z15, notificationRestoreReason4, fVar);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f12 = f11;
                dVar2 = dVar;
                notificationRestoreReason5 = notificationRestoreReason4;
                a aVar9 = aVar2;
                i18 = i15;
                aVar3 = aVar9;
                i19 = i17;
                bool = (Boolean) objE;
                if (bool == null) {
                    return Unit.f31176a;
                }
                zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    if (!aVar3.f26848a.a()) {
                        S9.a.d("App is in background, show notification", null);
                    } else if (dVar2.f10113c) {
                        S9.a.d("Not firing notificationWillShowInForegroundHandler for restored notifications", null);
                    } else {
                        S9.a.d("Fire notificationWillShowInForegroundHandler", null);
                        f12.f31217a = true;
                        hVar = new h(aVar3, new g(dVar2.f10112b), f12, cVar3, null);
                        fVar.f26876a = aVar3;
                        fVar.f26877b = notificationRestoreReason5;
                        fVar.f26878c = dVar2;
                        fVar.f26879d = f12;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26882g = i19;
                        fVar.f26886k = 5;
                        if (V0.b(30000L, hVar, fVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        aVar4 = aVar3;
                        i22 = i19;
                        int i27 = i22;
                        i23 = i18;
                        dVar4 = dVar2;
                        aVar5 = aVar4;
                        boolean z16 = f12.f31217a;
                        fVar.f26876a = aVar5;
                        fVar.f26877b = dVar4;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i23;
                        fVar.f26882g = i27;
                        fVar.f26886k = 6;
                        objE = aVar5.e(dVar4, z16, notificationRestoreReason5, fVar);
                        i24 = i27;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        bool2 = (Boolean) objE;
                        if (bool2 == null) {
                            return Unit.f31176a;
                        }
                        boolean zBooleanValue3 = bool2.booleanValue();
                        i21 = i24;
                        zBooleanValue = zBooleanValue3;
                        a aVar10 = aVar5;
                        i18 = i23;
                        dVar3 = dVar4;
                        aVar3 = aVar10;
                        if (zBooleanValue) {
                            b bVar3 = aVar3.f26849b;
                            fVar.f26876a = aVar3;
                            fVar.f26877b = dVar3;
                            fVar.f26878c = null;
                            fVar.f26879d = null;
                            fVar.f26880e = null;
                            fVar.f26881f = i18;
                            fVar.f26886k = 7;
                            objE = bVar3.a(dVar3, fVar);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            i20 = i18;
                            dVar2 = dVar3;
                            BooleanValue = ((Boolean) objE).booleanValue();
                        } else {
                            dVar2 = dVar3;
                            i20 = i18;
                            BooleanValue = i21;
                        }
                        r10 = BooleanValue;
                    }
                    i21 = i19;
                    dVar3 = dVar2;
                    if (zBooleanValue) {
                        b bVar4 = aVar3.f26849b;
                        fVar.f26876a = aVar3;
                        fVar.f26877b = dVar3;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26886k = 7;
                        objE = bVar4.a(dVar3, fVar);
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i20 = i18;
                        dVar2 = dVar3;
                        BooleanValue = ((Boolean) objE).booleanValue();
                    } else {
                        dVar2 = dVar3;
                        i20 = i18;
                        BooleanValue = i21;
                    }
                    r10 = BooleanValue;
                } else {
                    i20 = i18;
                    r10 = i19;
                }
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 2:
                i14 = fVar.f26882g;
                j11 = fVar.f26883h;
                i13 = fVar.f26881f;
                cVar4 = (Ka.c) fVar.f26880e;
                notificationRestoreReason3 = (NotificationRestoreReason) fVar.f26879d;
                jSONObject3 = (JSONObject) fVar.f26878c;
                context3 = (Context) fVar.f26877b;
                aVar = fVar.f26876a;
                q.b(objE);
                if (((Boolean) objE).booleanValue()) {
                    return Unit.f31176a;
                }
                i12 = i14;
                i11 = i13;
                notificationRestoreReason2 = notificationRestoreReason3;
                context2 = context3;
                cVar3 = cVar4;
                jSONObject2 = jSONObject3;
                dVar = new d(cVar3, jSONObject2);
                dVar.f10115e = new Long(j11);
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                dVar.f10113c = z10;
                f10 = new F();
                f10.f31217a = true;
                S9.a.d("Fire remoteNotificationReceived with androidNotificationId: " + i11 + " and restoreReason: " + notificationRestoreReason2, null);
                if (i12 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                f fVar4 = new f(context2, cVar3, z11);
                aVar.getClass();
                gVar = new g(aVar, fVar4, f10, cVar3, null);
                fVar.f26876a = aVar;
                fVar.f26877b = notificationRestoreReason2;
                fVar.f26878c = cVar3;
                fVar.f26879d = dVar;
                fVar.f26880e = f10;
                fVar.f26881f = i12;
                fVar.f26882g = 0;
                fVar.f26886k = 3;
                if (V0.b(30000L, gVar, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f11 = f10;
                aVar2 = aVar;
                i15 = i12;
                notificationRestoreReason4 = notificationRestoreReason2;
                i17 = 0;
                boolean z17 = f11.f31217a;
                fVar.f26876a = aVar2;
                fVar.f26877b = notificationRestoreReason4;
                fVar.f26878c = cVar3;
                fVar.f26879d = dVar;
                fVar.f26880e = f11;
                fVar.f26881f = i15;
                fVar.f26882g = i17 == true ? 1 : 0;
                fVar.f26886k = 4;
                objE = aVar2.e(dVar, z17, notificationRestoreReason4, fVar);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f12 = f11;
                dVar2 = dVar;
                notificationRestoreReason5 = notificationRestoreReason4;
                a aVar11 = aVar2;
                i18 = i15;
                aVar3 = aVar11;
                i19 = i17;
                bool = (Boolean) objE;
                if (bool == null) {
                    return Unit.f31176a;
                }
                zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    if (!aVar3.f26848a.a()) {
                        S9.a.d("App is in background, show notification", null);
                    } else if (dVar2.f10113c) {
                        S9.a.d("Not firing notificationWillShowInForegroundHandler for restored notifications", null);
                    } else {
                        S9.a.d("Fire notificationWillShowInForegroundHandler", null);
                        f12.f31217a = true;
                        hVar = new h(aVar3, new g(dVar2.f10112b), f12, cVar3, null);
                        fVar.f26876a = aVar3;
                        fVar.f26877b = notificationRestoreReason5;
                        fVar.f26878c = dVar2;
                        fVar.f26879d = f12;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26882g = i19;
                        fVar.f26886k = 5;
                        if (V0.b(30000L, hVar, fVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        aVar4 = aVar3;
                        i22 = i19;
                        int i28 = i22;
                        i23 = i18;
                        dVar4 = dVar2;
                        aVar5 = aVar4;
                        boolean z18 = f12.f31217a;
                        fVar.f26876a = aVar5;
                        fVar.f26877b = dVar4;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i23;
                        fVar.f26882g = i28;
                        fVar.f26886k = 6;
                        objE = aVar5.e(dVar4, z18, notificationRestoreReason5, fVar);
                        i24 = i28;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        bool2 = (Boolean) objE;
                        if (bool2 == null) {
                            return Unit.f31176a;
                        }
                        boolean zBooleanValue4 = bool2.booleanValue();
                        i21 = i24;
                        zBooleanValue = zBooleanValue4;
                        a aVar12 = aVar5;
                        i18 = i23;
                        dVar3 = dVar4;
                        aVar3 = aVar12;
                        if (zBooleanValue) {
                            b bVar5 = aVar3.f26849b;
                            fVar.f26876a = aVar3;
                            fVar.f26877b = dVar3;
                            fVar.f26878c = null;
                            fVar.f26879d = null;
                            fVar.f26880e = null;
                            fVar.f26881f = i18;
                            fVar.f26886k = 7;
                            objE = bVar5.a(dVar3, fVar);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            i20 = i18;
                            dVar2 = dVar3;
                            BooleanValue = ((Boolean) objE).booleanValue();
                        } else {
                            dVar2 = dVar3;
                            i20 = i18;
                            BooleanValue = i21;
                        }
                        r10 = BooleanValue;
                    }
                    i21 = i19;
                    dVar3 = dVar2;
                    if (zBooleanValue) {
                        b bVar6 = aVar3.f26849b;
                        fVar.f26876a = aVar3;
                        fVar.f26877b = dVar3;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26886k = 7;
                        objE = bVar6.a(dVar3, fVar);
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i20 = i18;
                        dVar2 = dVar3;
                        BooleanValue = ((Boolean) objE).booleanValue();
                    } else {
                        dVar2 = dVar3;
                        i20 = i18;
                        BooleanValue = i21;
                    }
                    r10 = BooleanValue;
                } else {
                    i20 = i18;
                    r10 = i19;
                }
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 3:
                i16 = fVar.f26882g;
                i15 = fVar.f26881f;
                f11 = (F) fVar.f26880e;
                dVar = (d) fVar.f26879d;
                cVar3 = (Ka.c) fVar.f26878c;
                notificationRestoreReason4 = (NotificationRestoreReason) fVar.f26877b;
                aVar2 = fVar.f26876a;
                try {
                    q.b(objE);
                    i17 = i16;
                    break;
                } catch (S0 e12) {
                    e = e12;
                    S9.a.d("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + f11.f31217a + '.', e);
                    i17 = i16;
                } catch (Throwable th3) {
                    th = th3;
                    S9.a.d("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                    i17 = i16;
                }
                boolean z19 = f11.f31217a;
                fVar.f26876a = aVar2;
                fVar.f26877b = notificationRestoreReason4;
                fVar.f26878c = cVar3;
                fVar.f26879d = dVar;
                fVar.f26880e = f11;
                fVar.f26881f = i15;
                fVar.f26882g = i17 == true ? 1 : 0;
                fVar.f26886k = 4;
                objE = aVar2.e(dVar, z19, notificationRestoreReason4, fVar);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f12 = f11;
                dVar2 = dVar;
                notificationRestoreReason5 = notificationRestoreReason4;
                a aVar13 = aVar2;
                i18 = i15;
                aVar3 = aVar13;
                i19 = i17;
                bool = (Boolean) objE;
                if (bool == null) {
                    return Unit.f31176a;
                }
                zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    if (!aVar3.f26848a.a()) {
                        S9.a.d("App is in background, show notification", null);
                    } else if (dVar2.f10113c) {
                        S9.a.d("Not firing notificationWillShowInForegroundHandler for restored notifications", null);
                    } else {
                        S9.a.d("Fire notificationWillShowInForegroundHandler", null);
                        f12.f31217a = true;
                        hVar = new h(aVar3, new g(dVar2.f10112b), f12, cVar3, null);
                        fVar.f26876a = aVar3;
                        fVar.f26877b = notificationRestoreReason5;
                        fVar.f26878c = dVar2;
                        fVar.f26879d = f12;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26882g = i19;
                        fVar.f26886k = 5;
                        if (V0.b(30000L, hVar, fVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        aVar4 = aVar3;
                        i22 = i19;
                        int i29 = i22;
                        i23 = i18;
                        dVar4 = dVar2;
                        aVar5 = aVar4;
                        boolean z110 = f12.f31217a;
                        fVar.f26876a = aVar5;
                        fVar.f26877b = dVar4;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i23;
                        fVar.f26882g = i29;
                        fVar.f26886k = 6;
                        objE = aVar5.e(dVar4, z110, notificationRestoreReason5, fVar);
                        i24 = i29;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        bool2 = (Boolean) objE;
                        if (bool2 == null) {
                            return Unit.f31176a;
                        }
                        boolean zBooleanValue5 = bool2.booleanValue();
                        i21 = i24;
                        zBooleanValue = zBooleanValue5;
                        a aVar14 = aVar5;
                        i18 = i23;
                        dVar3 = dVar4;
                        aVar3 = aVar14;
                        if (zBooleanValue) {
                            b bVar7 = aVar3.f26849b;
                            fVar.f26876a = aVar3;
                            fVar.f26877b = dVar3;
                            fVar.f26878c = null;
                            fVar.f26879d = null;
                            fVar.f26880e = null;
                            fVar.f26881f = i18;
                            fVar.f26886k = 7;
                            objE = bVar7.a(dVar3, fVar);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            i20 = i18;
                            dVar2 = dVar3;
                            BooleanValue = ((Boolean) objE).booleanValue();
                        } else {
                            dVar2 = dVar3;
                            i20 = i18;
                            BooleanValue = i21;
                        }
                        r10 = BooleanValue;
                    }
                    i21 = i19;
                    dVar3 = dVar2;
                    if (zBooleanValue) {
                        b bVar8 = aVar3.f26849b;
                        fVar.f26876a = aVar3;
                        fVar.f26877b = dVar3;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26886k = 7;
                        objE = bVar8.a(dVar3, fVar);
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i20 = i18;
                        dVar2 = dVar3;
                        BooleanValue = ((Boolean) objE).booleanValue();
                    } else {
                        dVar2 = dVar3;
                        i20 = i18;
                        BooleanValue = i21;
                    }
                    r10 = BooleanValue;
                } else {
                    i20 = i18;
                    r10 = i19;
                }
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 4:
                int i30 = fVar.f26882g;
                int i31 = fVar.f26881f;
                F f13 = (F) fVar.f26880e;
                d dVar5 = (d) fVar.f26879d;
                cVar3 = (Ka.c) fVar.f26878c;
                NotificationRestoreReason notificationRestoreReason6 = (NotificationRestoreReason) fVar.f26877b;
                aVar3 = fVar.f26876a;
                q.b(objE);
                i18 = i31;
                f12 = f13;
                dVar2 = dVar5;
                notificationRestoreReason5 = notificationRestoreReason6;
                i19 = i30;
                bool = (Boolean) objE;
                if (bool == null) {
                    return Unit.f31176a;
                }
                zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    if (!aVar3.f26848a.a()) {
                        S9.a.d("App is in background, show notification", null);
                    } else if (dVar2.f10113c) {
                        S9.a.d("Not firing notificationWillShowInForegroundHandler for restored notifications", null);
                    } else {
                        S9.a.d("Fire notificationWillShowInForegroundHandler", null);
                        f12.f31217a = true;
                        hVar = new h(aVar3, new g(dVar2.f10112b), f12, cVar3, null);
                        fVar.f26876a = aVar3;
                        fVar.f26877b = notificationRestoreReason5;
                        fVar.f26878c = dVar2;
                        fVar.f26879d = f12;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26882g = i19;
                        fVar.f26886k = 5;
                        if (V0.b(30000L, hVar, fVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        aVar4 = aVar3;
                        i22 = i19;
                        int i210 = i22;
                        i23 = i18;
                        dVar4 = dVar2;
                        aVar5 = aVar4;
                        boolean z111 = f12.f31217a;
                        fVar.f26876a = aVar5;
                        fVar.f26877b = dVar4;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i23;
                        fVar.f26882g = i210;
                        fVar.f26886k = 6;
                        objE = aVar5.e(dVar4, z111, notificationRestoreReason5, fVar);
                        i24 = i210;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        bool2 = (Boolean) objE;
                        if (bool2 == null) {
                            return Unit.f31176a;
                        }
                        boolean zBooleanValue6 = bool2.booleanValue();
                        i21 = i24;
                        zBooleanValue = zBooleanValue6;
                        a aVar15 = aVar5;
                        i18 = i23;
                        dVar3 = dVar4;
                        aVar3 = aVar15;
                        if (zBooleanValue) {
                            b bVar9 = aVar3.f26849b;
                            fVar.f26876a = aVar3;
                            fVar.f26877b = dVar3;
                            fVar.f26878c = null;
                            fVar.f26879d = null;
                            fVar.f26880e = null;
                            fVar.f26881f = i18;
                            fVar.f26886k = 7;
                            objE = bVar9.a(dVar3, fVar);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            i20 = i18;
                            dVar2 = dVar3;
                            BooleanValue = ((Boolean) objE).booleanValue();
                        } else {
                            dVar2 = dVar3;
                            i20 = i18;
                            BooleanValue = i21;
                        }
                        r10 = BooleanValue;
                    }
                    i21 = i19;
                    dVar3 = dVar2;
                    if (zBooleanValue) {
                        b bVar10 = aVar3.f26849b;
                        fVar.f26876a = aVar3;
                        fVar.f26877b = dVar3;
                        fVar.f26878c = null;
                        fVar.f26879d = null;
                        fVar.f26880e = null;
                        fVar.f26881f = i18;
                        fVar.f26886k = 7;
                        objE = bVar10.a(dVar3, fVar);
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i20 = i18;
                        dVar2 = dVar3;
                        BooleanValue = ((Boolean) objE).booleanValue();
                    } else {
                        dVar2 = dVar3;
                        i20 = i18;
                        BooleanValue = i21;
                    }
                    r10 = BooleanValue;
                } else {
                    i20 = i18;
                    r10 = i19;
                }
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 5:
                i19 = fVar.f26882g;
                i18 = fVar.f26881f;
                f12 = (F) fVar.f26879d;
                dVar2 = (d) fVar.f26878c;
                notificationRestoreReason5 = (NotificationRestoreReason) fVar.f26877b;
                aVar4 = fVar.f26876a;
                try {
                    q.b(objE);
                    i22 = i19;
                    break;
                } catch (S0 e13) {
                    e = e13;
                    S9.a.d("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + f12.f31217a + '.', e);
                    i22 = i19;
                } catch (Throwable th4) {
                    th = th4;
                    S9.a.d("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                    i22 = i19;
                }
                int i211 = i22;
                i23 = i18;
                dVar4 = dVar2;
                aVar5 = aVar4;
                boolean z112 = f12.f31217a;
                fVar.f26876a = aVar5;
                fVar.f26877b = dVar4;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26881f = i23;
                fVar.f26882g = i211;
                fVar.f26886k = 6;
                objE = aVar5.e(dVar4, z112, notificationRestoreReason5, fVar);
                i24 = i211;
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bool2 = (Boolean) objE;
                if (bool2 == null) {
                    return Unit.f31176a;
                }
                boolean zBooleanValue7 = bool2.booleanValue();
                i21 = i24;
                zBooleanValue = zBooleanValue7;
                a aVar16 = aVar5;
                i18 = i23;
                dVar3 = dVar4;
                aVar3 = aVar16;
                if (zBooleanValue) {
                    b bVar11 = aVar3.f26849b;
                    fVar.f26876a = aVar3;
                    fVar.f26877b = dVar3;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i18;
                    fVar.f26886k = 7;
                    objE = bVar11.a(dVar3, fVar);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i20 = i18;
                    dVar2 = dVar3;
                    BooleanValue = ((Boolean) objE).booleanValue();
                } else {
                    dVar2 = dVar3;
                    i20 = i18;
                    BooleanValue = i21;
                }
                r10 = BooleanValue;
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 6:
                int i32 = fVar.f26882g;
                i23 = fVar.f26881f;
                dVar4 = (d) fVar.f26877b;
                aVar5 = fVar.f26876a;
                q.b(objE);
                i24 = i32;
                bool2 = (Boolean) objE;
                if (bool2 == null) {
                    return Unit.f31176a;
                }
                boolean zBooleanValue8 = bool2.booleanValue();
                i21 = i24;
                zBooleanValue = zBooleanValue8;
                a aVar17 = aVar5;
                i18 = i23;
                dVar3 = dVar4;
                aVar3 = aVar17;
                if (zBooleanValue) {
                    b bVar12 = aVar3.f26849b;
                    fVar.f26876a = aVar3;
                    fVar.f26877b = dVar3;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i18;
                    fVar.f26886k = 7;
                    objE = bVar12.a(dVar3, fVar);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i20 = i18;
                    dVar2 = dVar3;
                    BooleanValue = ((Boolean) objE).booleanValue();
                } else {
                    dVar2 = dVar3;
                    i20 = i18;
                    BooleanValue = i21;
                }
                r10 = BooleanValue;
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 7:
                i20 = fVar.f26881f;
                dVar3 = (d) fVar.f26877b;
                aVar3 = fVar.f26876a;
                q.b(objE);
                dVar2 = dVar3;
                BooleanValue = ((Boolean) objE).booleanValue();
                r10 = BooleanValue;
                if (!dVar2.f10113c) {
                    if (r10 != 0) {
                    }
                    fVar.f26876a = null;
                    fVar.f26877b = null;
                    fVar.f26878c = null;
                    fVar.f26879d = null;
                    fVar.f26880e = null;
                    fVar.f26881f = i20;
                    fVar.f26886k = 8;
                    if (aVar3.c(dVar2, false, z12, fVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 8:
                i20 = fVar.f26881f;
                q.b(objE);
                if (i20 == 0) {
                    return Unit.f31176a;
                }
                fVar.f26876a = null;
                fVar.f26877b = null;
                fVar.f26878c = null;
                fVar.f26879d = null;
                fVar.f26880e = null;
                fVar.f26886k = 9;
                if (P.a(100L, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            case 9:
                q.b(objE);
                return Unit.f31176a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(d dVar, c cVar) {
        b bVar;
        a aVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f26860e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f26860e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objG = bVar.f26858c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f26860e;
        if (i11 != 0) {
            if (i11 == 1) {
                dVar = bVar.f26857b;
                aVar = bVar.f26856a;
                q.b(objG);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objG);
            }
            return Unit.f31176a;
        }
        q.b(objG);
        if (!dVar.f10114d) {
            return Unit.f31176a;
        }
        S9.a.b("Marking restored or disabled notifications as dismissed: " + dVar);
        int iA = dVar.a();
        bVar.f26856a = this;
        bVar.f26857b = dVar;
        bVar.f26860e = 1;
        objG = this.f26851d.g(iA, bVar);
        if (objG == coroutineSingletons) {
            return coroutineSingletons;
        }
        aVar = this;
        if (!((Boolean) objG).booleanValue()) {
            return Unit.f31176a;
        }
        p345vb.a aVar2 = aVar.f26852e;
        int iA2 = dVar.a();
        bVar.f26856a = null;
        bVar.f26857b = null;
        bVar.f26860e = 2;
        if (aVar2.c(iA2, bVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(d dVar, boolean z10, boolean z11, c cVar) {
        c cVar2;
        a aVar;
        p090fb.b bVar;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f26866f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f26866f = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f26864d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f26866f;
        if (i11 != 0) {
            if (i11 == 1) {
                z11 = cVar2.f26863c;
                dVar = cVar2.f26862b;
                aVar = cVar2.f26861a;
                q.b(obj);
            } else if (i11 == 2) {
                dVar = cVar2.f26862b;
                aVar = cVar2.f26861a;
                q.b(obj);
                bVar = aVar.f26853f;
                cVar2.f26861a = null;
                cVar2.f26862b = null;
                cVar2.f26866f = 3;
                if (bVar.g(dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
        q.b(obj);
        cVar2.f26861a = this;
        cVar2.f26862b = dVar;
        cVar2.f26863c = z11;
        cVar2.f26866f = 1;
        if (f(dVar, z10, cVar2) == coroutineSingletons) {
            return coroutineSingletons;
        }
        aVar = this;
        if (!z11) {
            cVar2.f26861a = aVar;
            cVar2.f26862b = dVar;
            cVar2.f26866f = 2;
            if (aVar.b(dVar, cVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        bVar = aVar.f26853f;
        cVar2.f26861a = null;
        cVar2.f26862b = null;
        cVar2.f26866f = 3;
        if (bVar.g(dVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(d dVar, c cVar) {
        d dVar2;
        if (cVar instanceof d) {
            dVar2 = (d) cVar;
            int i10 = dVar2.f26870d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f26870d = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, cVar);
            }
        } else {
            dVar2 = new d(this, cVar);
        }
        Object objN = dVar2.f26868b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f26870d;
        if (i11 == 0) {
            q.b(objN);
            if (dVar.f10113c) {
                return Unit.f31176a;
            }
            JSONObject jSONObject = dVar.f10111a;
            if (!jSONObject.has("collapse_key") || "do_not_collapse".equals(jSONObject.optString("collapse_key"))) {
                return Unit.f31176a;
            }
            String strOptString = jSONObject.optString("collapse_key");
            Intrinsics.c(strOptString);
            dVar2.f26867a = dVar;
            dVar2.f26870d = 1;
            objN = this.f26851d.n(strOptString, dVar2);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = dVar2.f26867a;
            q.b(objN);
        }
        Integer num = (Integer) objN;
        if (num != null) {
            dVar.f10112b.f4301c = num.intValue();
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object e(d dVar, boolean z10, NotificationRestoreReason notificationRestoreReason, c cVar) {
        e eVar;
        boolean z11;
        a aVar;
        d dVar2 = dVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f26875e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f26875e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f26873c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f26875e;
        if (i11 == 0) {
            q.b(obj);
            if (z10) {
                AndroidUtils androidUtils = AndroidUtils.f25600a;
                String str = dVar2.f10112b.f4306h;
                androidUtils.getClass();
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (this.f26850c.f().getRestoreTTLFilter()) {
                    long jB = this.f26854g.b() / ((long) 1000);
                    Ka.c cVar2 = dVar2.f10112b;
                    if (cVar2.f4323y + ((long) cVar2.f4324z) > jB) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = true;
                }
                if (!zIsEmpty && z11) {
                    eVar.f26871a = this;
                    eVar.f26872b = dVar2;
                    eVar.f26875e = 1;
                    if (d(dVar2, eVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    aVar = this;
                }
            }
            int i12 = notificationRestoreReason == null ? -1 : C0320a.f26855a[notificationRestoreReason.ordinal()];
            if (i12 == -1) {
                dVar2.f10114d = false;
                eVar.f26875e = 4;
                if (c(dVar2, true, false, eVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            }
            if (i12 == 1) {
                eVar.f26875e = 2;
                if (g(dVar2, eVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            }
            if (i12 != 2) {
                return null;
            }
            Ya.e eVar2 = Ya.e.f10116a;
            Context context = this.f26848a.f();
            int iA = dVar.a();
            eVar2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            for (StatusBarNotification statusBarNotification : Ya.e.c(context)) {
                if (statusBarNotification.getId() == iA) {
                    S9.a.b("Suppressed regroup of notification " + dVar.a() + ", leaving it as is");
                    return null;
                }
            }
            eVar.f26875e = 3;
            if (g(dVar2, eVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return null;
        }
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3 && i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            return null;
        }
        dVar2 = eVar.f26872b;
        aVar = eVar.f26871a;
        q.b(obj);
        aVar.getClass();
        Intrinsics.c(dVar2.f10112b);
        AndroidUtils androidUtils2 = AndroidUtils.f25600a;
        String strOptString = dVar2.f10111a.optString("alert");
        androidUtils2.getClass();
        if (TextUtils.isEmpty(strOptString)) {
            return Boolean.FALSE;
        }
        dVar2.f10114d = true;
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object f(d dVar, boolean z10, c cVar) {
        i iVar;
        String strValueOf;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f26909c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f26909c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj = iVar.f26907a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f26909c;
        try {
            if (i11 == 0) {
                q.b(obj);
                S9.a.b("Saving Notification job: " + dVar);
                JSONObject jsonObject = dVar.f10111a;
                Ka.c cVar2 = dVar.f10112b;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                JSONObject jSONObject = new JSONObject(jsonObject.optString("custom"));
                String strOptString = (!jsonObject.has("collapse_key") || "do_not_collapse".equals(jsonObject.optString("collapse_key"))) ? null : jsonObject.optString("collapse_key");
                long jOptLong = (jsonObject.optLong("google.sent_time", this.f26854g.b()) / 1000) + ((long) jsonObject.optInt("google.ttl", 259200));
                Za.b bVar = this.f26851d;
                String strOptString2 = jSONObject.optString("i");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String strI = h.i("grp", jsonObject);
                boolean z11 = dVar.f10114d;
                int iA = dVar.a();
                String strValueOf2 = dVar.c() != null ? String.valueOf(dVar.c()) : null;
                Intrinsics.c(cVar2);
                if (cVar2.f4306h != null) {
                    Intrinsics.c(cVar2);
                    strValueOf = String.valueOf(cVar2.f4306h);
                } else {
                    strValueOf = null;
                }
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iVar.f26909c = 1;
                if (bVar.c(strOptString2, strI, strOptString, z11, z10, iA, strValueOf2, strValueOf, jOptLong, string, iVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(d dVar, c cVar) {
        j jVar;
        a aVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f26914e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f26914e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objJ = jVar.f26912c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f26914e;
        if (i11 != 0) {
            if (i11 == 1) {
                dVar = jVar.f26911b;
                aVar = jVar.f26910a;
                q.b(objJ);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objJ);
            }
            return Unit.f31176a;
        }
        q.b(objJ);
        int iA = dVar.a();
        jVar.f26910a = this;
        jVar.f26911b = dVar;
        jVar.f26914e = 1;
        objJ = this.f26851d.j(iA, jVar);
        if (objJ == coroutineSingletons) {
            return coroutineSingletons;
        }
        aVar = this;
        if (!((Boolean) objJ).booleanValue()) {
            S9.a.b("Suppressed restore of notification " + dVar.a() + ", row was already dismissed or opened");
            return Unit.f31176a;
        }
        S9.a.b("Suppressed restore of notification " + dVar.a() + ", marked it dismissed so it stays gone");
        p345vb.a aVar2 = aVar.f26852e;
        int iA2 = dVar.a();
        jVar.f26910a = null;
        jVar.f26911b = null;
        jVar.f26914e = 2;
        if (aVar2.c(iA2, jVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
