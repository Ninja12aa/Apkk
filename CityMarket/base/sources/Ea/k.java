package Ea;

import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.P;

/* JADX INFO: compiled from: LogCrashUploader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LEa/k;", "", "LCa/k;", "platformProvider", "LCa/i;", "remote", "LCa/e;", "fileStore", "LCa/j;", "logger", "<init>", "(LCa/k;LCa/i;LCa/e;LCa/j;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.k f1733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ca.i f1734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Ca.e f1735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Ca.j f1736d;

    public k(@NotNull Ca.k platformProvider, @NotNull Ca.i remote, @NotNull Ca.e fileStore, @NotNull Ca.j logger) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f1733a = platformProvider;
        this.f1734b = remote;
        this.f1735c = fileStore;
        this.f1736d = logger;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull p077ed.c cVar) {
        f fVar;
        k kVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f1715d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f1715d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj = fVar.f1713b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f1715d;
        if (i11 != 0) {
            if (i11 == 1) {
                kVar = fVar.f1712a;
                q.b(obj);
            } else if (i11 == 2) {
                kVar = fVar.f1712a;
                q.b(obj);
                fVar.f1712a = null;
                fVar.f1715d = 3;
                if (kVar.c(fVar) == coroutineSingletons) {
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
        fVar.f1712a = this;
        fVar.f1715d = 1;
        if (c(fVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        kVar = this;
        long jS = kVar.f1733a.getF8022v();
        fVar.f1712a = kVar;
        fVar.f1715d = 2;
        if (P.a(jS, fVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        fVar.f1712a = null;
        fVar.f1715d = 3;
        if (kVar.c(fVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p077ed.c cVar) {
        g gVar;
        k kVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f1719d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f1719d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objB = gVar.f1717b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f1719d;
        try {
            if (i11 == 0) {
                q.b(objB);
                long jS = this.f1733a.getF8022v();
                try {
                    Ca.e eVar = this.f1735c;
                    gVar.f1716a = this;
                    gVar.f1719d = 1;
                    objB = eVar.b(jS, gVar);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    kVar = this;
                } catch (Exception e10) {
                    e = e10;
                    kVar = this;
                    kVar.f1736d.a("LogCrashUploader: failed to purge unrecognized files: " + e.getMessage());
                    return Unit.f31176a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = gVar.f1716a;
                try {
                    q.b(objB);
                } catch (Exception e11) {
                    e = e11;
                    kVar.f1736d.a("LogCrashUploader: failed to purge unrecognized files: " + e.getMessage());
                    return Unit.f31176a;
                }
            }
            int iIntValue = ((Number) objB).intValue();
            if (iIntValue > 0) {
                kVar.f1736d.c("LogCrashUploader: purged " + iIntValue + " unrecognized/legacy crash file(s)");
            } else {
                kVar.f1736d.b("LogCrashUploader: no unrecognized/legacy crash files to purge");
            }
            return Unit.f31176a;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x014f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0167 -> B:47:0x016a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(p077ed.c r15) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ea.k.c(ed.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object d(@NotNull p077ed.c cVar) throws Throwable {
        j jVar;
        k kVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f1732d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f1732d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f1730b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f1732d;
        if (i11 == 0) {
            q.b(obj);
            Ca.k kVar2 = this.f1733a;
            String strE = kVar2.e();
            boolean zF = kVar2.f();
            Ca.j jVar2 = this.f1736d;
            if (!zF || strE == null || strE.equals("NONE")) {
                jVar2.c("LogCrashUploader: remote logging disabled (enabled: " + zF + ", level: " + strE + ')');
                jVar.f1732d = 1;
                if (b(jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            jVar2.c("LogCrashUploader: starting");
            jVar2.b("LogCrashUploader: path=" + kVar2.h() + " minFileAgeMs=" + kVar2.getF8022v() + " level=" + strE);
            try {
                jVar.f1729a = this;
                jVar.f1732d = 2;
                if (a(jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                kVar = this;
                jVar.f1729a = null;
                jVar.f1732d = 3;
                if (kVar.b(jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                th = th;
                kVar = this;
                jVar.f1729a = th;
                jVar.f1732d = 4;
                if (kVar.b(jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                throw th;
            }
        } else {
            if (i11 == 1) {
                q.b(obj);
                return Unit.f31176a;
            }
            if (i11 == 2) {
                kVar = (k) jVar.f1729a;
                try {
                    q.b(obj);
                    jVar.f1729a = null;
                    jVar.f1732d = 3;
                    if (kVar.b(jVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jVar.f1729a = th;
                    jVar.f1732d = 4;
                    if (kVar.b(jVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = (Throwable) jVar.f1729a;
                    q.b(obj);
                    throw th3;
                }
                q.b(obj);
            }
        }
        return Unit.f31176a;
    }
}
