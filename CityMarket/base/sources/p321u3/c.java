package p321u3;

import A3.b;
import N3.i;
import com.emarsys.common.feature.InnerFeature;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Proxy;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p193m3.m;
import p193m3.n;
import p241p3.a;
import p256q2.d;

/* JADX INFO: compiled from: SetContactCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00072>\u0010\n\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\u000bj\u0002`\u0011H\u0016J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/mobileengage/contact/SetContactCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "<init>", "()V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class c implements a {
    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Object obj = map != null ? map.get("contactFieldValue") : null;
        final String contactFieldValue = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("contactFieldId") : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num == null || contactFieldValue == null) {
            resultCallback.invoke(null, new IllegalArgumentException("contactFieldId and contactFieldValue must not be null"));
            return;
        }
        final int iIntValue = num.intValue();
        final b bVar = new b(resultCallback, 0);
        p161k2.c cVar = p161k2.c.f31020a;
        Intrinsics.checkNotNullParameter(contactFieldValue, "contactFieldValue");
        Function0 function0 = new Function0() { // from class: k2.a
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                c.f31020a.getClass();
                i iVarA = n.a();
                j jVar = (j) W3.b.a();
                Object objNewProxyInstance = Proxy.newProxyInstance(iVarA.getClass().getClassLoader(), iVarA.getClass().getInterfaces(), new d(iVarA));
                if (objNewProxyInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
                }
                i iVar = (i) objNewProxyInstance;
                Object objNewProxyInstance2 = Proxy.newProxyInstance(iVar.getClass().getClassLoader(), iVar.getClass().getInterfaces(), new p256q2.b(iVar, jVar.f33307f, 5L));
                if (objNewProxyInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
                }
                ((i) objNewProxyInstance2).a(Integer.valueOf(iIntValue), contactFieldValue, bVar);
                return Unit.f31176a;
            }
        };
        Function0 function1 = new Function0() { // from class: k2.b
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                c.f31020a.getClass();
                n.f33370a.getClass();
                p369x4.i iVar = I2.a.c(InnerFeature.PREDICT) ? ((j) m.a()).f33357w : ((j) m.a()).f33360x;
                j jVar = (j) W3.b.a();
                Object objNewProxyInstance = Proxy.newProxyInstance(iVar.getClass().getClassLoader(), iVar.getClass().getInterfaces(), new d(iVar));
                if (objNewProxyInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
                }
                p369x4.i iVar2 = (p369x4.i) objNewProxyInstance;
                Object objNewProxyInstance2 = Proxy.newProxyInstance(iVar2.getClass().getClassLoader(), iVar2.getClass().getInterfaces(), new p256q2.b(iVar2, jVar.f33307f, 5L));
                if (objNewProxyInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
                }
                ((p369x4.i) objNewProxyInstance2).h(iIntValue, contactFieldValue, bVar);
                return Unit.f31176a;
            }
        };
        p161k2.c.f31020a.getClass();
        p161k2.c.a(function0, function1);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return c.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return c.class.hashCode();
    }
}
