package I9;

import android.os.Handler;
import android.os.Looper;
import com.onesignal.common.AndroidUtils;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HostPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final void a(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AndroidUtils.f25600a.getClass();
        if (AndroidUtils.h()) {
            block.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new c(block, 0));
        }
    }
}
