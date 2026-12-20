package F3;

import android.content.Context;
import android.view.View;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0010\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u00140\u0016j\u0002`\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J>\u0010\u001a\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00140\u001bj\u0002`!H\u0002R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/emarsys/emarsys_sdk/ui/InlineInAppView;", "Lio/flutter/plugin/platform/PlatformView;", "context", "Landroid/content/Context;", "id", "", "creationParams", "", "", "", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "<init>", "(Landroid/content/Context;ILjava/util/Map;Lio/flutter/plugin/common/BinaryMessenger;)V", "view", "Lcom/emarsys/inapp/ui/InlineInAppView;", "getView", "()Lcom/emarsys/inapp/ui/InlineInAppView;", "Landroid/view/View;", "dispose", "", "createOnCloseEventChannel", "Lkotlin/Function0;", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "createOnCompletedChannel", "Lcom/emarsys/core/api/result/CompletionListener;", "createOnAppEventChannel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d implements PlatformView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final K3.d f1994a;

    public d(@NotNull Context context, int i10, @Nullable Map<String, ? extends Object> map, @NotNull BinaryMessenger messenger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messenger, "messenger");
        b bVar = new b();
        new EventChannel(messenger, Dc.a.k(i10, "inlineInAppViewOnClose")).setStreamHandler(bVar);
        c cVar = new c();
        new EventChannel(messenger, Dc.a.k(i10, "inlineInAppViewOnCompleted")).setStreamHandler(cVar);
        a aVar = new a();
        new EventChannel(messenger, Dc.a.k(i10, "inlineInAppViewOnAppEvent")).setStreamHandler(aVar);
        K3.d dVar = new K3.d(context, null, null, 6, null);
        this.f1994a = dVar;
        dVar.setOnCloseListener(bVar);
        dVar.setOnCompletionListener(cVar);
        dVar.setOnAppEventListener(aVar);
        Object obj = map != null ? map.get("viewId") : null;
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
        String viewId = (String) obj;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        dVar.f4166g.f3391a.a(new A3.d(4, dVar, viewId));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final void dispose() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    @NotNull
    public final View getView() {
        return this.f1994a;
    }
}
