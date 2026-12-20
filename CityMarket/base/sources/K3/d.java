package K3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.citymarket.nuevaapp.R;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p163k4.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B)\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0014\u00105\u001a\u00020\u00122\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u00106\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u00107\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJH\u00108\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f26\u00109\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020\u00120\u0019H\u0002J\u0012\u0010<\u001a\u0004\u0018\u00010\u001d2\u0006\u0010=\u001a\u00020>H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\u0004\u0018\u0001`\u00132\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\u0004\u0018\u0001`\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0098\u0001\u0010 \u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019j\u0004\u0018\u0001`\u001f2@\u0010\u0010\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019j\u0004\u0018\u0001`\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/emarsys/inapp/ui/InlineInAppView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "overrideWebViewWidthParam", "", "overrideWebViewHeightParam", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)V", "iamWebView", "Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "viewId", "", "value", "Lkotlin/Function0;", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "onCloseListener", "getOnCloseListener", "()Lkotlin/jvm/functions/Function0;", "setOnCloseListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "onAppEventListener", "getOnAppEventListener", "()Lkotlin/jvm/functions/Function2;", "setOnAppEventListener", "(Lkotlin/jvm/functions/Function2;)V", "onCompletionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "getOnCompletionListener", "()Lcom/emarsys/core/api/result/CompletionListener;", "setOnCompletionListener", "(Lcom/emarsys/core/api/result/CompletionListener;)V", "webViewFactory", "Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "webViewHeightParam", "webViewWidthParam", "commonConstructor", "setupViewHierarchy", "loadInApp", "fetchInlineInAppMessage", "callback", "html", "campaignId", "filterMessagesById", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f4159l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public p163k4.a f4160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f4161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Function0<Unit> f4162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Function2<? super String, ? super JSONObject, Unit> f4163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public p304t2.a f4164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final e f4165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final J2.a f4166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final U2.b f4167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p242p4.a f4168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4170k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4165f = ((j) W3.b.a()).P();
        this.f4166g = ((j) W3.b.a()).f33307f;
        this.f4167h = ((j) W3.b.a()).H();
        this.f4168i = ((j) W3.b.a()).z();
        this.f4169j = -2;
        this.f4170k = -1;
        b(attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context, @Nullable Integer num) {
        this(context, num, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context, @Nullable Integer num, @Nullable Integer num2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4165f = ((j) W3.b.a()).P();
        this.f4166g = ((j) W3.b.a()).f33307f;
        this.f4167h = ((j) W3.b.a()).H();
        this.f4168i = ((j) W3.b.a()).z();
        this.f4169j = -2;
        this.f4170k = -1;
        this.f4170k = num != null ? num.intValue() : -1;
        this.f4169j = num2 != null ? num2.intValue() : -2;
        b(null);
    }

    public /* synthetic */ d(Context context, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2);
    }

    public static void a(d dVar, p163k4.a aVar) {
        dVar.setupViewHierarchy(aVar);
        String viewId = dVar.f4161b;
        if (viewId != null) {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            dVar.f4166g.f3391a.a(new A3.d(4, dVar, viewId));
        }
    }

    private final void setupViewHierarchy(p163k4.a aVar) {
        addView(aVar.f31044c);
        ViewGroup.LayoutParams layoutParams = aVar.f31044c.getLayoutParams();
        layoutParams.width = this.f4170k;
        layoutParams.height = this.f4169j;
    }

    public final void b(AttributeSet attributeSet) {
        setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.view_id});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f4161b = typedArrayObtainStyledAttributes.getString(0);
        try {
            e eVar = this.f4165f;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.f4160a = eVar.a(context);
        } catch (p163k4.d unused) {
            p304t2.a aVar = this.f4164e;
            if (aVar != null) {
                aVar.a(new IllegalArgumentException("WebView can not be created, please try again later!"));
            }
        }
        p163k4.a aVar2 = this.f4160a;
        if (aVar2 == null) {
            return;
        }
        Function2<? super String, ? super JSONObject, Unit> function2 = this.f4163d;
        JSCommandFactory jSCommandFactory = aVar2.f31043b;
        jSCommandFactory.f17013f = function2;
        aVar2.f31046e = function2;
        Function0<Unit> function0 = this.f4162c;
        jSCommandFactory.f17012e = function0;
        aVar2.f31045d = function0;
        this.f4166g.b(new A3.c(3, this, aVar2));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Nullable
    public final Function2<String, JSONObject, Unit> getOnAppEventListener() {
        return this.f4163d;
    }

    @Nullable
    public final Function0<Unit> getOnCloseListener() {
        return this.f4162c;
    }

    @Nullable
    /* JADX INFO: renamed from: getOnCompletionListener, reason: from getter */
    public final p304t2.a getF4164e() {
        return this.f4164e;
    }

    public final void setOnAppEventListener(@Nullable Function2<? super String, ? super JSONObject, Unit> function2) {
        p163k4.a aVar = this.f4160a;
        if (aVar != null) {
            aVar.f31043b.f17013f = function2;
            aVar.f31046e = function2;
        }
        this.f4163d = function2;
    }

    public final void setOnCloseListener(@Nullable Function0<Unit> function0) {
        p163k4.a aVar = this.f4160a;
        if (aVar != null) {
            aVar.f31043b.f17012e = function0;
            aVar.f31045d = function0;
        }
        this.f4162c = function0;
    }

    public final void setOnCompletionListener(@Nullable p304t2.a aVar) {
        this.f4164e = aVar;
    }
}
