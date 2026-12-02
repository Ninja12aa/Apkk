package i1;

import G5.i;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s5.C1678f;
import t5.AbstractC1730i;
import t5.AbstractC1731j;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1043a implements InterfaceC0783a, d {

    /* renamed from: H, reason: collision with root package name */
    public MethodChannel f7707H;

    /* renamed from: L, reason: collision with root package name */
    public Context f7708L;

    /* renamed from: M, reason: collision with root package name */
    public final List f7709M = AbstractC1730i.d(new C1044b(EnumC1045c.google, "Google Maps", "com.google.android.apps.maps", "geo://"), new C1044b(EnumC1045c.googleGo, "Google Maps Go", "com.google.android.apps.mapslite", "geo://"), new C1044b(EnumC1045c.amap, "Amap", "com.autonavi.minimap", "iosamap://"), new C1044b(EnumC1045c.baidu, "Baidu Maps", "com.baidu.BaiduMap", "baidumap://"), new C1044b(EnumC1045c.waze, "Waze", "com.waze", "waze://"), new C1044b(EnumC1045c.yandexNavi, "Yandex Navigator", "ru.yandex.yandexnavi", "yandexnavi://"), new C1044b(EnumC1045c.yandexMaps, "Yandex Maps", "ru.yandex.yandexmaps", "yandexmaps://"), new C1044b(EnumC1045c.citymapper, "Citymapper", "com.citymapper.app.release", "citymapper://"), new C1044b(EnumC1045c.osmand, "OsmAnd", "net.osmand", "osmandmaps://"), new C1044b(EnumC1045c.osmandplus, "OsmAnd+", "net.osmand.plus", "osmandmaps://"), new C1044b(EnumC1045c.doubleGis, "2GIS", "ru.dublgis.dgismobile", "dgis://"), new C1044b(EnumC1045c.tencent, "Tencent (QQ Maps)", "com.tencent.map", "qqmap://"), new C1044b(EnumC1045c.here, "HERE WeGo", "com.here.app.maps", "here-location://"), new C1044b(EnumC1045c.petal, "Petal Maps", "com.huawei.maps.app", "petalmaps://"), new C1044b(EnumC1045c.tomtomgo, "TomTom Go", "com.tomtom.gplay.navapp", "tomtomgo://"), new C1044b(EnumC1045c.tomtomgofleet, "TomTom Go Fleet", "com.tomtom.gplay.navapp.gofleet", "tomtomgofleet://"), new C1044b(EnumC1045c.sygicTruck, "Sygic Truck", "com.sygic.truck", "com.sygic.aura://"), new C1044b(EnumC1045c.copilot, "CoPilot", "com.alk.copilot.mapviewer", "copilot://"), new C1044b(EnumC1045c.flitsmeister, "Flitsmeister", "nl.flitsmeister", "flitsmeister://"), new C1044b(EnumC1045c.truckmeister, "Truckmeister", "nl.flitsmeister.flux", "truckmeister://"), new C1044b(EnumC1045c.naver, "Naver Map", "com.nhn.android.nmap", "nmap://"), new C1044b(EnumC1045c.kakao, "Kakao Maps", "net.daum.android.map", "kakaomap://"), new C1044b(EnumC1045c.tmap, "TMap", "com.skt.tmap.ku", "tmap://"), new C1044b(EnumC1045c.mapyCz, "Mapy CZ", "cz.seznam.mapy", "https://"), new C1044b(EnumC1045c.mappls, "Mappls MapmyIndia", "com.mmi.maps", "mappls://"));

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f7709M) {
            C1044b c1044b = (C1044b) obj;
            Context context = this.f7708L;
            Intent intent = null;
            if (context != null) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    intent = packageManager.getLaunchIntentForPackage(c1044b.f7712c);
                }
                if (intent != null) {
                    arrayList.add(obj);
                }
            } else {
                i.i("context");
                throw null;
            }
        }
        return arrayList;
    }

    public final boolean b(String str) {
        ArrayList a6 = a();
        if (!a6.isEmpty()) {
            Iterator it = a6.iterator();
            while (it.hasNext()) {
                if (i.a(((C1044b) it.next()).f7710a.name(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("flutterPluginBinding", flutterPlugin$FlutterPluginBinding);
        this.f7707H = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "map_launcher");
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        i.e("getApplicationContext(...)", context);
        this.f7708L = context;
        MethodChannel methodChannel = this.f7707H;
        if (methodChannel != null) {
            methodChannel.b(this);
        } else {
            i.i("channel");
            throw null;
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        MethodChannel methodChannel = this.f7707H;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            i.i("channel");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
    
        if (r9.equals("showDirections") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008b, code lost:
    
        G5.i.d("null cannot be cast to non-null type kotlin.collections.Map<*, *>", r0);
        r0 = (java.util.Map) r0;
        r9 = r0.get("mapType");
        G5.i.d("null cannot be cast to non-null type kotlin.String", r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009e, code lost:
    
        if (b((java.lang.String) r9) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a0, code lost:
    
        ((io.flutter.plugin.common.a) r10).c("MAP_NOT_AVAILABLE", "Map is not installed on a device", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a9, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00aa, code lost:
    
        r9 = r0.get("mapType");
        G5.i.d("null cannot be cast to non-null type kotlin.String", r9);
        r9 = i1.EnumC1045c.valueOf((java.lang.String) r9);
        r0 = r0.get("url");
        G5.i.d("null cannot be cast to non-null type kotlin.String", r0);
        r0 = (java.lang.String) r0;
        r2 = r8.f7708L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c4, code lost:
    
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c6, code lost:
    
        r3 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(r0));
        r3.addFlags(268435456);
        r0 = r8.f7709M.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e0, code lost:
    
        if (r0.hasNext() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e2, code lost:
    
        r4 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00eb, code lost:
    
        if (((i1.C1044b) r4).f7710a != r9) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ef, code lost:
    
        r4 = (i1.C1044b) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f1, code lost:
    
        if (r4 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f3, code lost:
    
        r3.setPackage(r4.f7712c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f8, code lost:
    
        r2.startActivity(r3);
        ((io.flutter.plugin.common.a) r10).a(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0100, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ee, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0101, code lost:
    
        G5.i.i("context");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0106, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r9.equals("showMarker") == false) goto L42;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i.f("call", methodCall);
        Object obj = methodCall.f7811b;
        String str = methodCall.f7810a;
        switch (str.hashCode()) {
            case -1346420969:
                if (str.equals("isMapAvailable")) {
                    i.d("null cannot be cast to non-null type kotlin.collections.Map<*, *>", obj);
                    Object obj2 = ((Map) obj).get("mapType");
                    i.d("null cannot be cast to non-null type kotlin.String", obj2);
                    ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(b((String) obj2)));
                    return;
                }
                ((io.flutter.plugin.common.a) result).b();
                return;
            case 593783191:
                break;
            case 1818544049:
                break;
            case 2005082491:
                if (str.equals("getInstalledMaps")) {
                    ArrayList a6 = a();
                    ArrayList arrayList = new ArrayList(AbstractC1731j.f(a6));
                    Iterator it = a6.iterator();
                    while (it.hasNext()) {
                        C1044b c1044b = (C1044b) it.next();
                        arrayList.add(s.e(new C1678f("mapType", c1044b.f7710a.name()), new C1678f("mapName", c1044b.f7711b), new C1678f("packageName", c1044b.f7712c), new C1678f("urlPrefix", c1044b.f7713d)));
                    }
                    ((io.flutter.plugin.common.a) result).a(arrayList);
                    return;
                }
                ((io.flutter.plugin.common.a) result).b();
                return;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
    }
}
