package o1;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import c0.AbstractC0753b;
import d0.c;
import f5.w;
import g5.InterfaceC1022p;
import j0.AbstractC1353a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import m1.C1397c;
import m1.EnumC1396b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1495b implements InterfaceC1022p {

    /* renamed from: Q, reason: collision with root package name */
    public static C1495b f12180Q;

    /* renamed from: H, reason: collision with root package name */
    public Activity f12181H;

    /* renamed from: L, reason: collision with root package name */
    public w f12182L;

    /* renamed from: M, reason: collision with root package name */
    public w f12183M;

    public static EnumC1494a a(Context context) {
        Iterator it = b(context).iterator();
        while (it.hasNext()) {
            if (c.a(context, (String) it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return EnumC1494a.always;
                }
                if (!AbstractC1353a.h(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    return EnumC1494a.whileInUse;
                }
                if (c.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                    return EnumC1494a.always;
                }
                return EnumC1494a.whileInUse;
            }
        }
        return EnumC1494a.denied;
    }

    public static ArrayList b(Context context) {
        boolean h6 = AbstractC1353a.h(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean h7 = AbstractC1353a.h(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!h6 && !h7) {
            throw new C1397c();
        }
        ArrayList arrayList = new ArrayList();
        if (h6) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (h7) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    public final void c(Activity activity, w wVar, w wVar2) {
        if (activity == null) {
            wVar2.b(EnumC1396b.activityMissing);
            return;
        }
        int i6 = Build.VERSION.SDK_INT;
        ArrayList b6 = b(activity);
        if (i6 >= 29 && AbstractC1353a.h(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == EnumC1494a.whileInUse) {
            b6.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f12182L = wVar2;
        this.f12183M = wVar;
        this.f12181H = activity;
        AbstractC0753b.d(activity, (String[]) b6.toArray(new String[0]), 109);
    }

    @Override // g5.InterfaceC1022p
    public final boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        EnumC1494a enumC1494a;
        int indexOf;
        int i7 = 0;
        if (i6 == 109) {
            Activity activity = this.f12181H;
            if (activity == null) {
                Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
                w wVar = this.f12182L;
                if (wVar != null) {
                    wVar.b(EnumC1396b.activityMissing);
                    return false;
                }
            } else {
                try {
                    ArrayList b6 = b(activity);
                    if (iArr.length == 0) {
                        Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                        return false;
                    }
                    EnumC1494a enumC1494a2 = EnumC1494a.denied;
                    Iterator it = b6.iterator();
                    char c6 = 65535;
                    boolean z3 = false;
                    boolean z4 = false;
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        int indexOf2 = Arrays.asList(strArr).indexOf(str);
                        if (indexOf2 >= 0) {
                            z3 = true;
                        }
                        if (iArr[indexOf2] == 0) {
                            c6 = 0;
                        }
                        if (AbstractC0753b.e(this.f12181H, str)) {
                            z4 = true;
                        }
                    }
                    if (!z3) {
                        Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                        return false;
                    }
                    if (c6 == 0) {
                        if (Build.VERSION.SDK_INT >= 29 && ((indexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) < 0 || iArr[indexOf] != 0)) {
                            enumC1494a = EnumC1494a.whileInUse;
                        } else {
                            enumC1494a = EnumC1494a.always;
                        }
                        enumC1494a2 = enumC1494a;
                    } else if (!z4) {
                        enumC1494a2 = EnumC1494a.deniedForever;
                    }
                    w wVar2 = this.f12183M;
                    if (wVar2 != null) {
                        io.flutter.plugin.common.a aVar = wVar2.f7574L;
                        int ordinal = enumC1494a2.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                i7 = 2;
                                if (ordinal != 2) {
                                    i7 = 3;
                                    if (ordinal != 3) {
                                        throw new IndexOutOfBoundsException();
                                    }
                                }
                            } else {
                                i7 = 1;
                            }
                        }
                        aVar.a(Integer.valueOf(i7));
                    }
                    return true;
                } catch (C1397c unused) {
                    w wVar3 = this.f12182L;
                    if (wVar3 != null) {
                        wVar3.b(EnumC1396b.permissionDefinitionsNotFound);
                    }
                }
            }
        }
        return false;
    }
}
