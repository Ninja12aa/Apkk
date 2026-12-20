package L9;

import E9.c;
import F6.m;
import Sb.h;
import Sb.n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.d;
import p215n9.e;

/* JADX INFO: compiled from: TrackGooglePurchase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LL9/a;", "LM9/b;", "Ln9/d;", "Ln9/e;", "_applicationService", "LJ9/a;", "_prefs", "LE9/c;", "_operationRepo", "Lt9/b;", "_configModelStore", "LPb/b;", "_identityModelStore", "<init>", "(Ln9/e;LJ9/a;LE9/c;Lt9/b;LPb/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements M9.b, d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final C0058a f4570m = new C0058a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f4571n = -99;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public static Class<?> f4572o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f4573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J9.a f4574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f4575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f4576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pb.b f4577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public b f4578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Object f4579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Method f4580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Method f4581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ArrayList f4582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4584l;

    /* JADX INFO: renamed from: L9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TrackGooglePurchase.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LL9/a$a;", "", "<init>", "()V", "Ljava/lang/Class;", "iInAppBillingServiceClass", "Ljava/lang/Class;", "", "iapEnabled", "I", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0058a {
        private C0058a() {
        }

        public /* synthetic */ C0058a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Method a(C0058a c0058a, Class cls) {
            c0058a.getClass();
            Intrinsics.c(cls);
            Method[] methods = cls.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 4 && Intrinsics.a(parameterTypes[0], Integer.TYPE) && Intrinsics.a(parameterTypes[1], String.class) && Intrinsics.a(parameterTypes[2], String.class) && Intrinsics.a(parameterTypes[3], String.class)) {
                    return method;
                }
            }
            return null;
        }

        public static final Method b(C0058a c0058a, Class cls) {
            c0058a.getClass();
            Intrinsics.c(cls);
            Method[] methods = cls.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if (parameterTypes.length == 4 && Intrinsics.a(parameterTypes[0], Integer.TYPE) && Intrinsics.a(parameterTypes[1], String.class) && Intrinsics.a(parameterTypes[2], String.class) && Intrinsics.a(parameterTypes[3], Bundle.class) && Intrinsics.a(returnType, Bundle.class)) {
                    return method;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: TrackGooglePurchase.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"L9/a$b", "Landroid/content/ServiceConnection;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
            Method method;
            a aVar = a.this;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            try {
                Class<?> cls = Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
                a.f4570m.getClass();
                Method[] methods = cls.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                int length = methods.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        method = null;
                        break;
                    }
                    method = methods[i10];
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1 && Intrinsics.a(parameterTypes[0], IBinder.class)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                Intrinsics.c(method);
                method.setAccessible(true);
                aVar.f4579g = method.invoke(null, service);
                if (aVar.f4584l) {
                    return;
                }
                new Thread(new m(aVar, 3)).start();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            a.f4571n = -99;
            a.this.f4579g = null;
        }
    }

    public a(@NotNull e _applicationService, @NotNull J9.a _prefs, @NotNull c _operationRepo, @NotNull p311t9.b _configModelStore, @NotNull Pb.b _identityModelStore) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        Intrinsics.checkNotNullParameter(_operationRepo, "_operationRepo");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        this.f4573a = _applicationService;
        this.f4574b = _prefs;
        this.f4575c = _operationRepo;
        this.f4576d = _configModelStore;
        this.f4577e = _identityModelStore;
        this.f4582j = new ArrayList();
        this.f4583k = true;
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        b();
    }

    public final void a(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        J9.a aVar = this.f4574b;
        Pb.b bVar = this.f4577e;
        try {
            if (this.f4581i == null) {
                Method methodB = C0058a.b(f4570m, f4572o);
                this.f4581i = methodB;
                Intrinsics.c(methodB);
                methodB.setAccessible(true);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Method method = this.f4581i;
            Intrinsics.c(method);
            Object objInvoke = method.invoke(this.f4579g, 3, this.f4573a.f().getPackageName(), "inapp", bundle);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle2 = (Bundle) objInvoke;
            if (bundle2.getInt("RESPONSE_CODE") == 0) {
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.c(stringArrayList);
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(it.next());
                    String string = jSONObject.getString("productId");
                    String string2 = jSONObject.getString("price_currency_code");
                    BigDecimal bigDecimalDivide = new BigDecimal(jSONObject.getString("price_amount_micros")).divide(new BigDecimal(1000000));
                    Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
                    Intrinsics.c(string);
                    Intrinsics.c(string2);
                    linkedHashMap.put(string, new h(string, string2, bigDecimalDivide));
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str : arrayList) {
                    if (linkedHashMap.containsKey(str)) {
                        Object obj = linkedHashMap.get(str);
                        Intrinsics.c(obj);
                        arrayList3.add(obj);
                    }
                }
                if (arrayList3.isEmpty()) {
                    return;
                }
                this.f4575c.b(new n(this.f4576d.f().getAppId(), bVar.f().getOnesignalId(), bVar.f().getExternalId(), this.f4583k, new BigDecimal(0), arrayList3), false);
                ArrayList arrayList4 = this.f4582j;
                arrayList4.addAll(arrayList2);
                aVar.f("GTPlayerPurchases", "purchaseTokens", arrayList4.toString());
                aVar.h("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                this.f4583k = false;
                this.f4584l = false;
            }
        } catch (Throwable th) {
            S9.a.i("Failed to track IAP purchases", th);
        }
    }

    public final void b() {
        if (this.f4578f != null) {
            if (this.f4579g == null || this.f4584l) {
                return;
            }
            new Thread(new m(this, 3)).start();
            return;
        }
        b bVar = new b();
        this.f4578f = bVar;
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        this.f4573a.f().getApplicationContext().bindService(intent, bVar, 1);
    }

    @Override // M9.b
    public final void start() {
        boolean z10 = true;
        J9.a aVar = this.f4574b;
        e eVar = this.f4573a;
        Context context = eVar.f();
        f4570m.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (f4571n == -99) {
            f4571n = context.checkCallingOrSelfPermission("com.android.vending.BILLING");
        }
        try {
            if (f4571n == 0) {
                f4572o = Class.forName("com.android.vending.billing.IInAppBillingService");
            }
            if (f4571n == 0) {
                try {
                    JSONArray jSONArray = new JSONArray(aVar.b("GTPlayerPurchases", "purchaseTokens", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        this.f4582j.add(jSONArray.get(i10).toString());
                    }
                    if (jSONArray.length() != 0) {
                        z10 = false;
                    }
                    this.f4583k = z10;
                    if (z10) {
                        Boolean boolA = aVar.a("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                        Intrinsics.c(boolA);
                        this.f4583k = boolA.booleanValue();
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                eVar.d(this);
                b();
            }
        } catch (Throwable unused) {
            f4571n = 0;
        }
    }

    @Override // p215n9.d
    public final void u() {
    }
}
