package u7;

import android.util.Log;
import android.view.View;
import android.webkit.WebStorage;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import q.C1124m;
import r2.AbstractC1198l;
import v7.InterfaceC1399c;
import x1.C1436a;
import x4.C1447H;
import y0.InterfaceC1511f;

/* renamed from: u7.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1300H implements Z6.c, Z6.b, InterfaceC1399c, InterfaceC1511f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16588b;

    public /* synthetic */ C1300H(Object obj, int i9) {
        this.f16587a = i9;
        this.f16588b = obj;
    }

    @Override // v7.InterfaceC1399c
    public boolean a(View view) {
        int i9 = 0;
        while (true) {
            Class[] clsArr = (Class[]) this.f16588b;
            if (i9 >= clsArr.length) {
                return false;
            }
            if (clsArr[i9].isInstance(view)) {
                return true;
            }
            i9++;
        }
    }

    @Override // y0.InterfaceC1511f
    public void accept(Object obj) {
        C1436a c1436a = (C1436a) obj;
        switch (this.f16587a) {
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                x1.h hVar = (x1.h) this.f16588b;
                hVar.getClass();
                x1.g gVar = new x1.g(c1436a.f17439b, C1124m.l(c1436a.f17440c, c1436a.f17438a));
                hVar.f17453c.add(gVar);
                long j9 = hVar.f17460j;
                if (j9 == -9223372036854775807L || c1436a.f17441d >= j9) {
                    hVar.b(gVar);
                    break;
                }
                break;
            default:
                ((C1447H) this.f16588b).a(c1436a);
                break;
        }
    }

    @Override // Z6.c
    public void h(Object obj) {
        switch (this.f16587a) {
            case 0:
                boolean z8 = obj instanceof List;
                Object obj2 = ((C1316f) this.f16588b).f16668b;
                if (!z8) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance'.", StringUtils.EMPTY, "WebResourceRequest", obj2);
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj3 = list.get(0);
                        kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        Object obj4 = list.get(1);
                        kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj3, (String) obj4, (String) list.get(2)), "WebResourceRequest", obj2);
                        break;
                    }
                }
                break;
            case 1:
                boolean z9 = obj instanceof List;
                Object obj5 = ((C1316f) this.f16588b).f16668b;
                if (!z9) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance'.", StringUtils.EMPTY, "WebResourceResponse", obj5);
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj6 = list2.get(0);
                        kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list2.get(1);
                        kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj6, (String) obj7, (String) list2.get(2)), "WebResourceResponse", obj5);
                        break;
                    }
                }
                break;
            case 2:
                boolean z10 = obj instanceof List;
                Object obj8 = ((C1316f) this.f16588b).f16668b;
                if (!z10) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance'.", StringUtils.EMPTY, "WebSettings", obj8);
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj9 = list3.get(0);
                        kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list3.get(1);
                        kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj9, (String) obj10, (String) list3.get(2)), "WebSettings", obj8);
                        break;
                    }
                }
                break;
            case 3:
                boolean z11 = obj instanceof List;
                Object obj11 = ((C1316f) this.f16588b).f16668b;
                if (!z11) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance'.", StringUtils.EMPTY, "WebStorage", obj11);
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj12 = list4.get(0);
                        kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list4.get(1);
                        kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj12, (String) obj13, (String) list4.get(2)), "WebStorage", obj11);
                        break;
                    }
                }
                break;
            case 4:
            case 7:
            default:
                boolean z12 = obj instanceof List;
                Object obj14 = ((C1316f) this.f16588b).f16668b;
                if (!z12) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance'.", StringUtils.EMPTY, "X509Certificate", obj14);
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj15 = list5.get(0);
                        kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.String");
                        Object obj16 = list5.get(1);
                        kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj15, (String) obj16, (String) list5.get(2)), "X509Certificate", obj14);
                        break;
                    }
                }
                break;
            case 5:
                boolean z13 = obj instanceof List;
                Object obj17 = ((C1316f) this.f16588b).f16668b;
                if (!z13) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance'.", StringUtils.EMPTY, "WebView", obj17);
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj18 = list6.get(0);
                        kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list6.get(1);
                        kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj18, (String) obj19, (String) list6.get(2)), "WebView", obj17);
                        break;
                    }
                }
                break;
            case 6:
                boolean z14 = obj instanceof List;
                Object obj20 = ((C1316f) this.f16588b).f16668b;
                if (!z14) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance'.", StringUtils.EMPTY, "WebViewClient", obj20);
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj21 = list7.get(0);
                        kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                        Object obj22 = list7.get(1);
                        kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj21, (String) obj22, (String) list7.get(2)), "WebViewClient", obj20);
                        break;
                    }
                }
                break;
            case 8:
                boolean z15 = obj instanceof List;
                Object obj23 = ((C1316f) this.f16588b).f16668b;
                if (!z15) {
                    AbstractC1330t.k("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance'.", StringUtils.EMPTY, "WebViewPoint", obj23);
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj24 = list8.get(0);
                        kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list8.get(1);
                        kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.String");
                        h.e.o(new C1311a((String) obj24, (String) obj25, (String) list8.get(2)), "WebViewPoint", obj23);
                        break;
                    }
                }
                break;
        }
    }

    @Override // Z6.b
    public void t(Object obj, R2.C c3) {
        List K8;
        List K9;
        switch (this.f16587a) {
            case 4:
                C1319i c1319i = (C1319i) this.f16588b;
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C1313c) c1319i.f16671a.f1097b).a(WebStorage.getInstance(), ((Long) obj2).longValue());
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
                break;
            default:
                C1323m c1323m = (C1323m) this.f16588b;
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C1313c) c1323m.f16684a.f1097b).a(new V(c1323m), ((Long) obj3).longValue());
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
                break;
        }
    }
}
