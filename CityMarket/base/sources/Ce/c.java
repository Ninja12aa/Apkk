package Ce;

import N5.C0924e;
import N5.InterfaceC0921b;
import N5.x;
import W5.C1246k;
import android.app.PendingIntent;
import android.location.Location;
import android.util.Log;
import android.webkit.JsPromptResult;
import androidx.camera.camera2.impl.e1;
import com.emarsys.mobileengage.api.geofence.TriggerType;
import com.google.android.gms.internal.identity.C1546x;
import com.google.android.gms.internal.identity.b0;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.m;
import p234oc.r;
import p243p5.a;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;
import p316te.InterfaceC3301r0;
import p316te.M;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1087c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f1085a = i10;
        this.f1086b = obj;
        this.f1087c = obj2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p004a4.b geofenceResponse;
        switch (this.f1085a) {
            case 0:
                ((d) this.f1086b).b(((d.a) this.f1087c).f1090b);
                return Unit.f31176a;
            case 1:
                Location currentLocation = (Location) obj;
                Z3.a aVar = (Z3.a) this.f1086b;
                aVar.f10193p = currentLocation;
                if (currentLocation != null && (geofenceResponse = aVar.f10191n) != null) {
                    Z3.e eVar = aVar.f10183f;
                    eVar.getClass();
                    Intrinsics.checkNotNullParameter(currentLocation, "currentLocation");
                    Intrinsics.checkNotNullParameter(geofenceResponse, "geofenceResponse");
                    List<p004a4.a> list = geofenceResponse.f10505a;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        u.q(((p004a4.a) it.next()).f10504c, arrayList);
                    }
                    List listE0 = CollectionsKt.e0(arrayList, new Z3.d(currentLocation));
                    int size = listE0.size();
                    int i10 = eVar.f10207a;
                    if (i10 <= size) {
                        listE0 = listE0.subList(0, i10);
                    }
                    ArrayList arrayListJ0 = CollectionsKt.j0(listE0);
                    aVar.f10192o = arrayListJ0;
                    Q3.a aVar2 = (Q3.a) CollectionsKt.P(arrayListJ0);
                    float[] fArr = {1.0f};
                    Location location = aVar.f10193p;
                    Intrinsics.c(location);
                    double latitude = location.getLatitude();
                    Location location2 = aVar.f10193p;
                    Intrinsics.c(location2);
                    Location.distanceBetween(latitude, location2.getLongitude(), aVar2.f6112b, aVar2.f6113c, fArr);
                    double d10 = ((double) fArr[0]) - aVar2.f6114d;
                    p004a4.b bVar = aVar.f10191n;
                    Intrinsics.c(bVar);
                    double dAbs = Math.abs(d10 * bVar.f10506b);
                    Location location3 = aVar.f10193p;
                    Intrinsics.c(location3);
                    double latitude2 = location3.getLatitude();
                    Location location4 = aVar.f10193p;
                    Intrinsics.c(location4);
                    arrayListJ0.add(new Q3.a("refreshArea", latitude2, location4.getLongitude(), dAbs, null, C2979o.c(new Q3.b("refreshAreaTriggerId", TriggerType.EXIT, 0, new JSONObject()))));
                    ArrayList<Q3.a> geofences = aVar.f10192o;
                    Intrinsics.checkNotNullParameter(geofences, "geofences");
                    ArrayList arrayList2 = new ArrayList(q.m(geofences, 10));
                    for (Q3.a aVar3 : geofences) {
                        InterfaceC0921b.a aVar4 = new InterfaceC0921b.a();
                        String str = aVar3.f6111a;
                        C3247p.i(str, "Request ID can't be set to null");
                        aVar4.f5014a = str;
                        float f10 = (float) aVar3.f6114d;
                        double d11 = aVar3.f6112b;
                        boolean z10 = d11 >= -90.0d && d11 <= 90.0d;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(d11).length() + 18);
                        sb2.append("Invalid latitude: ");
                        sb2.append(d11);
                        C3247p.a(sb2.toString(), z10);
                        double d12 = aVar3.f6113c;
                        boolean z11 = d12 >= -180.0d && d12 <= 180.0d;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(d12).length() + 19);
                        sb3.append("Invalid longitude: ");
                        sb3.append(d12);
                        C3247p.a(sb3.toString(), z11);
                        boolean z12 = f10 > 0.0f;
                        StringBuilder sb4 = new StringBuilder(String.valueOf(f10).length() + 16);
                        sb4.append("Invalid radius: ");
                        sb4.append(f10);
                        C3247p.a(sb4.toString(), z12);
                        aVar4.f5016c = d11;
                        aVar4.f5017d = d12;
                        aVar4.f5018e = f10;
                        aVar4.f5015b = -1L;
                        if (aVar4.f5014a == null) {
                            throw new IllegalArgumentException("Request ID not set.");
                        }
                        arrayList2.add(new b0(aVar4.f5014a, 3, (short) 1, aVar4.f5016c, aVar4.f5017d, aVar4.f5018e, aVar4.f5015b, 0, -1));
                    }
                    C0924e.a aVar5 = new C0924e.a();
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        boolean zHasNext = it2.hasNext();
                        ArrayList arrayList3 = aVar5.f5024a;
                        if (zHasNext) {
                            InterfaceC0921b interfaceC0921b = (InterfaceC0921b) it2.next();
                            C3247p.a("Geofence must be created using Geofence.Builder.", interfaceC0921b instanceof b0);
                            arrayList3.add((b0) interfaceC0921b);
                        } else {
                            aVar5.f5025b = (aVar.f10195r ? 1 : 0) & 7;
                            C3247p.a("No geofence has been added to this request.", !arrayList3.isEmpty());
                            final C0924e c0924e = new C0924e(new ArrayList(arrayList3), aVar5.f5025b, null);
                            Intrinsics.checkNotNullExpressionValue(c0924e, "build(...)");
                            final PendingIntent pendingIntent = (PendingIntent) aVar.f10194q.getValue();
                            C1546x c1546x = (C1546x) aVar.f10184g;
                            c1546x.getClass();
                            AbstractC3218t.a aVarA = AbstractC3218t.a();
                            aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.location.y
                                @Override // p259q5.InterfaceC3213q
                                public final void b(a.b bVar2, C1246k c1246k) {
                                    T t10 = (T) bVar2;
                                    t10.getClass();
                                    boolean zG = t10.G(x.f5056c);
                                    C0924e c0924e2 = c0924e;
                                    PendingIntent pendingIntent2 = pendingIntent;
                                    if (zG) {
                                        ((w0) t10.y()).O3(c0924e2, pendingIntent2, new G(null, c1246k));
                                    } else {
                                        ((w0) t10.y()).O1(c0924e2, pendingIntent2, new F(c1246k));
                                    }
                                }
                            };
                            aVarA.f35178d = 2424;
                            c1546x.h(1, aVarA.a());
                            Z3.a.k(aVar, H.d(new Pair("registeredGeofences", Integer.valueOf(arrayList2.size()))));
                        }
                    }
                }
                p304t2.a aVar6 = (p304t2.a) this.f1087c;
                if (aVar6 != null) {
                    aVar6.a(null);
                }
                return Unit.f31176a;
            case 2:
                e1 e1Var = (e1) this.f1086b;
                InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) this.f1087c;
                synchronized (e1Var.f12152m) {
                    e1Var.f12165z.remove(interfaceC3301r0);
                }
                return Unit.f31176a;
            case 3:
                return ((WebChromeClientProxyApi.WebChromeClientImpl) this.f1086b).lambda$onJsPrompt$10((JsPromptResult) this.f1087c, (ResultCompat) obj);
            case 4:
                Throwable throwable = (Throwable) obj;
                int i11 = MainActivity.f26368x;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Log.e(((MainActivity) this.f1086b).f26370v, "Error updating session: " + throwable.getMessage());
                ((MethodChannel.Result) this.f1087c).error("UPDATE_SESSION_ERROR", "Failed to update session", throwable.getMessage());
                return Unit.f31176a;
            case 5:
                int i12 = (Integer) obj;
                if (((m) this.f1087c).f34058q != null) {
                    i12 = 2;
                }
                Intrinsics.c(i12);
                ((r) this.f1086b).invoke(i12);
                return Unit.f31176a;
            case 6:
                ((p332ue.d) this.f1086b).f36578c.removeCallbacks((RunnableC2457z) this.f1087c);
                return Unit.f31176a;
            default:
                Throwable th = (Throwable) obj;
                h0.b.a aVar7 = (h0.b.a) this.f1086b;
                if (th == null) {
                    aVar7.a(((M) this.f1087c).e());
                } else if (th instanceof CancellationException) {
                    aVar7.b();
                } else {
                    aVar7.c(th);
                }
                return Unit.f31176a;
        }
    }
}
