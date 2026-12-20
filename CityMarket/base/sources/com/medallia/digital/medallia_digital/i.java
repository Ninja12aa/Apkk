package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.googlemaps.MapsCallbackApi;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f23108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23109c;

    public /* synthetic */ i(Function1 function1, String str, int i10) {
        this.f23107a = i10;
        this.f23108b = function1;
        this.f23109c = str;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f23107a) {
            case 0:
                MedalliaFormCallback.formDidLinkSelect$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 1:
                MedalliaFormCallback.formDidThankYouPrompt$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 2:
                MedalliaFormCallback.codeFormDidReady$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 3:
                MedalliaInterceptCallback.interceptDidDecline$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 4:
                MedalliaInterceptCallback.interceptDidDisplay$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 5:
                MapsCallbackApi.onInfoWindowTap$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 6:
                MapsCallbackApi.onMarkerDrag$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 7:
                MapsCallbackApi.onCameraMoveStarted$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            case 8:
                MapsCallbackApi.onCameraIdle$lambda$0(this.f23108b, this.f23109c, obj);
                break;
            default:
                MapsCallbackApi.onCircleTap$lambda$0(this.f23108b, this.f23109c, obj);
                break;
        }
    }
}
