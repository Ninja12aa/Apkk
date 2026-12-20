package F3;

import io.flutter.plugin.common.EventChannel;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000f\u001a\u00020\u0003H\u0096\u0082\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"com/emarsys/emarsys_sdk/ui/InlineInAppView$createOnCloseEventChannel$onCloseHandler$1", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lkotlin/Function0;", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEvents", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEvents", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "arguments", "", "onCancel", "invoke", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements EventChannel.StreamHandler, Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventChannel.EventSink f1990a;

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        EventChannel.EventSink eventSink = this.f1990a;
        if (eventSink != null) {
            eventSink.success(I.f());
        }
        return Unit.f31176a;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        this.f1990a = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        this.f1990a = events;
    }
}
