package p210n4;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import p051d3.l;
import p083f3.d;
import p098g3.k;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenExternalUrlCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/OpenExternalUrlCommand;", "Ljava/lang/Runnable;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Intent;Landroid/content/Context;)V", "getIntent", "()Landroid/content/Intent;", "getContext", "()Landroid/content/Context;", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Intent f33584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f33585b;

    public g(@NotNull Intent intent, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f33584a = intent;
        this.f33585b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.f33584a;
        try {
            this.f33585b.startActivity(intent);
        } catch (Exception e10) {
            d.a aVar = d.f27256h;
            String strA = l.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getCallerMethodName(...)");
            k kVar = new k(g.class, strA, I.h(new Pair(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent), new Pair(Constants.EXCEPTION, e10)), null, 8, null);
            aVar.getClass();
            d.a.a(kVar, false);
        }
    }
}
