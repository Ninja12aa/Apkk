package l1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import f5.w;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import m1.C1397c;
import m1.EnumC1396b;
import n1.h;
import n1.i;
import n1.j;
import n1.m;
import o1.C1495b;
import o1.EnumC1494a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final C1495b f11489H;

    /* renamed from: L, reason: collision with root package name */
    public final n1.f f11490L;

    /* renamed from: M, reason: collision with root package name */
    public final h f11491M;

    /* renamed from: Q, reason: collision with root package name */
    public final HashMap f11492Q = new HashMap();

    /* renamed from: X, reason: collision with root package name */
    public Context f11493X;

    /* renamed from: Y, reason: collision with root package name */
    public Activity f11494Y;

    /* renamed from: Z, reason: collision with root package name */
    public MethodChannel f11495Z;

    public f(C1495b c1495b, n1.f fVar, h hVar) {
        this.f11489H = c1495b;
        this.f11490L = fVar;
        this.f11491M = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0216 A[Catch: c -> 0x0256, TRY_LEAVE, TryCatch #2 {c -> 0x0256, blocks: (B:93:0x01ff, B:95:0x020c, B:100:0x0216), top: B:92:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0280 A[Catch: c -> 0x02e0, TRY_LEAVE, TryCatch #4 {c -> 0x02e0, blocks: (B:114:0x0269, B:116:0x0276, B:121:0x0280), top: B:113:0x0269 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0292  */
    /* JADX WARN: Type inference failed for: r2v27, types: [n1.b, java.lang.Object] */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z3;
        boolean z4;
        boolean z6;
        String str = methodCall.f7810a;
        Object obj = methodCall.f7811b;
        int i6 = 3;
        boolean z7 = true;
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1757019252:
                if (str.equals("getCurrentPosition")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1156770336:
                if (str.equals("getLastKnownPosition")) {
                    c6 = 1;
                    break;
                }
                break;
            case -821636766:
                if (str.equals("openLocationSettings")) {
                    c6 = 2;
                    break;
                }
                break;
            case 347240634:
                if (str.equals("openAppSettings")) {
                    c6 = 3;
                    break;
                }
                break;
            case 356040619:
                if (str.equals("isLocationServiceEnabled")) {
                    c6 = 4;
                    break;
                }
                break;
            case 686218487:
                if (str.equals("checkPermission")) {
                    c6 = 5;
                    break;
                }
                break;
            case 746581438:
                if (str.equals("requestPermission")) {
                    c6 = 6;
                    break;
                }
                break;
            case 877043524:
                if (str.equals("getLocationAccuracy")) {
                    c6 = 7;
                    break;
                }
                break;
            case 1774650278:
                if (str.equals("cancelGetCurrentPosition")) {
                    c6 = '\b';
                    break;
                }
                break;
        }
        HashMap hashMap = this.f11492Q;
        n1.f fVar = this.f11490L;
        C1495b c1495b = this.f11489H;
        i iVar = null;
        switch (c6) {
            case 0:
                try {
                    Context context = this.f11493X;
                    c1495b.getClass();
                    EnumC1494a a6 = C1495b.a(context);
                    if (a6 != EnumC1494a.whileInUse && a6 != EnumC1494a.always) {
                        z3 = false;
                        if (z3) {
                            EnumC1396b enumC1396b = EnumC1396b.permissionDenied;
                            ((io.flutter.plugin.common.a) result).c(enumC1396b.toString(), enumC1396b.a(), null);
                            return;
                        }
                        Map map = (Map) obj;
                        if (map.get("forceLocationManager") != null) {
                            z4 = ((Boolean) map.get("forceLocationManager")).booleanValue();
                        } else {
                            z4 = false;
                        }
                        m a7 = m.a(map);
                        String str2 = (String) map.get("requestId");
                        boolean[] zArr = {false};
                        Context context2 = this.f11493X;
                        fVar.getClass();
                        j a8 = n1.f.a(context2, z4, a7);
                        hashMap.put(str2, a8);
                        Activity activity = this.f11494Y;
                        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                        e eVar = new e(this, zArr, a8, str2, aVar);
                        e eVar2 = new e(this, zArr, a8, str2, aVar);
                        fVar.f12124H.add(a8);
                        a8.d(activity, eVar, eVar2);
                        return;
                    }
                    z3 = true;
                    if (z3) {
                    }
                } catch (C1397c unused) {
                    EnumC1396b enumC1396b2 = EnumC1396b.permissionDefinitionsNotFound;
                    ((io.flutter.plugin.common.a) result).c(enumC1396b2.toString(), enumC1396b2.a(), null);
                    return;
                }
                break;
            case 1:
                try {
                    Context context3 = this.f11493X;
                    c1495b.getClass();
                    EnumC1494a a9 = C1495b.a(context3);
                    if (a9 != EnumC1494a.whileInUse && a9 != EnumC1494a.always) {
                        z6 = false;
                        if (z6) {
                            EnumC1396b enumC1396b3 = EnumC1396b.permissionDenied;
                            ((io.flutter.plugin.common.a) result).c(enumC1396b3.toString(), enumC1396b3.a(), null);
                            return;
                        }
                        Boolean bool = (Boolean) methodCall.a("forceLocationManager");
                        Context context4 = this.f11493X;
                        if (bool == null || !bool.booleanValue()) {
                            z7 = false;
                        }
                        io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                        w wVar = new w(aVar2, 3);
                        w wVar2 = new w(aVar2, 4);
                        fVar.getClass();
                        n1.f.a(context4, z7, null).f(wVar, wVar2);
                        return;
                    }
                    z6 = true;
                    if (z6) {
                    }
                } catch (C1397c unused2) {
                    EnumC1396b enumC1396b4 = EnumC1396b.permissionDefinitionsNotFound;
                    ((io.flutter.plugin.common.a) result).c(enumC1396b4.toString(), enumC1396b4.a(), null);
                    return;
                }
                break;
            case 2:
                Context context5 = this.f11493X;
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.addFlags(8388608);
                    context5.startActivity(intent);
                } catch (Exception unused3) {
                    z7 = false;
                }
                ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(z7));
                return;
            case 3:
                Context context6 = this.f11493X;
                try {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.addCategory("android.intent.category.DEFAULT");
                    intent2.setData(Uri.parse("package:" + context6.getPackageName()));
                    intent2.addFlags(268435456);
                    intent2.addFlags(1073741824);
                    intent2.addFlags(8388608);
                    context6.startActivity(intent2);
                } catch (Exception unused4) {
                    z7 = false;
                }
                ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(z7));
                return;
            case 4:
                Context context7 = this.f11493X;
                ?? obj2 = new Object();
                io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) result;
                obj2.f12110a = aVar3;
                if (context7 == null) {
                    fVar.getClass();
                    EnumC1396b enumC1396b5 = EnumC1396b.locationServicesDisabled;
                    aVar3.c(enumC1396b5.toString(), enumC1396b5.a(), null);
                }
                fVar.getClass();
                n1.f.a(context7, false, null).b(obj2);
                return;
            case 5:
                try {
                    Context context8 = this.f11493X;
                    c1495b.getClass();
                    int ordinal = C1495b.a(context8).ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    throw new IndexOutOfBoundsException();
                                }
                            } else {
                                i6 = 2;
                            }
                        } else {
                            i6 = 1;
                        }
                    } else {
                        i6 = 0;
                    }
                    ((io.flutter.plugin.common.a) result).a(Integer.valueOf(i6));
                    return;
                } catch (C1397c unused5) {
                    EnumC1396b enumC1396b6 = EnumC1396b.permissionDefinitionsNotFound;
                    ((io.flutter.plugin.common.a) result).c(enumC1396b6.toString(), enumC1396b6.a(), null);
                    return;
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                try {
                    c1495b.c(this.f11494Y, new w((io.flutter.plugin.common.a) result, 1), new w((io.flutter.plugin.common.a) result, 2));
                    return;
                } catch (C1397c unused6) {
                    EnumC1396b enumC1396b7 = EnumC1396b.permissionDefinitionsNotFound;
                    ((io.flutter.plugin.common.a) result).c(enumC1396b7.toString(), enumC1396b7.a(), null);
                    return;
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Context context9 = this.f11493X;
                this.f11491M.getClass();
                if (d0.c.a(context9, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    iVar = i.precise;
                } else if (d0.c.a(context9, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    iVar = i.reduced;
                } else {
                    EnumC1396b enumC1396b8 = EnumC1396b.permissionDenied;
                    ((io.flutter.plugin.common.a) result).c(enumC1396b8.toString(), enumC1396b8.a(), null);
                }
                if (iVar != null) {
                    ((io.flutter.plugin.common.a) result).a(Integer.valueOf(iVar.ordinal()));
                    return;
                }
                return;
            case '\b':
                String str3 = (String) ((Map) obj).get("requestId");
                j jVar = (j) hashMap.get(str3);
                if (jVar != null) {
                    jVar.e();
                }
                hashMap.remove(str3);
                ((io.flutter.plugin.common.a) result).a(null);
                return;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
    }
}
