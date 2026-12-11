package N1;

import B.C0009c0;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class z implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2746a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2747b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2748c;

    public /* synthetic */ z(int i5, Object obj, Object obj2) {
        this.f2746a = i5;
        this.f2747b = obj;
        this.f2748c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void lambda$setCustomSignals$8;
        Void lambda$setConfigSettingsAsync$5;
        Void lambda$put$0;
        switch (this.f2746a) {
            case 0:
                C0009c0 c0009c0 = (C0009c0) this.f2747b;
                CountDownLatch countDownLatch = (CountDownLatch) c0009c0.f193U;
                try {
                    c0009c0.f192T = ((H1.v) this.f2748c).call();
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 1:
                lambda$setCustomSignals$8 = ((FirebaseRemoteConfig) this.f2747b).lambda$setCustomSignals$8((CustomSignals) this.f2748c);
                return lambda$setCustomSignals$8;
            case 2:
                lambda$setConfigSettingsAsync$5 = ((FirebaseRemoteConfig) this.f2747b).lambda$setConfigSettingsAsync$5((FirebaseRemoteConfigSettings) this.f2748c);
                return lambda$setConfigSettingsAsync$5;
            default:
                lambda$put$0 = ((ConfigCacheClient) this.f2747b).lambda$put$0((ConfigContainer) this.f2748c);
                return lambda$put$0;
        }
    }
}
