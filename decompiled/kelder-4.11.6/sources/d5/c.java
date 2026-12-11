package d5;

import F4.p;
import R4.l;
import V.J;
import android.webkit.JsPromptResult;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8451S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8452T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8453U;

    public /* synthetic */ c(int i5, Object obj, Object obj2) {
        this.f8451S = i5;
        this.f8452T = obj;
        this.f8453U = obj2;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p lambda$onJsPrompt$10;
        switch (this.f8451S) {
            case 0:
                ((d) this.f8452T).f8454U.removeCallbacks((J) this.f8453U);
                break;
            case 1:
                lambda$onJsPrompt$10 = ((WebChromeClientProxyApi.WebChromeClientImpl) this.f8452T).lambda$onJsPrompt$10((JsPromptResult) this.f8453U, (ResultCompat) obj);
                break;
            case 2:
                ((k5.c) this.f8453U).getClass();
                ((k5.d) this.f8452T).f(null);
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f8453U;
                arrayList.addAll((List) obj);
                ((G4.a) this.f8452T).invoke(arrayList);
                break;
        }
        return p.f1660a;
    }
}
