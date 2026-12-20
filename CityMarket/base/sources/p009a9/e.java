package p009a9;

import io.flutter.plugin.common.EventChannel;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FilePickerPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/mr/flutter/plugin/filepicker/FilePickerPlugin$setup$1$1", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "onListen", "", "arguments", "", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onCancel", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f10637a;

    public e(c cVar) {
        this.f10637a = cVar;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        this.f10637a.f10625h = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, EventChannel.EventSink events) {
        this.f10637a.f10625h = events;
    }
}
