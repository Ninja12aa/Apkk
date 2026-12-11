package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements BasicMessageChannel.Reply {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4.l f10146b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10147c;

    public /* synthetic */ g(R4.l lVar, String str, int i5) {
        this.f10145a = i5;
        this.f10146b = lVar;
        this.f10147c = str;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f10145a) {
            case 0:
                MapsCallbackApi.onMarkerTap$lambda$5(this.f10146b, this.f10147c, obj);
                break;
            case 1:
                MapsCallbackApi.onMarkerDragEnd$lambda$8(this.f10146b, this.f10147c, obj);
                break;
            case 2:
                MapsCallbackApi.onCameraMove$lambda$1(this.f10146b, this.f10147c, obj);
                break;
            case 3:
                MapsCallbackApi.onPolylineTap$lambda$13(this.f10146b, this.f10147c, obj);
                break;
            case 4:
                MapsCallbackApi.onLongPress$lambda$4(this.f10146b, this.f10147c, obj);
                break;
            case 5:
                MapsCallbackApi.onMarkerDrag$lambda$7(this.f10146b, this.f10147c, obj);
                break;
            case 6:
                MapsCallbackApi.onGroundOverlayTap$lambda$14(this.f10146b, this.f10147c, obj);
                break;
            case 7:
                MapsCallbackApi.onCameraMoveStarted$lambda$0(this.f10146b, this.f10147c, obj);
                break;
            case 8:
                MapsCallbackApi.getTileOverlayTile$lambda$15(this.f10146b, this.f10147c, obj);
                break;
            case 9:
                MapsCallbackApi.onTap$lambda$3(this.f10146b, this.f10147c, obj);
                break;
            case 10:
                MapsCallbackApi.onCameraIdle$lambda$2(this.f10146b, this.f10147c, obj);
                break;
            case 11:
                MapsCallbackApi.onMarkerDragStart$lambda$6(this.f10146b, this.f10147c, obj);
                break;
            case 12:
                MapsCallbackApi.onClusterTap$lambda$11(this.f10146b, this.f10147c, obj);
                break;
            case 13:
                MapsCallbackApi.onCircleTap$lambda$10(this.f10146b, this.f10147c, obj);
                break;
            case 14:
                MapsCallbackApi.onPolygonTap$lambda$12(this.f10146b, this.f10147c, obj);
                break;
            default:
                MapsCallbackApi.onInfoWindowTap$lambda$9(this.f10146b, this.f10147c, obj);
                break;
        }
    }
}
