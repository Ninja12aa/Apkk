package io.flutter.plugins.firebase.crashlytics;

import androidx.annotation.Keep;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FirebaseCrashlyticsTestCrash.kt */
/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/FirebaseCrashlyticsTestCrash;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FirebaseCrashlyticsTestCrash extends RuntimeException {
    public FirebaseCrashlyticsTestCrash() {
        super("This is a test crash caused by calling .crash() in Dart.");
    }
}
