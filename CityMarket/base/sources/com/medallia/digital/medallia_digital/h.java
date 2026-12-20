package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.googlemaps.MapsCallbackApi;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f23105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23106c;

    public /* synthetic */ h(Function1 function1, String str, int i10) {
        this.f23104a = i10;
        this.f23105b = function1;
        this.f23106c = str;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f23104a) {
            case 0:
                MedalliaFormCallback.formDidBlockExternalUrl$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 1:
                MedalliaFormCallback.formDidDismiss$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 2:
                MedalliaInterceptCallback.interceptDidAccept$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 3:
                MedalliaInterceptCallback.interceptDidClose$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 4:
                MapsCallbackApi.onCameraMove$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 5:
                MapsCallbackApi.onLongPress$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 6:
                MapsCallbackApi.onMarkerTap$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            case 7:
                MapsCallbackApi.onTap$lambda$0(this.f23105b, this.f23106c, obj);
                break;
            default:
                MapsCallbackApi.onClusterTap$lambda$0(this.f23105b, this.f23106c, obj);
                break;
        }
    }
}
