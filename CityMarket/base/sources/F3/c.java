package F3;

import io.flutter.plugin.common.EventChannel;
import kotlin.q;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.X;
import p395ye.s;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"com/emarsys/emarsys_sdk/ui/InlineInAppView$createOnCompletedChannel$onCompletedHandler$1", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lcom/emarsys/core/api/result/CompletionListener;", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEvents", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEvents", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "", "arguments", "", "onCancel", "onCompleted", "errorCause", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class c implements EventChannel.StreamHandler, p304t2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventChannel.EventSink f1991a;

    /* JADX INFO: compiled from: InlineInAppView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.emarsys.emarsys_sdk.ui.InlineInAppView$createOnCompletedChannel$onCompletedHandler$1$onCompleted$1", f = "InlineInAppView.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f1992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f1993b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th, c cVar, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f1992a = th;
            this.f1993b = cVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f1992a, this.f1993b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            c cVar = this.f1993b;
            Throwable th = this.f1992a;
            if (th != null) {
                EventChannel.EventSink eventSink = cVar.f1991a;
                if (eventSink != null) {
                    eventSink.error("500", th.getMessage(), th);
                }
            } else {
                EventChannel.EventSink eventSink2 = cVar.f1991a;
                if (eventSink2 != null) {
                    eventSink2.success(I.f());
                }
            }
            return Unit.f31176a;
        }
    }

    @Override // p304t2.a
    public final void a(Throwable th) {
        Ae.b bVar = X.f36277a;
        C3279g.e(H.a(s.f38119a), null, null, new a(th, this, null), 3);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        this.f1991a = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        this.f1991a = events;
    }
}
