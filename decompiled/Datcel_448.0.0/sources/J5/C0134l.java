package J5;

import a5.ThreadFactoryC0362a;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: J5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0134l implements B5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3929a;

    public /* synthetic */ C0134l(int i9) {
        this.f3929a = i9;
    }

    @Override // B5.b
    public final Object get() {
        switch (this.f3929a) {
            case 0:
                D d4 = FirebaseMessaging.l;
                return null;
            case 1:
                return Collections.EMPTY_SET;
            case 2:
                return null;
            case 3:
                Z4.l lVar = ExecutorsRegistrar.f10952a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i9 = Build.VERSION.SDK_INT;
                detectNetwork.detectResourceMismatches();
                if (i9 >= 26) {
                    detectNetwork.detectUnbufferedIo();
                }
                return new a5.g(Executors.newFixedThreadPool(4, new ThreadFactoryC0362a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f10955d.get());
            case 4:
                Z4.l lVar2 = ExecutorsRegistrar.f10952a;
                return new a5.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC0362a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f10955d.get());
            case 5:
                Z4.l lVar3 = ExecutorsRegistrar.f10952a;
                return new a5.g(Executors.newCachedThreadPool(new ThreadFactoryC0362a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f10955d.get());
            default:
                Z4.l lVar4 = ExecutorsRegistrar.f10952a;
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC0362a("Firebase Scheduler", 0, null));
        }
    }
}
