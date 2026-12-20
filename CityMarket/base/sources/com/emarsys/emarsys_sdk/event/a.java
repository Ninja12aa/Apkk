package com.emarsys.emarsys_sdk.event;

import android.content.Context;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.json.JSONObject;
import p051d3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0016R.\u0010\u0003\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"com/emarsys/emarsys_sdk/event/EventHandlerFactory$create$handler$1", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "cache", "", "Lkotlin/Pair;", "", "Lorg/json/JSONObject;", "getCache", "()Ljava/util/List;", "setCache", "(Ljava/util/List;)V", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEvents", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEvents", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "", "arguments", "", "onCancel", "handleEvent", "context", "Landroid/content/Context;", Constants.EVENT_NAME, "payload", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements EventChannel.StreamHandler, P3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17003a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventChannel.EventSink f17004b;

    @Override // P3.a
    public final void a(Context context, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventChannel.EventSink eventSink = this.f17004b;
        if (eventSink == null) {
            this.f17003a.add(new Pair(eventName, jSONObject));
            return;
        }
        Pair pair = new Pair(Constants.NAME, eventName);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        eventSink.success(I.h(pair, new Pair("payload", g.g(jSONObject))));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        this.f17004b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        this.f17004b = events;
        ArrayList<Pair> arrayList = this.f17003a;
        for (Pair pair : arrayList) {
            EventChannel.EventSink eventSink = this.f17004b;
            if (eventSink != null) {
                Pair pair2 = new Pair(Constants.NAME, pair.f31174a);
                JSONObject jSONObject = (JSONObject) pair.f31175b;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                eventSink.success(I.h(pair2, new Pair("payload", g.g(jSONObject))));
            }
        }
        arrayList.clear();
    }
}
