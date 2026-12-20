package F3;

import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONObject;
import p051d3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u000128\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002j\u0002`\nJ\u001c\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001c\u0010\u0015\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0082\u0004R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"com/emarsys/emarsys_sdk/ui/InlineInAppView$createOnAppEventChannel$onAppEventHandler$1", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEvents", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEvents", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "arguments", "", "onCancel", "invoke", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements EventChannel.StreamHandler, Function2<String, JSONObject, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventChannel.EventSink f1989a;

    @Override // p174kotlin.jvm.functions.Function2
    public final Unit invoke(String str, JSONObject jSONObject) {
        String str2 = str;
        JSONObject json = jSONObject;
        Intrinsics.checkNotNullParameter(json, "json");
        EventChannel.EventSink eventSink = this.f1989a;
        if (eventSink != null) {
            eventSink.success(I.h(new Pair(Constants.NAME, str2), new Pair("payload", g.g(json))));
        }
        return Unit.f31176a;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        this.f1989a = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        this.f1989a = events;
    }
}
