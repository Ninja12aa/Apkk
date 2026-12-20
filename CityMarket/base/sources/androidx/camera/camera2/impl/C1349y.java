package androidx.camera.camera2.impl;

import N.InterfaceC0906l;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3273d;
import p316te.C3279g;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/camera2/impl/y;", "LN/l;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1349y implements InterfaceC0906l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12400d;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.y$a */
    /* JADX INFO: compiled from: CoroutineAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements h0.b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p316te.G f12401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CapturePipelineImpl f12402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f12404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f12405e;

        /* JADX INFO: renamed from: androidx.camera.camera2.impl.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineAdapters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
        @p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$getCameraCapturePipeline$2$invokePostCapture$$inlined$future$1$1", f = "CapturePipeline.kt", l = {104, 111}, m = "invokeSuspend", v = 1)
        public static final class C0162a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public h0.b.a f12406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f12407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h0.b.a f12408c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ CapturePipelineImpl f12409d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f12410e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f12411f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f12412g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0162a(h0.b.a aVar, p045cd.b bVar, CapturePipelineImpl capturePipelineImpl, int i10, int i11, int i12) {
                super(2, bVar);
                this.f12408c = aVar;
                this.f12409d = capturePipelineImpl;
                this.f12410e = i10;
                this.f12411f = i11;
                this.f12412g = i12;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                return new C0162a(this.f12408c, bVar, this.f12409d, this.f12410e, this.f12411f, this.f12412g);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
                return ((C0162a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) throws Exception {
                h0.b.a aVar;
                h0.b.a aVar2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12407b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        aVar = this.f12406a;
                        kotlin.q.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = this.f12406a;
                        kotlin.q.b(obj);
                    }
                    aVar2.a(null);
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
                List listC = C2979o.c(CapturePipelineImpl.PipelineTask.POST_CAPTURE);
                h0.b.a aVar3 = this.f12408c;
                this.f12406a = aVar3;
                this.f12407b = 1;
                Object objJ = this.f12409d.j(listC, this.f12410e, this.f12411f, this.f12412g, null, this);
                if (objJ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = aVar3;
                obj = objJ;
                this.f12406a = aVar;
                this.f12407b = 2;
                if (C3273d.b((Collection) obj, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = aVar;
                aVar2.a(null);
                return Unit.f31176a;
            }
        }

        public a(p316te.G g10, CapturePipelineImpl capturePipelineImpl, int i10, int i11, int i12) {
            this.f12401a = g10;
            this.f12402b = capturePipelineImpl;
            this.f12403c = i10;
            this.f12404d = i11;
            this.f12405e = i12;
        }

        @Override // h0.b.c
        public final Object f(h0.b.a<T> completer) {
            Intrinsics.checkNotNullParameter(completer, "completer");
            return C3279g.e(this.f12401a, null, null, new C0162a(completer, null, this.f12402b, this.f12403c, this.f12404d, this.f12405e), 3);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.y$b */
    /* JADX INFO: compiled from: CoroutineAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements h0.b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p316te.G f12413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CapturePipelineImpl f12414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f12416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f12417e;

        /* JADX INFO: renamed from: androidx.camera.camera2.impl.y$b$a */
        /* JADX INFO: compiled from: CoroutineAdapters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
        @p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$getCameraCapturePipeline$2$invokePreCapture$$inlined$future$1$1", f = "CapturePipeline.kt", l = {104, 111}, m = "invokeSuspend", v = 1)
        public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public h0.b.a f12418a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f12419b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h0.b.a f12420c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ CapturePipelineImpl f12421d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f12422e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f12423f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f12424g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h0.b.a aVar, p045cd.b bVar, CapturePipelineImpl capturePipelineImpl, int i10, int i11, int i12) {
                super(2, bVar);
                this.f12420c = aVar;
                this.f12421d = capturePipelineImpl;
                this.f12422e = i10;
                this.f12423f = i11;
                this.f12424g = i12;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                return new a(this.f12420c, bVar, this.f12421d, this.f12422e, this.f12423f, this.f12424g);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
                return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) throws Exception {
                h0.b.a aVar;
                h0.b.a aVar2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12419b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        aVar = this.f12418a;
                        kotlin.q.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = this.f12418a;
                        kotlin.q.b(obj);
                    }
                    aVar2.a(null);
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
                List listC = C2979o.c(CapturePipelineImpl.PipelineTask.PRE_CAPTURE);
                h0.b.a aVar3 = this.f12420c;
                this.f12418a = aVar3;
                this.f12419b = 1;
                Object objJ = this.f12421d.j(listC, this.f12422e, this.f12423f, this.f12424g, null, this);
                if (objJ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = aVar3;
                obj = objJ;
                this.f12418a = aVar;
                this.f12419b = 2;
                if (C3273d.b((Collection) obj, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = aVar;
                aVar2.a(null);
                return Unit.f31176a;
            }
        }

        public b(p316te.G g10, CapturePipelineImpl capturePipelineImpl, int i10, int i11, int i12) {
            this.f12413a = g10;
            this.f12414b = capturePipelineImpl;
            this.f12415c = i10;
            this.f12416d = i11;
            this.f12417e = i12;
        }

        @Override // h0.b.c
        public final Object f(h0.b.a<T> completer) {
            Intrinsics.checkNotNullParameter(completer, "completer");
            return C3279g.e(this.f12413a, null, null, new a(completer, null, this.f12414b, this.f12415c, this.f12416d, this.f12417e), 3);
        }
    }

    public C1349y(CapturePipelineImpl capturePipelineImpl, int i10, int i11, int i12) {
        this.f12397a = capturePipelineImpl;
        this.f12398b = i10;
        this.f12399c = i11;
        this.f12400d = i12;
    }

    @Override // N.InterfaceC0906l
    public final ListenableFuture<Void> a() {
        CapturePipelineImpl capturePipelineImpl = this.f12397a;
        h0.b.d dVarA = p111h0.b.a(new b(capturePipelineImpl.f11714e.f12270a, capturePipelineImpl, this.f12398b, this.f12399c, this.f12400d));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        return dVarA;
    }

    @Override // N.InterfaceC0906l
    public final ListenableFuture<Void> b() {
        CapturePipelineImpl capturePipelineImpl = this.f12397a;
        h0.b.d dVarA = p111h0.b.a(new a(capturePipelineImpl.f11714e.f12270a, capturePipelineImpl, this.f12398b, this.f12399c, this.f12400d));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        return dVarA;
    }
}
