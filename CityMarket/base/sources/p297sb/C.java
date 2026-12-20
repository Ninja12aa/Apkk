package p297sb;

import com.onesignal.common.threading.O;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p316te.G;

/* JADX INFO: compiled from: PushRegistratorHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorHMS$getHMSTokenTask$2", f = "PushRegistratorHMS.kt", l = {77}, m = "invokeSuspend")
public final class C extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f35880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I<String> f35882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f35883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(I<String> i10, A a10, b<? super C> bVar) {
        super(2, bVar);
        this.f35882c = i10;
        this.f35883d = a10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new C(this.f35882c, this.f35883d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((C) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        I<String> i10;
        T t10;
        I<String> i11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = this.f35881b;
        if (i12 == 0) {
            q.b(obj);
            O<String> o10 = this.f35883d.f35872c;
            i10 = this.f35882c;
            if (o10 != null) {
                this.f35880a = i10;
                this.f35881b = 1;
                obj = o10.f25665a.B(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i11 = i10;
            } else {
                t10 = 0;
            }
            i10.f31220a = t10;
            return Unit.f31176a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i11 = this.f35880a;
        q.b(obj);
        i10 = i11;
        t10 = (String) obj;
        i10.f31220a = t10;
        return Unit.f31176a;
    }
}
