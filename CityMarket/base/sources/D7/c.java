package D7;

import P0.InterfaceC0992l;
import kotlin.q;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LT0/f;", "<anonymous>", "(Lte/G;)LT0/f;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", l = {220}, m = "invokeSuspend", v = 1)
public final class c extends i implements Function2<G, p045cd.b<? super T0.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1<T0.b, Unit> f1157c;

    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT0/b;", "it", "", "<anonymous>", "(LT0/b;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f1158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1<T0.b, Unit> f1159b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T0.b, Unit> function1, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f1159b = function1;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(this.f1159b, bVar);
            aVar.f1158a = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
            return ((a) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            this.f1159b.invoke((T0.b) this.f1158a);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(g gVar, Function1<? super T0.b, Unit> function1, p045cd.b<? super c> bVar) {
        super(2, bVar);
        this.f1156b = gVar;
        this.f1157c = function1;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new c(this.f1156b, this.f1157c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super T0.f> bVar) {
        return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1155a;
        g gVar = this.f1156b;
        try {
            if (i10 == 0) {
                q.b(obj);
                Boolean bool = gVar.f1175b.get();
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.a(bool, bool2)) {
                    throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                }
                gVar.f1175b.set(bool2);
                InterfaceC0992l<T0.f> interfaceC0992l = gVar.f1176c;
                a aVar = new a(this.f1157c, null);
                this.f1155a = 1;
                obj = T0.i.a(interfaceC0992l, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            T0.f fVar = (T0.f) obj;
            gVar.f1175b.set(Boolean.FALSE);
            return fVar;
        } catch (Throwable th) {
            gVar.f1175b.set(Boolean.FALSE);
            throw th;
        }
    }
}
