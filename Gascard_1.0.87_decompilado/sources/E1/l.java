package E1;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f813a;

    public /* synthetic */ l(int i6) {
        this.f813a = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o a(Context context) {
        Class cls;
        Object obj;
        Class e5 = x.e("com.android.billingclient.api.BillingClient");
        Class e6 = x.e("com.android.billingclient.api.Purchase");
        Class e7 = x.e("com.android.billingclient.api.ProductDetails");
        Class e8 = x.e("com.android.billingclient.api.PurchaseHistoryRecord");
        Class e9 = x.e("com.android.billingclient.api.QueryProductDetailsParams$Product");
        Class e10 = x.e("com.android.billingclient.api.BillingResult");
        Class e11 = x.e("com.android.billingclient.api.QueryProductDetailsParams");
        Class e12 = x.e("com.android.billingclient.api.QueryPurchaseHistoryParams");
        Class e13 = x.e("com.android.billingclient.api.QueryPurchasesParams");
        Class e14 = x.e("com.android.billingclient.api.QueryProductDetailsParams$Builder");
        Class e15 = x.e("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
        Class e16 = x.e("com.android.billingclient.api.QueryPurchasesParams$Builder");
        Class e17 = x.e("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
        Class e18 = x.e("com.android.billingclient.api.BillingClient$Builder");
        Class e19 = x.e("com.android.billingclient.api.PurchasesUpdatedListener");
        Class e20 = x.e("com.android.billingclient.api.BillingClientStateListener");
        Class e21 = x.e("com.android.billingclient.api.ProductDetailsResponseListener");
        Class e22 = x.e("com.android.billingclient.api.PurchasesResponseListener");
        Class e23 = x.e("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (e5 != null && e6 != null && e7 != null && e8 != null && e9 != null && e10 != null && e11 != null && e12 != null && e13 != null && e14 != null && e15 != null && e16 != null && e17 != null && e18 != null && e19 != null && e20 != null && e21 != null && e22 != null && e23 != null) {
            Method g6 = x.g(e5, "queryPurchasesAsync", e13, e22);
            Method g7 = x.g(e13, "newBuilder", new Class[0]);
            Method g8 = x.g(e16, "build", new Class[0]);
            Method g9 = x.g(e16, "setProductType", String.class);
            Method g10 = x.g(e6, "getOriginalJson", new Class[0]);
            Method g11 = x.g(e5, "queryPurchaseHistoryAsync", e12, e23);
            Method g12 = x.g(e12, "newBuilder", new Class[0]);
            Method g13 = x.g(e15, "build", new Class[0]);
            Method g14 = x.g(e15, "setProductType", String.class);
            Method g15 = x.g(e8, "getOriginalJson", new Class[0]);
            Method g16 = x.g(e5, "queryProductDetailsAsync", e11, e21);
            Method g17 = x.g(e11, "newBuilder", new Class[0]);
            Method g18 = x.g(e14, "build", new Class[0]);
            Method g19 = x.g(e14, "setProductList", List.class);
            Method g20 = x.g(e9, "newBuilder", new Class[0]);
            Method g21 = x.g(e17, "build", new Class[0]);
            Method g22 = x.g(e17, "setProductId", String.class);
            Method g23 = x.g(e17, "setProductType", String.class);
            Method g24 = x.g(e7, "toString", new Class[0]);
            Method g25 = x.g(e5, "startConnection", e20);
            Method g26 = x.g(e10, "getResponseCode", new Class[0]);
            if (g6 != null && g7 != null && g8 != null && g9 != null && g10 != null && g11 != null && g12 != null && g13 != null && g14 != null && g15 != null && g16 != null && g17 != null && g18 != null && g19 != null && g20 != null && g21 != null && g22 != null && g23 != null && g24 != null && g25 != null && g26 != null) {
                Method g27 = x.g(e5, "newBuilder", Context.class);
                Method g28 = x.g(e18, "setListener", e19);
                Method g29 = x.g(e18, "enablePendingPurchases", new Class[0]);
                Method g30 = x.g(e18, "build", new Class[0]);
                if (g30 == null || g28 == null || g27 == null || g29 == null) {
                    cls = e5;
                } else {
                    cls = e5;
                    Object i6 = x.i(e18, g28, x.i(e5, g27, null, context), Proxy.newProxyInstance(e19.getClassLoader(), new Class[]{e19}, this));
                    if (i6 != null) {
                        obj = x.i(e18, g30, x.i(e18, g29, i6, new Object[0]), new Object[0]);
                        if (obj != null) {
                            Log.w(o.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                            return null;
                        }
                        o oVar = new o(obj, cls, e6, e7, e8, e9, e10, e11, e12, e14, e15, e17, e20, e21, e23, g10, g11, g12, g13, g14, g15, g16, g17, g18, g19, g20, g21, g22, g23, g24, g25, g26);
                        if (!R1.a.b(o.class)) {
                            try {
                                o.f835I = oVar;
                            } catch (Throwable th) {
                                R1.a.a(th, o.class);
                            }
                        }
                        if (!R1.a.b(o.class)) {
                            try {
                                return o.f835I;
                            } catch (Throwable th2) {
                                R1.a.a(th2, o.class);
                            }
                        }
                        return null;
                    }
                }
                obj = null;
                if (obj != null) {
                }
            } else {
                Log.w(o.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
        } else {
            Log.w(o.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.f813a) {
            case 0:
                if (!R1.a.b(this)) {
                    try {
                        G5.i.f("proxy", obj);
                        G5.i.f("m", method);
                        return null;
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                        return null;
                    }
                }
                return null;
            default:
                G5.i.f("proxy", obj);
                G5.i.f("m", method);
                return null;
        }
    }
}
