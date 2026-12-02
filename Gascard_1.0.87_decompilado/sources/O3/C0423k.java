package O3;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import x3.ThreadFactoryC1888a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0423k implements H3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3238a;

    public /* synthetic */ C0423k(int i6) {
        this.f3238a = i6;
    }

    @Override // H3.a
    public final Object get() {
        switch (this.f3238a) {
            case 0:
                A a6 = FirebaseMessaging.f7086l;
                return null;
            case 1:
                return Collections.EMPTY_SET;
            case 2:
                return null;
            case 3:
                return ExecutorsRegistrar.a();
            case 4:
                w3.m mVar = ExecutorsRegistrar.f7079a;
                return new x3.f(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC1888a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f7082d.get());
            case 5:
                w3.m mVar2 = ExecutorsRegistrar.f7079a;
                return new x3.f(Executors.newCachedThreadPool(new ThreadFactoryC1888a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f7082d.get());
            default:
                w3.m mVar3 = ExecutorsRegistrar.f7079a;
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1888a("Firebase Scheduler", 0, null));
        }
    }
}
