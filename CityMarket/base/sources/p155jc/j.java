package p155jc;

import Te.f;
import android.app.Application;
import android.util.Log;
import com.mastercard.gateway.android.sdk.GatewayRegion;
import com.mastercard.gateway.android.sdk.GatewaySDK;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.vinneren.lacomer.MainActivity$initializeSDK$1", f = "MainActivity.kt", l = {193}, m = "invokeSuspend", v = 2)
public final class j extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f30779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MethodCall f30780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MainActivity mainActivity, MethodCall methodCall, MethodChannel.Result result, b<? super j> bVar) {
        super(2, bVar);
        this.f30779b = mainActivity;
        this.f30780c = methodCall;
        this.f30781d = result;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        return new j(this.f30779b, this.f30780c, this.f30781d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((j) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30778a;
        MainActivity mainActivity = this.f30779b;
        if (i10 == 0) {
            q.b(obj);
            Log.d(mainActivity.f26370v, "Initializing AMEX SDK");
            MethodCall methodCall = this.f30780c;
            String str = (String) methodCall.argument("merchantId");
            if (str == null) {
                str = "";
            }
            String str2 = (String) methodCall.argument("merchantName");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) methodCall.argument("merchantUrl");
            String str4 = str3 == null ? "" : str3;
            GatewaySDK gatewaySDK = GatewaySDK.INSTANCE;
            Application application = mainActivity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            GatewayRegion gatewayRegion = GatewayRegion.NORTH_AMERICA;
            this.f30778a = 1;
            if (gatewaySDK.initialize(application, str, str2, str4, gatewayRegion, (32 & 32) != 0 ? new f() : null, (b<? super Unit>) this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        String str5 = mainActivity.f26370v;
        GatewaySDK gatewaySDK2 = GatewaySDK.INSTANCE;
        Log.d(str5, String.valueOf(gatewaySDK2.getInitialized()));
        this.f30781d.success(Boolean.valueOf(gatewaySDK2.getInitialized()));
        Log.d(mainActivity.f26370v, "AMEX SDK initialized");
        return Unit.f31176a;
    }
}
