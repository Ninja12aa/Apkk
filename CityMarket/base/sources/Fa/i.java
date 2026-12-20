package Fa;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogTelemetryCrashImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LFa/i;", "LCa/h;", "LCa/e;", "fileStore", "LDa/d;", "topLevelFields", "LDa/b;", "perEventFields", "<init>", "(LCa/e;LDa/d;LDa/b;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i implements Ca.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.e f2233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Da.d f2234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Da.b f2235c;

    /* JADX INFO: compiled from: LogTelemetryCrashImpl.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryCrashImpl", f = "LogTelemetryCrashImpl.kt", l = {29}, m = "emit")
    public static final class a extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f2236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ca.o f2237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f2238c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2240e;

        public a(p045cd.b<? super a> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f2238c = obj;
            this.f2240e |= Integer.MIN_VALUE;
            return i.this.c(null, this);
        }
    }

    public i(@NotNull Ca.e fileStore, @NotNull Da.d topLevelFields, @NotNull Da.b perEventFields) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(topLevelFields, "topLevelFields");
        Intrinsics.checkNotNullParameter(perEventFields, "perEventFields");
        this.f2233a = fileStore;
        this.f2234b = topLevelFields;
        this.f2235c = perEventFields;
    }

    @Override // Ca.g
    @Nullable
    public final Unit b() {
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Ca.g
    @Nullable
    public final Object c(@NotNull Ca.o oVar, @NotNull p045cd.b<? super Unit> bVar) {
        a aVar;
        i iVar;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f2240e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f2240e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object objA = aVar.f2238c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f2240e;
        if (i11 == 0) {
            q.b(objA);
            aVar.f2236a = this;
            aVar.f2237b = oVar;
            aVar.f2240e = 1;
            objA = this.f2234b.a(aVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            iVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = aVar.f2237b;
            iVar = aVar.f2236a;
            q.b(objA);
        }
        Map map = (Map) objA;
        LinkedHashMap linkedHashMapJ = I.j(iVar.f2235c.a(), oVar.f1019c);
        Long l9 = oVar.f1021e;
        Ga.a aVar2 = new Ga.a(oVar.f1017a, oVar.f1018b, linkedHashMapJ, l9 != null ? l9.longValue() : System.currentTimeMillis() * 1000000, oVar.f1020d);
        Ga.d dVar = Ga.d.f2435a;
        List listC = C2979o.c(aVar2);
        dVar.getClass();
        if (iVar.f2233a.c(Ga.d.a(map, listC))) {
            return Unit.f31176a;
        }
        throw new IllegalStateException("ILogFileStore.save returned false");
    }
}
