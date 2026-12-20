package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;

/* JADX INFO: renamed from: io.flutter.plugins.googlemaps.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2865r implements BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29040b;

    public /* synthetic */ C2865r(Object obj, int i10) {
        this.f29039a = i10;
        this.f29040b = obj;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f29039a) {
            case 0:
                MapsInspectorApi.Companion.setUp$lambda$5$0((MapsInspectorApi) this.f29040b, obj, reply);
                break;
            case 1:
                MapsInspectorApi.Companion.setUp$lambda$8$0((MapsInspectorApi) this.f29040b, obj, reply);
                break;
            case 2:
                MapsInspectorApi.Companion.setUp$lambda$10$0((MapsInspectorApi) this.f29040b, obj, reply);
                break;
            case 3:
                MapsInspectorApi.Companion.setUp$lambda$13$0((MapsInspectorApi) this.f29040b, obj, reply);
                break;
            case 4:
                MapsInspectorApi.Companion.setUp$lambda$1$0((MapsInspectorApi) this.f29040b, obj, reply);
                break;
            default:
                MapsInitializerApi.Companion.setUp$lambda$0$0((MapsInitializerApi) this.f29040b, obj, reply);
                break;
        }
    }
}
