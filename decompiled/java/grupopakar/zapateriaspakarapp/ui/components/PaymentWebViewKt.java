package com.grupopakar.zapateriaspakarapp.ui.components;

import android.webkit.WebView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.multiplatform.webview.jsbridge.WebViewJsBridge;
import com.multiplatform.webview.jsbridge.WebViewJsBridgeKt;
import com.multiplatform.webview.setting.PlatformWebSettings;
import com.multiplatform.webview.setting.WebSettings;
import com.multiplatform.webview.web.WebViewKt;
import com.multiplatform.webview.web.WebViewNavigator;
import com.multiplatform.webview.web.WebViewNavigatorKt;
import com.multiplatform.webview.web.WebViewState;
import com.multiplatform.webview.web.WebViewStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaymentWebView.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ak\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"PaymentWebView", "", ImagesContract.URL, "", "modifier", "Landroidx/compose/ui/Modifier;", "onPaymentSuccess", "Lkotlin/Function0;", "onPaymentFailure", "onPaymentCart", "onClose", "urlChange", "Lkotlin/Function1;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentWebViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebView$lambda$11(String str, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, int i, int i2, Composer composer, int i3) {
        PaymentWebView(str, modifier, function0, function02, function03, function04, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PaymentWebView(final String url, Modifier modifier, final Function0<Unit> onPaymentSuccess, final Function0<Unit> onPaymentFailure, final Function0<Unit> onPaymentCart, final Function0<Unit> onClose, final Function1<? super String, Unit> urlChange, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onPaymentSuccess, "onPaymentSuccess");
        Intrinsics.checkNotNullParameter(onPaymentFailure, "onPaymentFailure");
        Intrinsics.checkNotNullParameter(onPaymentCart, "onPaymentCart");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(urlChange, "urlChange");
        Composer startRestartGroup = composer.startRestartGroup(-2076982044);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(onPaymentSuccess) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onPaymentFailure) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onPaymentCart) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onClose) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(urlChange) ? 1048576 : 524288;
            }
            if (startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2076982044, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebView (PaymentWebView.kt:22)");
                }
                final WebViewState rememberWebViewState = WebViewStateKt.rememberWebViewState(url, null, startRestartGroup, i3 & 14, 2);
                WebViewNavigator rememberWebViewNavigator = WebViewNavigatorKt.rememberWebViewNavigator(null, null, startRestartGroup, 0, 3);
                WebViewJsBridge rememberWebViewJsBridge = WebViewJsBridgeKt.rememberWebViewJsBridge(rememberWebViewNavigator, startRestartGroup, 0, 0);
                Unit unit = Unit.INSTANCE;
                boolean changedInstance = startRestartGroup.changedInstance(rememberWebViewState);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            DisposableEffectResult PaymentWebView$lambda$5$lambda$4;
                            PaymentWebView$lambda$5$lambda$4 = PaymentWebViewKt.PaymentWebView$lambda$5$lambda$4(WebViewState.this, (DisposableEffectScope) obj);
                            return PaymentWebView$lambda$5$lambda$4;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue, startRestartGroup, 6);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PaymentWebView$lambda$7$lambda$6;
                            PaymentWebView$lambda$7$lambda$6 = PaymentWebViewKt.PaymentWebView$lambda$7$lambda$6((WebView) obj);
                            return PaymentWebView$lambda$7$lambda$6;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PaymentWebView$lambda$9$lambda$8;
                            PaymentWebView$lambda$9$lambda$8 = PaymentWebViewKt.PaymentWebView$lambda$9$lambda$8((WebView) obj);
                            return PaymentWebView$lambda$9$lambda$8;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                WebViewKt.WebView(rememberWebViewState, modifier4, true, rememberWebViewNavigator, rememberWebViewJsBridge, function1, (Function1) rememberedValue3, null, null, startRestartGroup, 115016064 | WebViewState.$stable | (i3 & 112), 0);
                String lastLoadedUrl = rememberWebViewState.getLastLoadedUrl();
                boolean changedInstance2 = startRestartGroup.changedInstance(rememberWebViewState) | ((3670016 & i3) == 1048576) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((i3 & 7168) == 2048) | ((i3 & 458752) == 131072);
                PaymentWebViewKt$PaymentWebView$4$1 rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    composer2 = startRestartGroup;
                    rememberedValue4 = new PaymentWebViewKt$PaymentWebView$4$1(rememberWebViewState, urlChange, onPaymentSuccess, onPaymentCart, onPaymentFailure, onClose, null);
                    composer2.updateRememberedValue(rememberedValue4);
                } else {
                    composer2 = startRestartGroup;
                }
                EffectsKt.LaunchedEffect(lastLoadedUrl, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PaymentWebView$lambda$11;
                        PaymentWebView$lambda$11 = PaymentWebViewKt.PaymentWebView$lambda$11(url, modifier3, onPaymentSuccess, onPaymentFailure, onPaymentCart, onClose, urlChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PaymentWebView$lambda$11;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult PaymentWebView$lambda$5$lambda$4(WebViewState webViewState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        WebSettings webSettings = webViewState.getWebSettings();
        webSettings.setJavaScriptEnabled(true);
        PlatformWebSettings.AndroidWebSettings androidWebSettings = webSettings.getAndroidWebSettings();
        androidWebSettings.setAlgorithmicDarkeningAllowed(true);
        androidWebSettings.setSafeBrowsingEnabled(true);
        webSettings.setJavaScriptEnabled(true);
        androidWebSettings.setDomStorageEnabled(true);
        androidWebSettings.setAllowFileAccess(true);
        webSettings.getIOSWebSettings();
        webSettings.setJavaScriptEnabled(true);
        return new DisposableEffectResult() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$PaymentWebView$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebView$lambda$7$lambda$6(WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebView$lambda$9$lambda$8(WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
