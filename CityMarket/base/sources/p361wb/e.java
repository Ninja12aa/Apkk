package p361wb;

import Za.b;
import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.onesignal.notifications.internal.common.NotificationRestoreReason;
import java.util.Iterator;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p027bb.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p186lb.d;
import p345vb.a;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lwb/e;", "Lvb/a;", "Ln9/e;", "_applicationService", "LZa/b;", "_dataController", "Lbb/c;", "_summaryNotificationDisplayer", "Lt9/b;", "_configModelStore", "Ltb/a;", "_notificationRestoreProcessor", "LN9/a;", "_time", "<init>", "(Ln9/e;LZa/b;Lbb/c;Lt9/b;Ltb/a;LN9/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f36909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f36910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f36911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f36912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p313tb.a f36913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final N9.a f36914f;

    public e(@NotNull p215n9.e _applicationService, @NotNull b _dataController, @NotNull c _summaryNotificationDisplayer, @NotNull p311t9.b _configModelStore, @NotNull p313tb.a _notificationRestoreProcessor, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_notificationRestoreProcessor, "_notificationRestoreProcessor");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f36909a = _applicationService;
        this.f36910b = _dataController;
        this.f36911c = _summaryNotificationDisplayer;
        this.f36912d = _configModelStore;
        this.f36913e = _notificationRestoreProcessor;
        this.f36914f = _time;
    }

    @Override // p345vb.a
    @Nullable
    public final Object a(@NotNull String str, boolean z10, @NotNull d dVar) {
        Object objD = d(str, z10, dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p345vb.a
    @Nullable
    public final Object b(@NotNull String str, @NotNull p077ed.c cVar) {
        a aVar;
        NotificationManager notificationManagerE;
        Object objB;
        e eVar;
        NotificationManager notificationManager;
        Integer num;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f36891f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f36891f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object obj = aVar.f36889d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f36891f;
        if (i11 == 0) {
            q.b(obj);
            Ya.e eVar2 = Ya.e.f10116a;
            Context contextF = this.f36909a.f();
            eVar2.getClass();
            notificationManagerE = Ya.e.e(contextF);
            aVar.f36886a = this;
            aVar.f36887b = str;
            aVar.f36888c = notificationManagerE;
            aVar.f36891f = 1;
            objB = this.f36910b.b(str, false, aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            eVar = this;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                    return Unit.f31176a;
                }
                notificationManager = (NotificationManager) aVar.f36886a;
                q.b(obj);
                Integer num2 = (Integer) obj;
                notificationManagerE = notificationManager;
                num = num2;
                if (num != null) {
                    notificationManagerE.cancel(num.intValue());
                }
                return Unit.f31176a;
            }
            NotificationManager notificationManager2 = aVar.f36888c;
            String str2 = aVar.f36887b;
            eVar = (e) aVar.f36886a;
            q.b(obj);
            notificationManagerE = notificationManager2;
            str = str2;
            objB = obj;
        }
        Integer num3 = (Integer) objB;
        if (num3 != null) {
            boolean clearGroupOnSummaryClick = eVar.f36912d.f().getClearGroupOnSummaryClick();
            b bVar = eVar.f36910b;
            if (!clearGroupOnSummaryClick) {
                int iIntValue = num3.intValue();
                aVar.f36886a = null;
                aVar.f36887b = null;
                aVar.f36888c = null;
                aVar.f36891f = 3;
                if (bVar.g(iIntValue, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            if (Intrinsics.a(str, "os_group_undefined")) {
                num = new Integer(-718463522);
            } else {
                aVar.f36886a = notificationManagerE;
                aVar.f36887b = null;
                aVar.f36888c = null;
                aVar.f36891f = 2;
                Object objB2 = bVar.b(str, true, aVar);
                if (objB2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                NotificationManager notificationManager3 = notificationManagerE;
                obj = objB2;
                notificationManager = notificationManager3;
                Integer num4 = (Integer) obj;
                notificationManagerE = notificationManager;
                num = num4;
            }
            if (num != null) {
                notificationManagerE.cancel(num.intValue());
            }
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p345vb.a
    @Nullable
    public final Object c(int i10, @NotNull p077ed.c cVar) {
        d dVar;
        e eVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i11 = dVar.f36908d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f36908d = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objM = dVar.f36906b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = dVar.f36908d;
        if (i12 != 0) {
            if (i12 == 1) {
                eVar = dVar.f36905a;
                q.b(objM);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objM);
            }
            return Unit.f31176a;
        }
        q.b(objM);
        dVar.f36905a = this;
        dVar.f36908d = 1;
        objM = this.f36910b.m(i10, dVar);
        if (objM == coroutineSingletons) {
            return coroutineSingletons;
        }
        eVar = this;
        String str = (String) objM;
        if (str == null) {
            return Unit.f31176a;
        }
        dVar.f36905a = null;
        dVar.f36908d = 2;
        if (eVar.d(str, true, dVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea A[Catch: JSONException -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0036, blocks: (B:16:0x0031, B:49:0x00ea), top: B:58:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, boolean z10, p077ed.c cVar) {
        b bVar;
        e eVar;
        List list;
        String str2;
        int i10;
        Integer num;
        int iIntValue;
        Ya.d dVar;
        c cVar2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i11 = bVar.f36899h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f36899h = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        b bVar2 = bVar;
        Object objH = bVar2.f36897f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = bVar2.f36899h;
        try {
            if (i12 == 0) {
                q.b(objH);
                bVar2.f36892a = this;
                bVar2.f36893b = str;
                bVar2.f36895d = z10;
                bVar2.f36899h = 1;
                objH = this.f36910b.h(str, bVar2);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                eVar = this;
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            q.b(objH);
                            return Unit.f31176a;
                        }
                        if (i12 == 4) {
                            q.b(objH);
                            return Unit.f31176a;
                        }
                        if (i12 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q.b(objH);
                        return Unit.f31176a;
                    }
                    i10 = bVar2.f36896e;
                    z10 = bVar2.f36895d;
                    list = bVar2.f36894c;
                    str2 = bVar2.f36893b;
                    eVar = bVar2.f36892a;
                    q.b(objH);
                    num = (Integer) objH;
                    if (num != null) {
                        return Unit.f31176a;
                    }
                    iIntValue = num.intValue();
                    if (i10 == 0) {
                        Ya.e eVar2 = Ya.e.f10116a;
                        Context contextF = eVar.f36909a.f();
                        eVar2.getClass();
                        Ya.e.e(contextF).cancel(iIntValue);
                        bVar2.f36892a = null;
                        bVar2.f36893b = null;
                        bVar2.f36894c = null;
                        bVar2.f36899h = 3;
                        if (eVar.f36910b.f(iIntValue, z10, null, true, bVar2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    if (i10 == 1) {
                        bVar2.f36892a = null;
                        bVar2.f36893b = null;
                        bVar2.f36894c = null;
                        bVar2.f36899h = 4;
                        if (eVar.e(str2, bVar2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    b.a aVar = (b.a) CollectionsKt.I(list);
                    dVar = new Ya.d(new JSONObject(aVar.f10309c), eVar.f36914f);
                    dVar.f10113c = true;
                    dVar.f10115e = new Long(aVar.f10310d);
                    cVar2 = eVar.f36911c;
                    bVar2.f36892a = null;
                    bVar2.f36893b = null;
                    bVar2.f36894c = null;
                    bVar2.f36899h = 5;
                    if (cVar2.b(dVar, bVar2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return Unit.f31176a;
                }
                z10 = bVar2.f36895d;
                str = bVar2.f36893b;
                e eVar3 = bVar2.f36892a;
                q.b(objH);
                eVar = eVar3;
            }
            list = (List) objH;
            int size = list.size();
            b bVar3 = eVar.f36910b;
            bVar2.f36892a = eVar;
            bVar2.f36893b = str;
            bVar2.f36894c = list;
            bVar2.f36895d = z10;
            bVar2.f36896e = size;
            bVar2.f36899h = 2;
            Object objB = bVar3.b(str, true, bVar2);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            str2 = str;
            i10 = size;
            objH = objB;
            num = (Integer) objH;
            if (num != null) {
                return Unit.f31176a;
            }
            iIntValue = num.intValue();
            if (i10 == 0) {
                Ya.e eVar4 = Ya.e.f10116a;
                Context contextF2 = eVar.f36909a.f();
                eVar4.getClass();
                Ya.e.e(contextF2).cancel(iIntValue);
                bVar2.f36892a = null;
                bVar2.f36893b = null;
                bVar2.f36894c = null;
                bVar2.f36899h = 3;
                if (eVar.f36910b.f(iIntValue, z10, null, true, bVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            if (i10 == 1) {
                bVar2.f36892a = null;
                bVar2.f36893b = null;
                bVar2.f36894c = null;
                bVar2.f36899h = 4;
                if (eVar.e(str2, bVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            b.a aVar2 = (b.a) CollectionsKt.I(list);
            dVar = new Ya.d(new JSONObject(aVar2.f10309c), eVar.f36914f);
            dVar.f10113c = true;
            dVar.f10115e = new Long(aVar2.f10310d);
            cVar2 = eVar.f36911c;
            bVar2.f36892a = null;
            bVar2.f36893b = null;
            bVar2.f36894c = null;
            bVar2.f36899h = 5;
            if (cVar2.b(dVar, bVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[LOOP:1: B:24:0x007a->B:30:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0055 A[EDGE_INSN: B:39:0x0055->B:38:0x0055 BREAK  A[LOOP:1: B:24:0x007a->B:30:0x0095], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, p077ed.c cVar) {
        c cVar2;
        e eVar;
        e eVar2;
        Iterator it;
        b.a aVar;
        int i10;
        StatusBarNotification[] statusBarNotificationArrC;
        int length;
        int i11;
        NotificationRestoreReason notificationRestoreReason;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i12 = cVar2.f36904e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                cVar2.f36904e = i12 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objH = cVar2.f36902c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = cVar2.f36904e;
        if (i13 != 0) {
            if (i13 == 1) {
                eVar = cVar2.f36900a;
                q.b(objH);
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = cVar2.f36901b;
                eVar2 = cVar2.f36900a;
                q.b(objH);
            }
            while (it.hasNext()) {
                aVar = (b.a) it.next();
                Ya.e eVar3 = Ya.e.f10116a;
                Context context = eVar2.f36909a.f();
                i10 = aVar.f10307a;
                eVar3.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                statusBarNotificationArrC = Ya.e.c(context);
                length = statusBarNotificationArrC.length;
                i11 = 0;
                while (true) {
                    if (i11 < length) {
                        S9.a.b("restoreSummary skipped notification " + aVar.f10307a + ", not posted so its own restore handles it");
                        break;
                    }
                    if (statusBarNotificationArrC[i11].getId() == i10) {
                        notificationRestoreReason = NotificationRestoreReason.GROUP_REGROUP;
                        cVar2.f36900a = eVar2;
                        cVar2.f36901b = it;
                        cVar2.f36904e = 2;
                        if (eVar2.f36913e.a(aVar, notificationRestoreReason, 0, cVar2) == coroutineSingletons) {
                            break;
                        }
                        return coroutineSingletons;
                    }
                    i11++;
                }
            }
            return Unit.f31176a;
        }
        q.b(objH);
        cVar2.f36900a = this;
        cVar2.f36904e = 1;
        objH = this.f36910b.h(str, cVar2);
        if (objH == coroutineSingletons) {
            return coroutineSingletons;
        }
        eVar = this;
        eVar2 = eVar;
        it = ((List) objH).iterator();
        while (it.hasNext()) {
            aVar = (b.a) it.next();
            Ya.e eVar4 = Ya.e.f10116a;
            Context context2 = eVar2.f36909a.f();
            i10 = aVar.f10307a;
            eVar4.getClass();
            Intrinsics.checkNotNullParameter(context2, "context");
            statusBarNotificationArrC = Ya.e.c(context2);
            length = statusBarNotificationArrC.length;
            i11 = 0;
            while (true) {
                if (i11 < length) {
                    S9.a.b("restoreSummary skipped notification " + aVar.f10307a + ", not posted so its own restore handles it");
                    break;
                    break;
                }
                if (statusBarNotificationArrC[i11].getId() == i10) {
                    notificationRestoreReason = NotificationRestoreReason.GROUP_REGROUP;
                    cVar2.f36900a = eVar2;
                    cVar2.f36901b = it;
                    cVar2.f36904e = 2;
                    if (eVar2.f36913e.a(aVar, notificationRestoreReason, 0, cVar2) == coroutineSingletons) {
                        break;
                        break;
                    }
                    return coroutineSingletons;
                }
                i11++;
            }
        }
        return Unit.f31176a;
    }
}
