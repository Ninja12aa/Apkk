package e3;

import J5.M;
import R2.C;
import S0.f0;
import X4.B;
import X4.C0308h;
import X4.s;
import X4.u;
import X4.y;
import Y4.C0329g;
import Y4.C0332j;
import Y4.C0333k;
import Y4.C0340s;
import Y4.W;
import a1.InterfaceC0357i;
import a1.w;
import android.database.sqlite.SQLiteDatabase;
import android.net.http.SslError;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import e7.C0700l;
import e7.C0704p;
import e7.InterfaceC0708u;
import e7.K;
import g3.InterfaceC0754b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import r2.AbstractC1198l;
import u7.AbstractC1330t;
import u7.C1311a;
import u7.C1313c;
import u7.C1316f;
import u7.C1318h;
import u7.C1325o;
import u7.C1326p;
import u7.C1329s;
import u7.EnumC1305M;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements InterfaceC0754b, Z6.b, InterfaceC0357i, Z6.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11555b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f11554a = i9;
        this.f11555b = obj;
    }

    @Override // a1.InterfaceC0357i
    public long a(long j9) {
        return AbstractC1527v.j((j9 * r0.f8392e) / 1000000, 0L, ((w) this.f11555b).f8397j - 1);
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        switch (this.f11554a) {
            case 0:
                f3.h hVar = (f3.h) ((i) this.f11555b).f11567i;
                SQLiteDatabase a2 = hVar.a();
                a2.beginTransaction();
                try {
                    a2.compileStatement("DELETE FROM log_event_dropped").execute();
                    a2.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + hVar.f11958b.d()).execute();
                    a2.setTransactionSuccessful();
                    a2.endTransaction();
                    return null;
                } catch (Throwable th) {
                    a2.endTransaction();
                    throw th;
                }
            default:
                j jVar = (j) this.f11555b;
                Iterator it = ((Iterable) ((f3.h) jVar.f11569b).c(new f0(22))).iterator();
                while (it.hasNext()) {
                    jVar.f11570c.a((Y2.i) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // Z6.c
    public void h(Object obj) {
        switch (this.f11554a) {
            case 8:
                boolean z8 = obj instanceof List;
                long j9 = ((C1318h) this.f11555b).f16670a;
                if (!z8) {
                    p8.a.e(new C1311a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference'.", StringUtils.EMPTY));
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j9);
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj2, (String) obj3, (String) list.get(2)));
                        Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j9);
                        break;
                    }
                }
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                boolean z9 = obj instanceof List;
                Object obj4 = ((C1316f) this.f11555b).f16668b;
                if (!z9) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance'.", StringUtils.EMPTY, "AndroidMessage", obj4);
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj5 = list2.get(0);
                        k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list2.get(1);
                        k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj5, (String) obj6, (String) list2.get(2)), "AndroidMessage", obj4);
                        break;
                    }
                }
                break;
            case 10:
                boolean z10 = obj instanceof List;
                Object obj7 = ((C1316f) this.f11555b).f16668b;
                if (!z10) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance'.", StringUtils.EMPTY, "Certificate", obj7);
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj8 = list3.get(0);
                        k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list3.get(1);
                        k.d(obj9, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj8, (String) obj9, (String) list3.get(2)), "Certificate", obj7);
                        break;
                    }
                }
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                boolean z11 = obj instanceof List;
                Object obj10 = ((C1316f) this.f11555b).f16668b;
                if (!z11) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance'.", StringUtils.EMPTY, "ClientCertRequest", obj10);
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj11 = list4.get(0);
                        k.d(obj11, "null cannot be cast to non-null type kotlin.String");
                        Object obj12 = list4.get(1);
                        k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj11, (String) obj12, (String) list4.get(2)), "ClientCertRequest", obj10);
                        break;
                    }
                }
                break;
            case 12:
                boolean z12 = obj instanceof List;
                Object obj13 = ((C1316f) this.f11555b).f16668b;
                if (!z12) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance'.", StringUtils.EMPTY, "ConsoleMessage", obj13);
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj14 = list5.get(0);
                        k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list5.get(1);
                        k.d(obj15, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj14, (String) obj15, (String) list5.get(2)), "ConsoleMessage", obj13);
                        break;
                    }
                }
                break;
            case 13:
                boolean z13 = obj instanceof List;
                Object obj16 = ((C1316f) this.f11555b).f16668b;
                if (!z13) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance'.", StringUtils.EMPTY, "CookieManager", obj16);
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj17 = list6.get(0);
                        k.d(obj17, "null cannot be cast to non-null type kotlin.String");
                        Object obj18 = list6.get(1);
                        k.d(obj18, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj17, (String) obj18, (String) list6.get(2)), "CookieManager", obj16);
                        break;
                    }
                }
                break;
            case 14:
                boolean z14 = obj instanceof List;
                Object obj19 = ((C1316f) this.f11555b).f16668b;
                if (!z14) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance'.", StringUtils.EMPTY, "CustomViewCallback", obj19);
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj20 = list7.get(0);
                        k.d(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list7.get(1);
                        k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj20, (String) obj21, (String) list7.get(2)), "CustomViewCallback", obj19);
                        break;
                    }
                }
                break;
            case 15:
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
            case 26:
            default:
                boolean z15 = obj instanceof List;
                Object obj22 = ((C1316f) this.f11555b).f16668b;
                if (!z15) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance'.", StringUtils.EMPTY, "WebResourceError", obj22);
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj23 = list8.get(0);
                        k.d(obj23, "null cannot be cast to non-null type kotlin.String");
                        Object obj24 = list8.get(1);
                        k.d(obj24, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj23, (String) obj24, (String) list8.get(2)), "WebResourceError", obj22);
                        break;
                    }
                }
                break;
            case 16:
                boolean z16 = obj instanceof List;
                Object obj25 = ((C1316f) this.f11555b).f16668b;
                if (!z16) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance'.", StringUtils.EMPTY, "FileChooserParams", obj25);
                    break;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj26 = list9.get(0);
                        k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list9.get(1);
                        k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj26, (String) obj27, (String) list9.get(2)), "FileChooserParams", obj25);
                        break;
                    }
                }
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                boolean z17 = obj instanceof List;
                Object obj28 = ((C1316f) this.f11555b).f16668b;
                if (!z17) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance'.", StringUtils.EMPTY, "FlutterAssetManager", obj28);
                    break;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj29 = list10.get(0);
                        k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                        Object obj30 = list10.get(1);
                        k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj29, (String) obj30, (String) list10.get(2)), "FlutterAssetManager", obj28);
                        break;
                    }
                }
                break;
            case 18:
                boolean z18 = obj instanceof List;
                Object obj31 = ((C1316f) this.f11555b).f16668b;
                if (!z18) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance'.", StringUtils.EMPTY, "GeolocationPermissionsCallback", obj31);
                    break;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj32 = list11.get(0);
                        k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list11.get(1);
                        k.d(obj33, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj32, (String) obj33, (String) list11.get(2)), "GeolocationPermissionsCallback", obj31);
                        break;
                    }
                }
                break;
            case 19:
                boolean z19 = obj instanceof List;
                Object obj34 = ((C1316f) this.f11555b).f16668b;
                if (!z19) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance'.", StringUtils.EMPTY, "HttpAuthHandler", obj34);
                    break;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        Object obj35 = list12.get(0);
                        k.d(obj35, "null cannot be cast to non-null type kotlin.String");
                        Object obj36 = list12.get(1);
                        k.d(obj36, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj35, (String) obj36, (String) list12.get(2)), "HttpAuthHandler", obj34);
                        break;
                    }
                }
                break;
            case 21:
                boolean z20 = obj instanceof List;
                Object obj37 = ((C1316f) this.f11555b).f16668b;
                if (!z20) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance'.", StringUtils.EMPTY, "PermissionRequest", obj37);
                    break;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        Object obj38 = list13.get(0);
                        k.d(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list13.get(1);
                        k.d(obj39, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj38, (String) obj39, (String) list13.get(2)), "PermissionRequest", obj37);
                        break;
                    }
                }
                break;
            case 22:
                boolean z21 = obj instanceof List;
                Object obj40 = ((C1316f) this.f11555b).f16668b;
                if (!z21) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance'.", StringUtils.EMPTY, "PrivateKey", obj40);
                    break;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() > 1) {
                        Object obj41 = list14.get(0);
                        k.d(obj41, "null cannot be cast to non-null type kotlin.String");
                        Object obj42 = list14.get(1);
                        k.d(obj42, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj41, (String) obj42, (String) list14.get(2)), "PrivateKey", obj40);
                        break;
                    }
                }
                break;
            case 23:
                boolean z22 = obj instanceof List;
                Object obj43 = ((C1316f) this.f11555b).f16668b;
                if (!z22) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance'.", StringUtils.EMPTY, "SslCertificate", obj43);
                    break;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() > 1) {
                        Object obj44 = list15.get(0);
                        k.d(obj44, "null cannot be cast to non-null type kotlin.String");
                        Object obj45 = list15.get(1);
                        k.d(obj45, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj44, (String) obj45, (String) list15.get(2)), "SslCertificate", obj43);
                        break;
                    }
                }
                break;
            case 24:
                boolean z23 = obj instanceof List;
                Object obj46 = ((C1316f) this.f11555b).f16668b;
                if (!z23) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance'.", StringUtils.EMPTY, "SslCertificateDName", obj46);
                    break;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() > 1) {
                        Object obj47 = list16.get(0);
                        k.d(obj47, "null cannot be cast to non-null type kotlin.String");
                        Object obj48 = list16.get(1);
                        k.d(obj48, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj47, (String) obj48, (String) list16.get(2)), "SslCertificateDName", obj46);
                        break;
                    }
                }
                break;
            case 25:
                boolean z24 = obj instanceof List;
                Object obj49 = ((C1316f) this.f11555b).f16668b;
                if (!z24) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance'.", StringUtils.EMPTY, "SslError", obj49);
                    break;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() > 1) {
                        Object obj50 = list17.get(0);
                        k.d(obj50, "null cannot be cast to non-null type kotlin.String");
                        Object obj51 = list17.get(1);
                        k.d(obj51, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj50, (String) obj51, (String) list17.get(2)), "SslError", obj49);
                        break;
                    }
                }
                break;
            case 27:
                boolean z25 = obj instanceof List;
                Object obj52 = ((C1316f) this.f11555b).f16668b;
                if (!z25) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance'.", StringUtils.EMPTY, "SslErrorHandler", obj52);
                    break;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() > 1) {
                        Object obj53 = list18.get(0);
                        k.d(obj53, "null cannot be cast to non-null type kotlin.String");
                        Object obj54 = list18.get(1);
                        k.d(obj54, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj53, (String) obj54, (String) list18.get(2)), "SslErrorHandler", obj52);
                        break;
                    }
                }
                break;
            case 28:
                boolean z26 = obj instanceof List;
                Object obj55 = ((C1316f) this.f11555b).f16668b;
                if (!z26) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance'.", StringUtils.EMPTY, "View", obj55);
                    break;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() > 1) {
                        Object obj56 = list19.get(0);
                        k.d(obj56, "null cannot be cast to non-null type kotlin.String");
                        Object obj57 = list19.get(1);
                        k.d(obj57, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj56, (String) obj57, (String) list19.get(2)), "View", obj55);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.b
    public void t(Object obj, C c3) {
        Task<W> zza;
        List K8;
        List K9;
        List K10;
        switch (this.f11554a) {
            case 2:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                String str = (String) arrayList2.get(0);
                K k2 = (K) arrayList2.get(1);
                String str2 = (String) arrayList2.get(2);
                C0704p c0704p = new C0704p(arrayList, c3, 29);
                ((C0700l) ((InterfaceC0708u) this.f11555b)).getClass();
                C0332j c0332j = (C0332j) C0700l.f11803c.get(str);
                if (c0332j == null) {
                    c0704p.a(AbstractC1198l.v(new Exception("Resolver not found")));
                    return;
                }
                Object yVar = k2 != null ? new y(u.k(k2.f11716a, k2.f11717b)) : (s) C0700l.f11804d.get(str2);
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0332j.f7983c));
                firebaseAuth.getClass();
                D.g(yVar);
                C0333k c0333k = c0332j.f7982b;
                D.g(c0333k);
                boolean z8 = yVar instanceof y;
                C0329g c0329g = c0332j.f7985e;
                if (z8) {
                    String str3 = c0333k.f7988b;
                    D.d(str3);
                    zza = firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g, (y) yVar, str3, new C0308h(firebaseAuth));
                } else {
                    if (!(yVar instanceof B)) {
                        throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
                    }
                    String str4 = c0333k.f7988b;
                    D.d(str4);
                    zza = firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g, (B) yVar, str4, firebaseAuth.f10932k, new C0308h(firebaseAuth));
                }
                zza.continueWithTask(new C0340s(c0332j, 2)).addOnCompleteListener(new M(c0704p, 23));
                return;
            case 15:
                C1326p c1326p = (C1326p) this.f11555b;
                k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                k.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C1313c) c1326p.f16692a.f1097b).a(new C1325o(c1326p), ((Long) obj2).longValue());
                    K8 = AbstractC1198l.m(null);
                } catch (Throwable th) {
                    if (th instanceof C1311a) {
                        C1311a c1311a = th;
                        K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                    } else {
                        K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                    }
                }
                c3.h(K8);
                return;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                C1326p c1326p2 = (C1326p) this.f11555b;
                k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                long longValue = ((Long) obj3).longValue();
                Object obj4 = list.get(1);
                k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    ((C1313c) c1326p2.f16692a.f1097b).a(new C1329s((String) obj4, c1326p2), longValue);
                    K9 = AbstractC1198l.m(null);
                } catch (Throwable th2) {
                    if (th2 instanceof C1311a) {
                        C1311a c1311a2 = th2;
                        K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                    } else {
                        K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                    }
                }
                c3.h(K9);
                return;
            default:
                C1326p c1326p3 = (C1326p) this.f11555b;
                k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                int i9 = 0;
                Object obj5 = list2.get(0);
                k.d(obj5, "null cannot be cast to non-null type android.net.http.SslError");
                SslError sslError = (SslError) obj5;
                Object obj6 = list2.get(1);
                k.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                EnumC1305M enumC1305M = (EnumC1305M) obj6;
                try {
                } catch (Throwable th3) {
                    if (th3 instanceof C1311a) {
                        C1311a c1311a3 = th3;
                        K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                    } else {
                        K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                    }
                }
                switch (enumC1305M.ordinal()) {
                    case 0:
                        i9 = 4;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 1:
                        i9 = 1;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 2:
                        i9 = 2;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 3:
                        i9 = 5;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 4:
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 5:
                        i9 = 3;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                    case 6:
                        c1326p3.f16692a.getClass();
                        throw new IllegalArgumentException(enumC1305M + " doesn't represent a native value.");
                    default:
                        i9 = -1;
                        K10 = AbstractC1198l.m(Boolean.valueOf(sslError.hasError(i9)));
                        c3.h(K10);
                        return;
                }
        }
    }
}
