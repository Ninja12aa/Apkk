package io.flutter.plugins.googlemaps;

import F4.p;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.googlemaps.MapsApi;
import io.flutter.plugins.googlemaps.MapsInitializerApi;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10140S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f10141T;

    public /* synthetic */ d(BasicMessageChannel.Reply reply, int i5) {
        this.f10140S = i5;
        this.f10141T = reply;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p up$lambda$50$lambda$49$lambda$48;
        p up$lambda$3$lambda$2$lambda$1;
        p up$lambda$3$lambda$2$lambda$12;
        switch (this.f10140S) {
            case 0:
                up$lambda$50$lambda$49$lambda$48 = MapsApi.Companion.setUp$lambda$50$lambda$49$lambda$48(this.f10141T, (F4.j) obj);
                return up$lambda$50$lambda$49$lambda$48;
            case 1:
                up$lambda$3$lambda$2$lambda$1 = MapsApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f10141T, (F4.j) obj);
                return up$lambda$3$lambda$2$lambda$1;
            default:
                up$lambda$3$lambda$2$lambda$12 = MapsInitializerApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f10141T, (F4.j) obj);
                return up$lambda$3$lambda$2$lambda$12;
        }
    }
}
