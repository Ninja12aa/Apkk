package com.google.firebase.crashlytics.internal.concurrency;

import V4.e;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.sessions.SessionData;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.analytics.GeneratedAndroidFirebaseAnalyticsPigeonCodec;
import io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi;
import io.flutter.plugins.firebase.performance.GeneratedAndroidFirebasePerformancePigeonCodec;
import io.flutter.plugins.imagepicker.ImagePickerApi;
import io.flutter.plugins.imagepicker.MessagesPigeonCodec;
import io.flutter.plugins.sharedpreferences.MessagesAsyncPigeonCodec;
import io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi;
import io.flutter.plugins.urllauncher.UrlLauncherApi;
import x1.C1859f;
import x1.C1878z;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8117S;

    public /* synthetic */ b(int i5) {
        this.f8117S = i5;
    }

    @Override // R4.a
    public final Object invoke() {
        String checkBackgroundThread$lambda$2;
        String checkNotMainThread$lambda$0;
        String checkBlockingThread$lambda$1;
        m5.a _childSerializers$_anonymous_;
        GeneratedAndroidFirebaseAnalyticsPigeonCodec codec_delegate$lambda$0;
        GeneratedAndroidFirebasePerformancePigeonCodec codec_delegate$lambda$02;
        MessagesPigeonCodec codec_delegate$lambda$03;
        MessagesAsyncPigeonCodec codec_delegate$lambda$04;
        io.flutter.plugins.urllauncher.MessagesPigeonCodec codec_delegate$lambda$05;
        switch (this.f8117S) {
            case 0:
                checkBackgroundThread$lambda$2 = CrashlyticsWorkers.Companion.checkBackgroundThread$lambda$2();
                return checkBackgroundThread$lambda$2;
            case 1:
                checkNotMainThread$lambda$0 = CrashlyticsWorkers.Companion.checkNotMainThread$lambda$0();
                return checkNotMainThread$lambda$0;
            case 2:
                checkBlockingThread$lambda$1 = CrashlyticsWorkers.Companion.checkBlockingThread$lambda$1();
                return checkBlockingThread$lambda$1;
            case 3:
                _childSerializers$_anonymous_ = SessionData._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            case 4:
                return Integer.valueOf(e.f3554T.a(2147418112) + 65536);
            case 5:
                codec_delegate$lambda$0 = FirebaseAnalyticsHostApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$0;
            case 6:
                codec_delegate$lambda$02 = FirebasePerformanceHostApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$02;
            case 7:
                codec_delegate$lambda$03 = ImagePickerApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$03;
            case 8:
                codec_delegate$lambda$04 = SharedPreferencesAsyncApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$04;
            case 9:
                codec_delegate$lambda$05 = UrlLauncherApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$05;
            case 10:
                return 33554432;
            case 11:
                return C1859f.f12521a;
            default:
                return C1878z.f12594a;
        }
    }
}
