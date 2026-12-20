package p042ca;

import S9.a;
import android.view.ViewGroup;
import android.view.ViewParent;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class v extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f16632a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(o oVar) {
        super(0);
        this.f16632a = oVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        o oVar = this.f16632a;
        try {
            ViewParent parent = oVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(oVar);
            }
            oVar.stopLoading();
            oVar.removeAllViews();
            oVar.destroy();
        } catch (RuntimeException e10) {
            a.i("Error destroying IAM WebView", e10);
        }
        return Unit.f31176a;
    }
}
