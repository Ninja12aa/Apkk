package B2;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* loaded from: classes.dex */
public final class m implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339a;

    public /* synthetic */ m(int i9) {
        this.f339a = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p a(Context context) {
        Class cls;
        Object obj;
        Class j9 = x.j("com.android.billingclient.api.BillingClient");
        Class j10 = x.j("com.android.billingclient.api.Purchase");
        Class j11 = x.j("com.android.billingclient.api.ProductDetails");
        Class j12 = x.j("com.android.billingclient.api.PurchaseHistoryRecord");
        Class j13 = x.j("com.android.billingclient.api.QueryProductDetailsParams$Product");
        Class j14 = x.j("com.android.billingclient.api.BillingResult");
        Class j15 = x.j("com.android.billingclient.api.QueryProductDetailsParams");
        Class j16 = x.j("com.android.billingclient.api.QueryPurchaseHistoryParams");
        Class j17 = x.j("com.android.billingclient.api.QueryPurchasesParams");
        Class j18 = x.j("com.android.billingclient.api.QueryProductDetailsParams$Builder");
        Class j19 = x.j("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
        Class j20 = x.j("com.android.billingclient.api.QueryPurchasesParams$Builder");
        Class j21 = x.j("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
        Class j22 = x.j("com.android.billingclient.api.BillingClient$Builder");
        Class j23 = x.j("com.android.billingclient.api.PurchasesUpdatedListener");
        Class j24 = x.j("com.android.billingclient.api.BillingClientStateListener");
        Class j25 = x.j("com.android.billingclient.api.ProductDetailsResponseListener");
        Class j26 = x.j("com.android.billingclient.api.PurchasesResponseListener");
        Class j27 = x.j("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (j9 == null || j10 == null || j11 == null || j12 == null || j13 == null || j14 == null || j15 == null || j16 == null || j17 == null || j18 == null || j19 == null || j20 == null || j21 == null || j22 == null || j23 == null || j24 == null || j25 == null || j26 == null || j27 == null) {
            Log.w(p.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method n2 = x.n(j9, "queryPurchasesAsync", j17, j26);
        Method n5 = x.n(j17, "newBuilder", new Class[0]);
        Method n9 = x.n(j20, "build", new Class[0]);
        Method n10 = x.n(j20, "setProductType", String.class);
        Method n11 = x.n(j10, "getOriginalJson", new Class[0]);
        Method n12 = x.n(j9, "queryPurchaseHistoryAsync", j16, j27);
        Method n13 = x.n(j16, "newBuilder", new Class[0]);
        Method n14 = x.n(j19, "build", new Class[0]);
        Method n15 = x.n(j19, "setProductType", String.class);
        Method n16 = x.n(j12, "getOriginalJson", new Class[0]);
        Method n17 = x.n(j9, "queryProductDetailsAsync", j15, j25);
        Method n18 = x.n(j15, "newBuilder", new Class[0]);
        Method n19 = x.n(j18, "build", new Class[0]);
        Method n20 = x.n(j18, "setProductList", List.class);
        Method n21 = x.n(j13, "newBuilder", new Class[0]);
        Method n22 = x.n(j21, "build", new Class[0]);
        Method n23 = x.n(j21, "setProductId", String.class);
        Method n24 = x.n(j21, "setProductType", String.class);
        Method n25 = x.n(j11, "toString", new Class[0]);
        Method n26 = x.n(j9, "startConnection", j24);
        Method n27 = x.n(j14, "getResponseCode", new Class[0]);
        if (n2 == null || n5 == null || n9 == null || n10 == null || n11 == null || n12 == null || n13 == null || n14 == null || n15 == null || n16 == null || n17 == null || n18 == null || n19 == null || n20 == null || n21 == null || n22 == null || n23 == null || n24 == null || n25 == null || n26 == null || n27 == null) {
            Log.w(p.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method n28 = x.n(j9, "newBuilder", Context.class);
        Method n29 = x.n(j22, "setListener", j23);
        Method n30 = x.n(j22, "enablePendingPurchases", new Class[0]);
        Method n31 = x.n(j22, "build", new Class[0]);
        if (n31 == null || n29 == null || n28 == null || n30 == null) {
            cls = j9;
        } else {
            cls = j9;
            Object p9 = x.p(j22, n29, x.p(j9, n28, null, context), Proxy.newProxyInstance(j23.getClassLoader(), new Class[]{j23}, this));
            if (p9 != null) {
                obj = x.p(j22, n31, x.p(j22, n30, p9, new Object[0]), new Object[0]);
                if (obj != null) {
                    Log.w(p.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                    return null;
                }
                p pVar = new p(obj, cls, j10, j11, j12, j13, j14, j15, j16, j18, j19, j21, j24, j25, j27, n11, n12, n13, n14, n15, n16, n17, n18, n19, n20, n21, n22, n23, n24, n25, n26, n27);
                if (!O2.a.b(p.class)) {
                    try {
                        p.f360I = pVar;
                    } catch (Throwable th) {
                        O2.a.a(th, p.class);
                    }
                }
                if (!O2.a.b(p.class)) {
                    try {
                        return p.f360I;
                    } catch (Throwable th2) {
                        O2.a.a(th2, p.class);
                    }
                }
                return null;
            }
        }
        obj = null;
        if (obj != null) {
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method m, Object[] objArr) {
        switch (this.f339a) {
            case 0:
                if (!O2.a.b(this)) {
                    try {
                        kotlin.jvm.internal.k.f(proxy, "proxy");
                        kotlin.jvm.internal.k.f(m, "m");
                        break;
                    } catch (Throwable th) {
                        O2.a.a(th, this);
                        break;
                    }
                }
                break;
            default:
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m, "m");
                break;
        }
        return null;
        return null;
    }
}
