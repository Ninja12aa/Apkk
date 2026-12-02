package io.invertase.firebase.analytics;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.common.UniversalFirebaseModule;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class UniversalFirebaseAnalyticsModule extends UniversalFirebaseModule {
    /* JADX INFO: Access modifiers changed from: package-private */
    public UniversalFirebaseAnalyticsModule(Context context, String serviceName) {
        super(context, serviceName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> logEvent(final String name, final Bundle parameters) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$LFXFl0fEcgZwJvu4sd-DNonIFBY
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$logEvent$0$UniversalFirebaseAnalyticsModule(name, parameters);
            }
        });
    }

    public /* synthetic */ Void lambda$logEvent$0$UniversalFirebaseAnalyticsModule(String str, Bundle bundle) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).logEvent(str, bundle);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setAnalyticsCollectionEnabled(final Boolean enabled) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$fi3fQlb737YQttGnQolyqe8V_Ks
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setAnalyticsCollectionEnabled$1$UniversalFirebaseAnalyticsModule(enabled);
            }
        });
    }

    public /* synthetic */ Void lambda$setAnalyticsCollectionEnabled$1$UniversalFirebaseAnalyticsModule(Boolean bool) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).setAnalyticsCollectionEnabled(bool.booleanValue());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setSessionTimeoutDuration(final long milliseconds) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$7UlspyRLrA7XHE7-3iKU8SsghGk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setSessionTimeoutDuration$2$UniversalFirebaseAnalyticsModule(milliseconds);
            }
        });
    }

    public /* synthetic */ Void lambda$setSessionTimeoutDuration$2$UniversalFirebaseAnalyticsModule(long j) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).setSessionTimeoutDuration(j);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<String> getAppInstanceId() {
        return FirebaseAnalytics.getInstance(getContext()).getAppInstanceId();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setUserId(final String id) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$SmT-fUge4QafWuDHxPYS2YLyaIM
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setUserId$3$UniversalFirebaseAnalyticsModule(id);
            }
        });
    }

    public /* synthetic */ Void lambda$setUserId$3$UniversalFirebaseAnalyticsModule(String str) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).setUserId(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setUserProperty(final String name, final String value) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$-H9yuPWjitM2Oe88nE7JiGVtOog
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setUserProperty$4$UniversalFirebaseAnalyticsModule(name, value);
            }
        });
    }

    public /* synthetic */ Void lambda$setUserProperty$4$UniversalFirebaseAnalyticsModule(String str, String str2) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).setUserProperty(str, str2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setUserProperties(final Bundle properties) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$BUTXnh_ssvWRDxbRvgFCv8_kGUs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setUserProperties$5$UniversalFirebaseAnalyticsModule(properties);
            }
        });
    }

    public /* synthetic */ Void lambda$setUserProperties$5$UniversalFirebaseAnalyticsModule(Bundle bundle) throws Exception {
        Set<String> keySet = bundle.keySet();
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(getContext());
        for (String str : keySet) {
            firebaseAnalytics.setUserProperty(str, (String) bundle.get(str));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> resetAnalyticsData() {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$VNJfY5rdYbBoiat4bElt6_NBKbA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$resetAnalyticsData$6$UniversalFirebaseAnalyticsModule();
            }
        });
    }

    public /* synthetic */ Void lambda$resetAnalyticsData$6$UniversalFirebaseAnalyticsModule() throws Exception {
        FirebaseAnalytics.getInstance(getContext()).resetAnalyticsData();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> setDefaultEventParameters(final Bundle parameters) {
        return Tasks.call(new Callable() { // from class: io.invertase.firebase.analytics.-$$Lambda$UniversalFirebaseAnalyticsModule$kFc2WkOtwFw6kO3_QkcED2u9F0U
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseAnalyticsModule.this.lambda$setDefaultEventParameters$7$UniversalFirebaseAnalyticsModule(parameters);
            }
        });
    }

    public /* synthetic */ Void lambda$setDefaultEventParameters$7$UniversalFirebaseAnalyticsModule(Bundle bundle) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).setDefaultEventParameters(bundle);
        return null;
    }
}
