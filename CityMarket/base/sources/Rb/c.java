package Rb;

import Sb.f;
import com.onesignal.common.threading.F;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.d;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: RecoverFromDroppedLoginBug.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LRb/c;", "LM9/b;", "LE9/c;", "_operationRepo", "LPb/b;", "_identityModelStore", "Lt9/b;", "_configModelStore", "<init>", "(LE9/c;LPb/b;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements M9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E9.c f6534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f6535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f6536c;

    /* JADX INFO: compiled from: RecoverFromDroppedLoginBug.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.user.internal.migrations.RecoverFromDroppedLoginBug$start$1", f = "RecoverFromDroppedLoginBug.kt", l = {37}, m = "invokeSuspend")
    public static final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6537a;

        public a(p045cd.b<? super a> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return c.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6537a;
            c cVar = c.this;
            if (i10 == 0) {
                q.b(obj);
                E9.c cVar2 = cVar.f6534a;
                this.f6537a = 1;
                if (cVar2.e(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            Pb.b bVar = cVar.f6535b;
            String externalId = bVar.f().getExternalId();
            String onesignalId = bVar.f().getOnesignalId();
            if (externalId != null) {
                d.f16542a.getClass();
                if (d.b(onesignalId)) {
                    p174kotlin.reflect.c cVarB = J.f31221a.b(f.class);
                    E9.c cVar3 = cVar.f6534a;
                    if (!cVar3.d(cVarB)) {
                        StringBuilder sb2 = new StringBuilder("User with externalId:");
                        Pb.b bVar2 = cVar.f6535b;
                        sb2.append(bVar2.f().getExternalId());
                        sb2.append(" was in a bad state, causing it to not update on OneSignal's backend! We are recovering and replaying all unsent operations now.");
                        S9.a.i(sb2.toString(), null);
                        cVar3.b(new f(cVar.f6536c.f().getAppId(), bVar2.f().getOnesignalId(), bVar2.f().getExternalId(), null, null, 16, null), false);
                    }
                }
            }
            return Unit.f31176a;
        }
    }

    public c(@NotNull E9.c _operationRepo, @NotNull Pb.b _identityModelStore, @NotNull p311t9.b _configModelStore) {
        Intrinsics.checkNotNullParameter(_operationRepo, "_operationRepo");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f6534a = _operationRepo;
        this.f6535b = _identityModelStore;
        this.f6536c = _configModelStore;
    }

    @Override // M9.b
    public final void start() {
        F.g(new a(null));
    }
}
