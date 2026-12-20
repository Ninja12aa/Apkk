package Ya;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerateNotificationOpenIntent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LYa/a;", "", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "startApp", "<init>", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f10106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Intent f10107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10108c;

    public a(@NotNull Context context, @Nullable Intent intent, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10106a = context;
        this.f10107b = intent;
        this.f10108c = z10;
    }

    @Nullable
    public final Intent a() {
        Intent intent = this.f10107b;
        if (intent != null) {
            return intent;
        }
        if (!this.f10108c) {
            return null;
        }
        Context context = this.f10106a;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.setFlags(270532608);
        return launchIntentForPackage;
    }
}
