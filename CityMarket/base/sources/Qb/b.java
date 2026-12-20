package Qb;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.d;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: JwtTokenStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.user.internal.jwt.JwtTokenStore$invalidateJwt$2", f = "JwtTokenStore.kt", l = {}, m = "invokeSuspend")
public final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f6329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6330b;

    /* JADX INFO: compiled from: JwtTokenStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lb9/d;", "listener", "", "invoke", "(Lb9/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6331a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, String str) {
            super(1);
            this.f6331a = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(d dVar) {
            Object objA;
            d listener = dVar;
            Intrinsics.checkNotNullParameter(listener, "listener");
            String str = this.f6331a;
            try {
                Result.a aVar = Result.f10350b;
                new p025b9.i(str);
                listener.a();
                objA = Unit.f31176a;
            } catch (Throwable th) {
                Result.a aVar2 = Result.f10350b;
                objA = q.a(th);
            }
            Throwable thB = Result.b(objA);
            if (thB != null) {
                S9.a.i("JwtTokenStore: IUserJwtInvalidatedListener threw for externalId=" + str, thB);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str, p045cd.b<? super b> bVar) {
        super(1, bVar);
        this.f6329a = cVar;
        this.f6330b = str;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new b(this.f6329a, this.f6330b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        c cVar = this.f6329a;
        cVar.f6336e.a(new a(cVar, this.f6330b));
        return Unit.f31176a;
    }
}
