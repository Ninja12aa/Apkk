package p068e4;

import C2.c;
import C2.d;
import N2.a;
import android.content.ClipboardManager;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p020b4.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSCommandFactoryProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010\u0012@\u0010\u0011\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0012j\u0004\u0018\u0001`\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010$\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010X\u0092\u0004¢\u0006\u0002\n\u0000RH\u0010\u0011\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0012j\u0004\u0018\u0001`\u0019X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactoryProvider;", "Lcom/emarsys/mobileengage/iam/webview/Provider;", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;", "currentActivityProvider", "Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "inAppInternal", "Lcom/emarsys/mobileengage/iam/InAppInternal;", "buttonClickedRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "onCloseTriggered", "Lkotlin/Function0;", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "onAppEventTriggered", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "clipboardManager", "Landroid/content/ClipboardManager;", "<init>", "(Lcom/emarsys/core/provider/activity/CurrentActivityProvider;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/iam/InAppInternal;Lcom/emarsys/core/database/repository/Repository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Landroid/content/ClipboardManager;)V", "getCurrentActivityProvider", "()Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "provide", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f26681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J2.a f26682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f26683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c<p099g4.a, d> f26684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Function0<Unit> f26685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Function2<String, JSONObject, Unit> f26686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Q2.a f26687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ClipboardManager f26688h;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull a currentActivityProvider, @NotNull J2.a concurrentHandlerHolder, @NotNull e inAppInternal, @NotNull c<p099g4.a, d> buttonClickedRepository, @Nullable Function0<Unit> function0, @Nullable Function2<? super String, ? super JSONObject, Unit> function2, @NotNull Q2.a timestampProvider, @NotNull ClipboardManager clipboardManager) {
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(inAppInternal, "inAppInternal");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        this.f26681a = currentActivityProvider;
        this.f26682b = concurrentHandlerHolder;
        this.f26683c = inAppInternal;
        this.f26684d = buttonClickedRepository;
        this.f26685e = function0;
        this.f26686f = function2;
        this.f26687g = timestampProvider;
        this.f26688h = clipboardManager;
    }
}
