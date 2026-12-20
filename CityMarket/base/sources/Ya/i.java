package Ya;

import N1.C;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OSWorkManagerHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LYa/i;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f10121a = new i();

    private i() {
    }

    @NotNull
    public final synchronized C a(@NotNull Context context) {
        C cB;
        androidx.work.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            cB = C.b(context);
            Intrinsics.c(cB);
        } catch (IllegalStateException e10) {
            S9.a.i("OSWorkManagerHelper.getInstance failed, attempting to initialize: ", e10);
            try {
                Object applicationContext = context.getApplicationContext();
                androidx.work.b.InterfaceC0202b interfaceC0202b = applicationContext instanceof androidx.work.b.InterfaceC0202b ? (androidx.work.b.InterfaceC0202b) applicationContext : null;
                if (interfaceC0202b == null || (bVar = interfaceC0202b.a()) == null) {
                    bVar = new androidx.work.b(new androidx.work.b.a());
                }
                C.c(context, bVar);
            } catch (IllegalStateException e11) {
                S9.a.i("OSWorkManagerHelper initializing WorkManager failed: ", e11);
            }
            cB = C.b(context);
            Intrinsics.c(cB);
        }
        return cB;
    }
}
