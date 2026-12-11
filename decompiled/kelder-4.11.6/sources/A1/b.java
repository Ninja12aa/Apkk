package A1;

import io.flutter.plugin.common.EventChannel;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements EventChannel.StreamHandler, a {

    /* renamed from: S, reason: collision with root package name */
    public EventChannel.EventSink f25S;

    @Override // A1.a
    public final void a(int i5) {
        EventChannel.EventSink eventSink = this.f25S;
        if (eventSink == null) {
            return;
        }
        if (i5 == 0) {
            l.c(eventSink);
            eventSink.success("PORTRAIT_UP");
            return;
        }
        if (i5 == 90) {
            l.c(eventSink);
            eventSink.success("LANDSCAPE_LEFT");
        } else if (i5 == 180) {
            l.c(eventSink);
            eventSink.success("PORTRAIT_DOWN");
        } else {
            if (i5 != 270) {
                return;
            }
            l.c(eventSink);
            eventSink.success("LANDSCAPE_RIGHT");
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        EventChannel.EventSink eventSink = this.f25S;
        if (eventSink != null) {
            eventSink.endOfStream();
        }
        this.f25S = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        l.f(arguments, "arguments");
        l.f(events, "events");
        this.f25S = events;
    }
}
