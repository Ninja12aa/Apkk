package F1;

import C1.g;
import X2.AbstractC0306q;
import X2.AbstractC0328t4;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class a implements PluginRegistry.RequestPermissionsResultListener {

    /* renamed from: V, reason: collision with root package name */
    public static a f1486V;

    /* renamed from: S, reason: collision with root package name */
    public Activity f1487S;

    /* renamed from: T, reason: collision with root package name */
    public g f1488T;

    /* renamed from: U, reason: collision with root package name */
    public g f1489U;

    public static int a(Context context) {
        Iterator it = b(context).iterator();
        while (it.hasNext()) {
            if (AbstractC0328t4.a(context, (String) it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return 4;
                }
                return (AbstractC0306q.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && AbstractC0328t4.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) ? 4 : 3;
            }
        }
        return 1;
    }

    public static ArrayList b(Context context) {
        boolean a3 = AbstractC0306q.a(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean a6 = AbstractC0306q.a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!a3 && !a6) {
            throw new D1.b();
        }
        ArrayList arrayList = new ArrayList();
        if (a3) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (a6) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    public final void c(Activity activity, g gVar, g gVar2) {
        if (activity == null) {
            gVar2.b(1);
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        ArrayList b2 = b(activity);
        if (i5 >= 29 && AbstractC0306q.a(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == 3) {
            b2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f1488T = gVar2;
        this.f1489U = gVar;
        this.f1487S = activity;
        AbstractC0328t4.d(activity, (String[]) b2.toArray(new String[0]), 109);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        int indexOf;
        int i6 = 0;
        if (i5 == 109) {
            Activity activity = this.f1487S;
            if (activity == null) {
                Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
                g gVar = this.f1488T;
                if (gVar != null) {
                    gVar.b(1);
                    return false;
                }
            } else {
                int i7 = 4;
                try {
                    ArrayList b2 = b(activity);
                    if (iArr.length == 0) {
                        Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                        return false;
                    }
                    Iterator it = b2.iterator();
                    char c6 = 65535;
                    boolean z2 = false;
                    boolean z6 = false;
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        int indexOf2 = Arrays.asList(strArr).indexOf(str);
                        if (indexOf2 >= 0) {
                            z2 = true;
                        }
                        if (iArr[indexOf2] == 0) {
                            c6 = 0;
                        }
                        if (AbstractC0328t4.e(this.f1487S, str)) {
                            z6 = true;
                        }
                    }
                    if (!z2) {
                        Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                        return false;
                    }
                    if (c6 != 0) {
                        i7 = !z6 ? 2 : 1;
                    } else if (Build.VERSION.SDK_INT >= 29 && ((indexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) < 0 || iArr[indexOf] != 0)) {
                        i7 = 3;
                    }
                    g gVar2 = this.f1489U;
                    if (gVar2 != null) {
                        int j = AbstractC1781v.j(i7);
                        if (j != 0) {
                            if (j == 1) {
                                i6 = 1;
                            } else if (j == 2) {
                                i6 = 2;
                            } else {
                                if (j != 3) {
                                    throw new IndexOutOfBoundsException();
                                }
                                i6 = 3;
                            }
                        }
                        gVar2.f788T.success(Integer.valueOf(i6));
                    }
                    return true;
                } catch (D1.b unused) {
                    g gVar3 = this.f1488T;
                    if (gVar3 != null) {
                        gVar3.b(4);
                    }
                }
            }
        }
        return false;
    }
}
