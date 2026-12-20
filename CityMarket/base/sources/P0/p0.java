package P0;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: SimpleActor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LP0/p0;", "T", "", "Lte/G;", "scope", "Lkotlin/Function1;", "", "", "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "Lcd/b;", "consumeMessage", "<init>", "(Lte/G;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p316te.G f5794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<T, p045cd.b<? super Unit>, Object> f5795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p348ve.c f5796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0981b f5797d;

    /* JADX INFO: compiled from: SimpleActor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "ex", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1<Throwable, Unit> f5798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p0<T> f5799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<T, Throwable, Unit> f5800c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Throwable, Unit> function1, p0<T> p0Var, Function2<? super T, ? super Throwable, Unit> function2) {
            super(1);
            this.f5798a = function1;
            this.f5799b = p0Var;
            this.f5800c = function2;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th) {
            Unit unit;
            Throwable th2 = th;
            this.f5798a.invoke(th2);
            p0<T> p0Var = this.f5799b;
            p0Var.f5796c.j(th2, false);
            do {
                Object objD = p0Var.f5796c.D();
                ve.l.b bVar = p348ve.l.f36764b;
                unit = null;
                if (objD instanceof ve.l.c) {
                    objD = null;
                }
                if (objD != null) {
                    this.f5800c.invoke((T) objD, th2);
                    unit = Unit.f31176a;
                }
            } while (unit != null);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p0(@NotNull p316te.G scope, @NotNull Function1<? super Throwable, Unit> onComplete, @NotNull Function2<? super T, ? super Throwable, Unit> onUndeliveredElement, @NotNull Function2<? super T, ? super p045cd.b<? super Unit>, ? extends Object> consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.f5794a = scope;
        this.f5795b = consumeMessage;
        this.f5796c = p348ve.k.a(Integer.MAX_VALUE, null, null, 6);
        this.f5797d = new C0981b(0);
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) scope.getF15310b().j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null) {
            interfaceC3301r0.L(new a(onComplete, this, onUndeliveredElement));
        }
    }
}
