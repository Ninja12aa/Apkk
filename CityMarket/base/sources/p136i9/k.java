package p136i9;

import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SingletonModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Li9/k;", "Li9/g;", "TModel", "Li9/d;", "Li9/c;", "Li9/i;", "store", "<init>", "(Li9/i;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class k<TModel extends g> implements d<TModel>, c<TModel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<TModel> f28834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p104g9.b<e<TModel>> f28835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f28836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f28837d;

    /* JADX INFO: compiled from: SingletonModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/e;", "it", "", "invoke", "(Li9/e;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<e<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f28838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28839b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, String str) {
            super(1);
            this.f28838a = hVar;
            this.f28839b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            e it = (e) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a(this.f28838a, this.f28839b);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SingletonModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/e;", "it", "", "invoke", "(Li9/e;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<e<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TModel f28840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28841b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TModel tmodel, String str) {
            super(1);
            this.f28840a = tmodel;
            this.f28841b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            e it = (e) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.j(this.f28840a, this.f28841b);
            return Unit.f31176a;
        }
    }

    public k(@NotNull i<TModel> store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.f28834a = store;
        this.f28835b = new p104g9.b<>();
        this.f28836c = "-singleton-";
        this.f28837d = new Object();
        store.getClass();
        Intrinsics.checkNotNullParameter(this, "handler");
        store.f28822c.q(this);
    }

    @Override // p136i9.c
    public final void D(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // p136i9.c
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f28835b.a(new a(args, tag));
    }

    @NotNull
    public final TModel f() {
        synchronized (this) {
            TModel tmodel = (TModel) this.f28834a.n(this.f28836c);
            if (tmodel != null) {
                return tmodel;
            }
            TModel tmodelS = this.f28834a.s(null);
            if (tmodelS != null) {
                tmodelS.W(this.f28836c);
                this.f28834a.F(tmodelS, "NORMAL");
                return tmodelS;
            }
            throw new Exception("Unable to initialize model from store " + this.f28834a);
        }
    }

    public final void l(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (this.f28837d) {
            g gVarF = f();
            gVarF.R(model, this.f28836c);
            this.f28834a.D();
            this.f28835b.a(new b(gVarF, tag));
            Unit unit = Unit.f31176a;
        }
    }

    @Override // p104g9.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void q(@NotNull e<TModel> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f28835b.q(handler);
    }

    @Override // p104g9.d
    public final void t(Object obj) {
        e<TModel> handler = (e) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f28835b.t(handler);
    }

    @Override // p136i9.c
    public final void u(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
