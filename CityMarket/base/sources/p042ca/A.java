package p042ca;

import android.app.Activity;
import androidx.datastore.preferences.protobuf.C1443e;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.p;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.StringCompanionObject;
import p316te.G;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager$updateSafeAreaInsets$2", f = "WebViewManager.kt", l = {}, m = "invokeSuspend")
public final class A extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16557a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(WebViewManager webViewManager, b<? super A> bVar) {
        super(2, bVar);
        this.f16557a = webViewManager;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new A(this.f16557a, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((A) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        o oVar = this.f16557a.f25827h;
        if (oVar == null) {
            return Unit.f31176a;
        }
        p pVar = p.f16556a;
        Activity activity = this.f16557a.f25821b;
        pVar.getClass();
        int[] iArrB = p.b(activity);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
        oVar.evaluateJavascript(C1443e.m(1, "if (typeof setSafeAreaInsets === 'function') { setSafeAreaInsets(%s); }", "format(...)", new Object[]{C1443e.m(4, "{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", "format(...)", new Object[]{new Integer(iArrB[0]), new Integer(iArrB[1]), new Integer(iArrB[2]), new Integer(iArrB[3])})}), null);
        return Unit.f31176a;
    }
}
