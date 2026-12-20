package p406z9;

import U9.n;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupFlagsCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lz9/c;", "LU9/n;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f38294b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f38295c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f38296a;

    /* JADX INFO: compiled from: StartupFlagsCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lz9/c$a;", "", "<init>", "()V", "", "KEY_ENABLED", "Ljava/lang/String;", "STORE", "TAG", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f38296a = context;
    }

    @Override // U9.n
    public final void a(@NotNull LinkedHashSet keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        boolean zCommit = b().edit().putStringSet("enabled", keys).commit();
        f38295c = !zCommit;
        if (!zCommit) {
            throw new IllegalStateException("startup flags commit failed");
        }
    }

    public final SharedPreferences b() {
        f38294b.getClass();
        Context context = this.f38296a;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        Intrinsics.checkNotNullExpressionValue(contextCreateDeviceProtectedStorageContext, "createDeviceProtectedStorageContext(...)");
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("OneSignalStartupFlags", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // U9.n
    @Nullable
    public final Set<String> read() {
        try {
            if (f38295c) {
                throw new IllegalStateException("last startup flags commit failed");
            }
            Set<String> stringSet = b().getStringSet("enabled", null);
            if (stringSet != null) {
                return CollectionsKt.l0(stringSet);
            }
            return null;
        } catch (Throwable th) {
            Log.w("OneSignal", "startup flags unreadable", th);
            throw th;
        }
    }
}
