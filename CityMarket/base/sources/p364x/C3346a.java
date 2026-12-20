package p364x;

import androidx.camera.camera2.impl.C1335q0;
import androidx.camera.camera2.impl.Q0;
import kotlin.q;
import p077ed.e;
import p077ed.i;
import p111h0.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;

/* JADX INFO: renamed from: x.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineAdapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C3346a<T> implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f37157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q0 f37158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3347b f37160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37161e;

    /* JADX INFO: renamed from: x.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CoroutineAdapters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "androidx.camera.camera2.adapter.CameraControlAdapter$getCameraCapturePipelineAsync$$inlined$future$1$1", f = "CameraControlAdapter.kt", l = {106, 104}, m = "invokeSuspend", v = 1)
    public static final class C0488a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.a f37162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b.a f37164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Q0 f37165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f37166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C3347b f37167f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f37168g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Q0 f37169h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f37170i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0488a(b.a aVar, p045cd.b bVar, Q0 q10, int i10, C3347b c3347b, int i11) {
            super(2, bVar);
            this.f37164c = aVar;
            this.f37165d = q10;
            this.f37166e = i10;
            this.f37167f = c3347b;
            this.f37168g = i11;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C0488a(this.f37164c, bVar, this.f37165d, this.f37166e, this.f37167f, this.f37168g);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C0488a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            b.a aVar;
            int i10;
            Q0 q10;
            b.a aVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f37163b;
            if (i11 != 0) {
                if (i11 == 1) {
                    int i12 = this.f37170i;
                    q10 = this.f37169h;
                    b.a aVar3 = this.f37162a;
                    q.b(obj);
                    i10 = i12;
                    aVar = aVar3;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b.a aVar4 = this.f37162a;
                    q.b(obj);
                    aVar2 = aVar4;
                }
                aVar2.a(obj);
                return Unit.f31176a;
            }
            q.b(obj);
            C1335q0 c1335q0 = this.f37167f.f37172c;
            aVar = this.f37164c;
            this.f37162a = aVar;
            Q0 q11 = this.f37165d;
            this.f37169h = q11;
            i10 = this.f37166e;
            this.f37170i = i10;
            this.f37163b = 1;
            obj = c1335q0.d(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            q10 = q11;
            int iIntValue = ((Number) obj).intValue();
            this.f37162a = aVar;
            this.f37169h = null;
            this.f37163b = 2;
            obj = q10.a(i10, iIntValue, this.f37168g, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar;
            aVar2.a(obj);
            return Unit.f31176a;
        }
    }

    public C3346a(G g10, Q0 q10, int i10, C3347b c3347b, int i11) {
        this.f37157a = g10;
        this.f37158b = q10;
        this.f37159c = i10;
        this.f37160d = c3347b;
        this.f37161e = i11;
    }

    @Override // h0.b.c
    public final Object f(b.a<T> completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        return C3279g.e(this.f37157a, null, null, new C0488a(completer, null, this.f37158b, this.f37159c, this.f37160d, this.f37161e), 3);
    }
}
