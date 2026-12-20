package p138ib;

import Za.b;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p122hb.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: NotificationLimitManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lib/c;", "Lhb/a;", "LZa/b;", "_dataController", "Ln9/e;", "_applicationService", "Lvb/a;", "_notificationSummaryManager", "<init>", "(LZa/b;Ln9/e;Lvb/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f28870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f28871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p345vb.a f28872c;

    public c(@NotNull b _dataController, @NotNull e _applicationService, @NotNull p345vb.a _notificationSummaryManager) {
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationSummaryManager, "_notificationSummaryManager");
        this.f28870a = _dataController;
        this.f28871b = _applicationService;
        this.f28872c = _notificationSummaryManager;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p122hb.a
    @Nullable
    public final Object a(int i10, @NotNull p077ed.c cVar) {
        a aVar;
        c cVar2;
        b bVar;
        int i11;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i12 = aVar.f28862e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f28862e = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object obj = aVar.f28860c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar.f28862e;
        if (i13 == 0) {
            q.b(obj);
            try {
                aVar.f28858a = this;
                aVar.f28859b = i10;
                aVar.f28862e = 1;
                if (b(i10, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable unused) {
                cVar2 = this;
                bVar = cVar2.f28870a;
                a.C0337a.f28709a.getClass();
                i11 = a.C0337a.f28710b;
                aVar.f28858a = null;
                aVar.f28862e = 3;
                if (bVar.l(i10, i11, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i13 == 1 || i13 == 2) {
            i10 = aVar.f28859b;
            cVar2 = aVar.f28858a;
            try {
                q.b(obj);
            } catch (Throwable unused2) {
                bVar = cVar2.f28870a;
                a.C0337a.f28709a.getClass();
                i11 = a.C0337a.f28710b;
                aVar.f28858a = null;
                aVar.f28862e = 3;
                if (bVar.l(i10, i11, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f6 -> B:39:0x00f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00fa -> B:41:0x00fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(int r14, p077ed.c r15) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p138ib.c.b(int, ed.c):java.lang.Object");
    }
}
