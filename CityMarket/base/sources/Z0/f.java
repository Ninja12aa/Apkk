package Z0;

import androidx.fragment.app.ComponentCallbacksC1470g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetainInstanceUsageViolation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LZ0/f;", "LZ0/k;", "Landroidx/fragment/app/g;", "fragment", "", "message", "<init>", "(Landroidx/fragment/app/g;Ljava/lang/String;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class f extends k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull ComponentCallbacksC1470g fragment, @Nullable String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public /* synthetic */ f(ComponentCallbacksC1470g componentCallbacksC1470g, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(componentCallbacksC1470g, (i10 & 2) != 0 ? null : str);
    }
}
