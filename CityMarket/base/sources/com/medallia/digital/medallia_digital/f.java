package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f23101b;

    public /* synthetic */ f(BasicMessageChannel.Reply reply, int i10) {
        this.f23100a = i10;
        this.f23101b = reply;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23100a) {
            case 0:
                return MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0$0(this.f23101b, (Result) obj);
            case 1:
                return MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0$0(this.f23101b, (Result) obj);
            case 2:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0$0(this.f23101b, (Result) obj);
            case 3:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0$0(this.f23101b, (Result) obj);
            case 4:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0$0(this.f23101b, (Result) obj);
            case 5:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0$0(this.f23101b, (Result) obj);
            case 6:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0$0(this.f23101b, (Result) obj);
            case 7:
                return FirebaseCoreHostApi.Companion.setUp$lambda$1$0$0(this.f23101b, (Result) obj);
            case 8:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0$0(this.f23101b, (Result) obj);
            case 9:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0$0(this.f23101b, (Result) obj);
            case 10:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0$0(this.f23101b, (Result) obj);
            default:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0$0(this.f23101b, (Result) obj);
        }
    }
}
