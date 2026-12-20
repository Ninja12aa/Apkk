package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f23093b;

    public /* synthetic */ b(BasicMessageChannel.Reply reply, int i10) {
        this.f23092a = i10;
        this.f23093b = reply;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23092a) {
            case 0:
                return MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0$0(this.f23093b, (Result) obj);
            case 1:
                return MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0$0(this.f23093b, (Result) obj);
            case 2:
                return MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0$0(this.f23093b, (Result) obj);
            case 3:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0$0(this.f23093b, (Result) obj);
            case 4:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0$0(this.f23093b, (Result) obj);
            case 5:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0$0(this.f23093b, (Result) obj);
            case 6:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0$0(this.f23093b, (Result) obj);
            case 7:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0$0(this.f23093b, (Result) obj);
            case 8:
                return FirebaseAppHostApi.Companion.setUp$lambda$2$0$0(this.f23093b, (Result) obj);
            case 9:
                return FirebaseCoreHostApi.Companion.setUp$lambda$0$0$0(this.f23093b, (Result) obj);
            case 10:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0$0(this.f23093b, (Result) obj);
            case 11:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0$0(this.f23093b, (Result) obj);
            case 12:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0$0(this.f23093b, (Result) obj);
            default:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0$0(this.f23093b, (Result) obj);
        }
    }
}
