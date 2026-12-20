package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f29032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29033c;

    public /* synthetic */ m(Function1 function1, String str, int i10) {
        this.f29031a = i10;
        this.f29032b = function1;
        this.f29033c = str;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f29031a) {
            case 0:
                MapsCallbackApi.onMarkerDragEnd$lambda$0(this.f29032b, this.f29033c, obj);
                break;
            case 1:
                MapsCallbackApi.onPolylineTap$lambda$0(this.f29032b, this.f29033c, obj);
                break;
            case 2:
                MapsCallbackApi.onGroundOverlayTap$lambda$0(this.f29032b, this.f29033c, obj);
                break;
            case 3:
                MapsCallbackApi.getTileOverlayTile$lambda$0(this.f29032b, this.f29033c, obj);
                break;
            case 4:
                MapsCallbackApi.onMarkerDragStart$lambda$0(this.f29032b, this.f29033c, obj);
                break;
            default:
                MapsCallbackApi.onPolygonTap$lambda$0(this.f29032b, this.f29033c, obj);
                break;
        }
    }
}
