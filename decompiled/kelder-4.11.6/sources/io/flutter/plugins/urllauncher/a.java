package io.flutter.plugins.urllauncher;

import android.content.Context;
import android.content.Intent;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.urllauncher.UrlLauncher;
import io.flutter.plugins.urllauncher.UrlLauncherApi;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements BasicMessageChannel.MessageHandler, UrlLauncher.IntentResolver {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10175S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10176T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f10175S = i5;
        this.f10176T = obj;
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncher.IntentResolver
    public String getHandlerComponentName(Intent intent) {
        String lambda$new$0;
        lambda$new$0 = UrlLauncher.lambda$new$0((Context) this.f10176T, intent);
        return lambda$new$0;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f10175S) {
            case 0:
                UrlLauncherApi.Companion.setUp$lambda$2$lambda$1((UrlLauncherApi) this.f10176T, obj, reply);
                break;
            case 1:
                UrlLauncherApi.Companion.setUp$lambda$4$lambda$3((UrlLauncherApi) this.f10176T, obj, reply);
                break;
            case 2:
                UrlLauncherApi.Companion.setUp$lambda$6$lambda$5((UrlLauncherApi) this.f10176T, obj, reply);
                break;
            case 3:
                UrlLauncherApi.Companion.setUp$lambda$8$lambda$7((UrlLauncherApi) this.f10176T, obj, reply);
                break;
            default:
                UrlLauncherApi.Companion.setUp$lambda$10$lambda$9((UrlLauncherApi) this.f10176T, obj, reply);
                break;
        }
    }
}
