package com.onesignal.inAppMessages.internal.display.impl;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.onesignal.common.AndroidUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.p;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Z"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView$showDraggableView$shown$1", f = "InAppMessageView.kt", l = {353}, m = "invokeSuspend")
public final class f extends i implements Function2<G, p045cd.b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f25894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout.LayoutParams f25895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f25896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout.LayoutParams f25897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a.c f25898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WebViewManager.Position f25899g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(c cVar, RelativeLayout.LayoutParams layoutParams, Activity activity, RelativeLayout.LayoutParams layoutParams2, a.c cVar2, WebViewManager.Position position, p045cd.b<? super f> bVar) {
        super(2, bVar);
        this.f25894b = cVar;
        this.f25895c = layoutParams;
        this.f25896d = activity;
        this.f25897e = layoutParams2;
        this.f25898f = cVar2;
        this.f25899g = position;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new f(this.f25894b, this.f25895c, this.f25896d, this.f25897e, this.f25898f, this.f25899g, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Boolean> bVar) {
        return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f25893a;
        int i12 = 1;
        if (i11 == 0) {
            q.b(obj);
            c cVar = this.f25894b;
            WebView webView = cVar.f25863a;
            if (webView == null) {
                S9.a.i("In-app message not shown, WebView is missing.", null);
                return Boolean.FALSE;
            }
            webView.setLayoutParams(this.f25895c);
            Activity activity = this.f25896d;
            a aVar = new a(activity);
            cVar.f25880r = aVar;
            ViewGroup.LayoutParams layoutParams = this.f25897e;
            if (layoutParams != null) {
                aVar.setLayoutParams(layoutParams);
            }
            aVar.setParams(this.f25898f);
            aVar.setListener(new d(cVar));
            CardView cardView = new CardView(activity);
            WebViewManager.Position position = WebViewManager.Position.FULL_SCREEN;
            WebViewManager.Position position2 = cVar.f25874l;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, position2 == position ? -1 : -2);
            layoutParams2.addRule(13);
            cardView.setLayoutParams(layoutParams2);
            AndroidUtils.f25600a.getClass();
            if (AndroidUtils.b(activity, "com.onesignal.inAppMessageHideDropShadow")) {
                cardView.setCardElevation(0.0f);
            } else {
                p.f16556a.getClass();
                cardView.setCardElevation(p.a(5));
            }
            p.f16556a.getClass();
            cardView.setRadius(p.a(8));
            cardView.setClipChildren(false);
            cardView.setClipToPadding(false);
            cardView.setPreventCornerOverlap(false);
            cardView.setCardBackgroundColor(0);
            cardView.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
            WebView webView2 = cVar.f25863a;
            if (webView2 != null) {
                ViewParent parent = webView2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                cardView.addView(webView2);
            }
            aVar.setPadding(cVar.f25870h, cVar.f25872j, cVar.f25871i, cVar.f25873k);
            aVar.setClipChildren(false);
            aVar.setClipToPadding(false);
            aVar.addView(cardView);
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            cVar.f25879q = relativeLayout;
            relativeLayout.setBackgroundDrawable(new ColorDrawable(0));
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.addView(cVar.f25880r);
            RelativeLayout relativeLayout2 = cVar.f25879q;
            if (relativeLayout2 == null) {
                S9.a.i("In-app message not shown, parent layout is missing.", null);
                return Boolean.FALSE;
            }
            boolean z10 = cVar.f25876n;
            h hVar = new h(relativeLayout2, -1, z10 ? -1 : -2, false, cVar.f25884v);
            hVar.setBackgroundDrawable(new ColorDrawable(0));
            hVar.setTouchable(true);
            hVar.setFocusable(!position2.isBanner());
            hVar.setClippingEnabled(false);
            cVar.f25867e = hVar;
            K0.g.d(hVar, cVar.f25864b.f9651d ? 1000 : 1003);
            View rootView = activity.getWindow().getDecorView().getRootView();
            if (z10) {
                i10 = 0;
            } else {
                int i13 = c.b.f25885a[position2.ordinal()];
                if (i13 == 1) {
                    i10 = 49;
                } else if (i13 == 2) {
                    i10 = 81;
                } else {
                    if (i13 != 3 && i13 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = 1;
                }
            }
            hVar.showAtLocation(rootView, i10, 0, 0);
            View hostDecor = activity.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(hostDecor, "getDecorView(...)");
            View popupDecor = relativeLayout2.getRootView();
            Intrinsics.checkNotNullExpressionValue(popupDecor, "getRootView(...)");
            Intrinsics.checkNotNullParameter(hostDecor, "hostDecor");
            Intrinsics.checkNotNullParameter(popupDecor, "popupDecor");
            if (popupDecor != hostDecor) {
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowInsetsController windowInsetsController = popupDecor.getWindowInsetsController();
                    WindowInsets rootWindowInsets = hostDecor.getRootWindowInsets();
                    if (windowInsetsController != null && rootWindowInsets != null) {
                        int[] iArr = {WindowInsets.Type.statusBars(), WindowInsets.Type.navigationBars()};
                        for (int i14 = 0; i14 < 2; i14++) {
                            int i15 = iArr[i14];
                            if (rootWindowInsets.isVisible(i15)) {
                                windowInsetsController.show(i15);
                            } else {
                                windowInsetsController.hide(i15);
                            }
                        }
                        WindowInsetsController windowInsetsController2 = hostDecor.getWindowInsetsController();
                        if (windowInsetsController2 != null) {
                            windowInsetsController.setSystemBarsBehavior(windowInsetsController2.getSystemBarsBehavior());
                            windowInsetsController.setSystemBarsAppearance(windowInsetsController2.getSystemBarsAppearance(), 24);
                        }
                    }
                } else {
                    popupDecor.setSystemUiVisibility((hostDecor.getSystemUiVisibility() & 14359) | (popupDecor.getSystemUiVisibility() & (-14360)));
                }
            }
            a view = cVar.f25880r;
            if (cVar.f25881s != null && view != null) {
                CardView view2 = (CardView) view.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
                Intrinsics.c(view2);
                p042ca.i iVar = new p042ca.i(view2, cVar);
                int i16 = c.b.f25885a[this.f25899g.ordinal()];
                if (i16 == 1) {
                    WebView webView3 = cVar.f25863a;
                    Intrinsics.c(webView3);
                    int height = webView3.getHeight();
                    p042ca.p pVar = p042ca.p.f16619a;
                    float f10 = (-height) - cVar.f25872j;
                    p042ca.q qVar = new p042ca.q(0.1d, 8.0d);
                    pVar.getClass();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f10, 0.0f);
                    translateAnimation.setDuration(1000);
                    translateAnimation.setInterpolator(qVar);
                    translateAnimation.setAnimationListener(iVar);
                    view2.setAnimation(translateAnimation);
                    translateAnimation.start();
                } else if (i16 == 2) {
                    WebView webView4 = cVar.f25863a;
                    Intrinsics.c(webView4);
                    int height2 = webView4.getHeight();
                    p042ca.p pVar2 = p042ca.p.f16619a;
                    float f11 = height2 + cVar.f25873k;
                    p042ca.q qVar2 = new p042ca.q(0.1d, 8.0d);
                    pVar2.getClass();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, f11, 0.0f);
                    translateAnimation2.setDuration(1000);
                    translateAnimation2.setInterpolator(qVar2);
                    translateAnimation2.setAnimationListener(iVar);
                    view2.setAnimation(translateAnimation2);
                    translateAnimation2.start();
                } else if (i16 == 3 || i16 == 4) {
                    p042ca.p pVar3 = p042ca.p.f16619a;
                    p042ca.q qVar3 = new p042ca.q(0.1d, 8.0d);
                    pVar3.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(1000);
                    scaleAnimation.setInterpolator(qVar3);
                    scaleAnimation.setAnimationListener(iVar);
                    view.setAnimation(scaleAnimation);
                    ValueAnimator valueAnimatorB = c.b(relativeLayout2, 0, cVar.f25866d ? 0 : c.f25861w, null);
                    scaleAnimation.start();
                    valueAnimatorB.start();
                }
                i12 = 1;
            }
            this.f25893a = i12;
            if (c.a(cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Boolean.TRUE;
    }
}
