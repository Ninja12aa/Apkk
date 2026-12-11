package w1;

import io.flutter.plugin.common.EventChannel;

/* renamed from: w1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1841a implements EventChannel.StreamHandler {

    /* renamed from: S, reason: collision with root package name */
    public EventChannel.EventSink f12379S;

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        EventChannel.EventSink eventSink = this.f12379S;
        if (eventSink != null) {
            if (eventSink != null) {
                eventSink.endOfStream();
            }
            this.f12379S = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f12379S = eventSink;
    }
}
