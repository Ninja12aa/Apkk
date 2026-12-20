package A3;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineInAppViewFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/emarsys/emarsys_sdk/flutter/InlineInAppViewFactory;", "Lio/flutter/plugin/platform/PlatformViewFactory;", "currentMessengerProvider", "Lkotlin/Function0;", "Lio/flutter/plugin/common/BinaryMessenger;", "applicationContext", "Landroid/content/Context;", "<init>", "(Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "create", "Lio/flutter/plugin/platform/PlatformView;", "context", "viewId", "", "args", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class i extends PlatformViewFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<BinaryMessenger> f117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f118b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull Function0<? extends BinaryMessenger> currentMessengerProvider, @NotNull Context applicationContext) {
        super(StandardMessageCodec.INSTANCE);
        Intrinsics.checkNotNullParameter(currentMessengerProvider, "currentMessengerProvider");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.f117a = currentMessengerProvider;
        this.f118b = applicationContext;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    @NotNull
    public final PlatformView create(@Nullable Context context, int viewId, @Nullable Object args) {
        if (context == null) {
            context = this.f118b;
        }
        return new F3.d(context, viewId, (Map) args, this.f117a.invoke());
    }
}
