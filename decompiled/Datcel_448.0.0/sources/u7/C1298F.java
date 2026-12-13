package u7;

import java.util.List;
import org.apache.tika.utils.StringUtils;
import x7.C1502k;

/* renamed from: u7.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1298F implements Z6.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O7.j f16584b;

    public /* synthetic */ C1298F(O7.j jVar, int i9) {
        this.f16583a = i9;
        this.f16584b = jVar;
    }

    @Override // Z6.c
    public final void h(Object obj) {
        switch (this.f16583a) {
            case 0:
                boolean z8 = obj instanceof List;
                I7.l lVar = (I7.l) this.f16584b.f5204b;
                if (!z8) {
                    lVar.invoke(new C1304L(p8.a.e(new C1311a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt'.", StringUtils.EMPTY))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        lVar.invoke(new C1304L((String) list.get(0)));
                        break;
                    } else {
                        Object obj2 = list.get(0);
                        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        lVar.invoke(new C1304L(p8.a.e(new C1311a((String) obj2, (String) obj3, (String) list.get(2)))));
                        break;
                    }
                }
            case 1:
                boolean z9 = obj instanceof List;
                I7.l lVar2 = (I7.l) this.f16584b.f5204b;
                if (!z9) {
                    lVar2.invoke(new C1304L(p8.a.e(new C1311a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert'.", StringUtils.EMPTY))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        lVar2.invoke(new C1304L(C1502k.f17666a));
                        break;
                    } else {
                        Object obj4 = list2.get(0);
                        kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                        lVar2.invoke(new C1304L(p8.a.e(new C1311a((String) obj4, (String) obj5, (String) list2.get(2)))));
                        break;
                    }
                }
            case 2:
                boolean z10 = obj instanceof List;
                I7.l lVar3 = (I7.l) this.f16584b.f5204b;
                if (!z10) {
                    lVar3.invoke(new C1304L(p8.a.e(new C1311a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser'.", StringUtils.EMPTY))));
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        if (list3.get(0) != null) {
                            Object obj6 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            lVar3.invoke(new C1304L((List) obj6));
                            break;
                        } else {
                            lVar3.invoke(new C1304L(p8.a.e(new C1311a("null-error", "Flutter api returned null value for non-null return value.", StringUtils.EMPTY))));
                            break;
                        }
                    } else {
                        Object obj7 = list3.get(0);
                        kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                        Object obj8 = list3.get(1);
                        kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                        lVar3.invoke(new C1304L(p8.a.e(new C1311a((String) obj7, (String) obj8, (String) list3.get(2)))));
                        break;
                    }
                }
            default:
                boolean z11 = obj instanceof List;
                I7.l lVar4 = (I7.l) this.f16584b.f5204b;
                if (!z11) {
                    lVar4.invoke(new C1304L(p8.a.e(new C1311a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm'.", StringUtils.EMPTY))));
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        if (list4.get(0) != null) {
                            Object obj9 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            lVar4.invoke(new C1304L((Boolean) obj9));
                            break;
                        } else {
                            lVar4.invoke(new C1304L(p8.a.e(new C1311a("null-error", "Flutter api returned null value for non-null return value.", StringUtils.EMPTY))));
                            break;
                        }
                    } else {
                        Object obj10 = list4.get(0);
                        kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list4.get(1);
                        kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.String");
                        lVar4.invoke(new C1304L(p8.a.e(new C1311a((String) obj10, (String) obj11, (String) list4.get(2)))));
                        break;
                    }
                }
        }
    }
}
