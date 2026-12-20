package p042ca;

import android.app.Activity;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager", f = "WebViewManager.kt", l = {427}, m = "setupWebView")
public final class y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebViewManager f16640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f16641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f16643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16646g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(WebViewManager webViewManager, b<? super y> bVar) {
        super(bVar);
        this.f16645f = webViewManager;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16644e = obj;
        this.f16646g |= Integer.MIN_VALUE;
        return this.f16645f.i(null, null, false, this);
    }
}
