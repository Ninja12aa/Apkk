package D7;

import P0.InterfaceC0992l;
import kotlin.q;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LT0/f;", "<anonymous>", "(Lte/G;)LT0/f;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", l = {145}, m = "invokeSuspend", v = 1)
public final class f extends i implements Function2<G, p045cd.b<? super T0.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0.f.a<Object> f1168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1169d;

    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT0/b;", "it", "", "<anonymous>", "(LT0/b;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f1170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.f.a<Object> f1171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1172c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T0.f.a<Object> aVar, Object obj, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f1171b = aVar;
            this.f1172c = obj;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(this.f1171b, this.f1172c, bVar);
            aVar.f1170a = obj;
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
            ((T0.b) this.f1170a).e(this.f1171b, this.f1172c);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, T0.f.a<Object> aVar, Object obj, p045cd.b<? super f> bVar) {
        super(2, bVar);
        this.f1167b = gVar;
        this.f1168c = aVar;
        this.f1169d = obj;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new f(this.f1167b, this.f1168c, this.f1169d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super T0.f> bVar) {
        return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1166a;
        if (i10 == 0) {
            q.b(obj);
            InterfaceC0992l<T0.f> interfaceC0992l = this.f1167b.f1176c;
            a aVar = new a(this.f1168c, this.f1169d, null);
            this.f1166a = 1;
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
        return obj;
    }
}
