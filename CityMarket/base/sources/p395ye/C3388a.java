package p395ye;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ye.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Concurrent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3388a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static final Method f38081a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f38081a = method;
    }
}
