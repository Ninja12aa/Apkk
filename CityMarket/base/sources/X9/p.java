package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$fetchMessagesWhenConditionIsMet$1", f = "InAppMessagesManager.kt", l = {320, 321, 324}, m = "invokeSuspend")
public final class p extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f9698b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, p045cd.b<? super p> bVar) {
        super(1, bVar);
        this.f9698b = uVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new p(this.f9698b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((p) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[RETURN] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        p057d9.b bVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f9697a;
        u uVar = this.f9698b;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else if (i10 == 2) {
                kotlin.q.b(obj);
                bVar = (p057d9.b) obj;
                if (bVar != null) {
                    this.f9697a = 3;
                    if (u.F(uVar, bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        p057d9.a aVar = new p057d9.a(uVar.f9733e.b());
        this.f9697a = 1;
        obj = uVar.f9747s.b(aVar, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.f9697a = 2;
        obj = ((InterfaceC3302s) obj).E(this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        bVar = (p057d9.b) obj;
        if (bVar != null) {
            this.f9697a = 3;
            if (u.F(uVar, bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
