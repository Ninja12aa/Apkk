package p042ca;

import S9.a;
import X9.d;
import android.app.Activity;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p316te.G;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer$initInAppMessage$setUp$1", f = "InAppDisplayer.kt", l = {143}, m = "invokeSuspend")
public final class f extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f16587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f16589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(WebViewManager webViewManager, Activity activity, String str, d dVar, b<? super f> bVar) {
        super(2, bVar);
        this.f16586b = webViewManager;
        this.f16587c = activity;
        this.f16588d = str;
        this.f16589e = dVar;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new f(this.f16586b, this.f16587c, this.f16588d, this.f16589e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f16585a;
        try {
            if (i10 == 0) {
                q.b(obj);
                WebViewManager webViewManager = this.f16586b;
                Activity activity = this.f16587c;
                String str = this.f16588d;
                boolean z10 = this.f16589e.f9651d;
                this.f16585a = 1;
                if (webViewManager.i(activity, str, z10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        } catch (Exception e10) {
            if (e10.getMessage() != null) {
                String message = e10.getMessage();
                Intrinsics.c(message);
                if (StringsKt.B(message, "No WebView installed", false)) {
                    a.d("Error setting up WebView: ", e10);
                }
            }
            throw e10;
        }
        return Unit.f31176a;
    }
}
