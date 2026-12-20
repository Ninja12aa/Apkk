package p309t7;

import android.os.Bundle;
import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.crashlytics.Constants;
import p213n7.a;

/* JADX INFO: compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final a f36190a;

    public e(@NonNull a aVar) {
        this.f36190a = aVar;
    }

    @Override // p309t7.a
    public final void g(Bundle bundle) {
        this.f36190a.a("clx", Constants.FIREBASE_APPLICATION_EXCEPTION, bundle);
    }
}
