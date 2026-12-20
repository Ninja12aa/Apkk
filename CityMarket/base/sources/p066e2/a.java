package p066e2;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.permission.LocationPermission;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p018b2.e;
import p018b2.f;
import p034c2.b;
import p238p0.C3144a;

/* JADX INFO: compiled from: PermissionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f26661d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f26662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f26663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f26664c;

    private a() {
    }

    public static LocationPermission a(Context context) {
        Iterator it = c(context).iterator();
        while (it.hasNext()) {
            if (p270r0.a.a(context, (String) it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return LocationPermission.always;
                }
                if (b.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && p270r0.a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                    return LocationPermission.always;
                }
                return LocationPermission.whileInUse;
            }
        }
        return LocationPermission.denied;
    }

    public static synchronized a b() {
        try {
            if (f26661d == null) {
                f26661d = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26661d;
    }

    public static ArrayList c(Context context) throws b {
        boolean zA = b.a(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zA2 = b.a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zA && !zA2) {
            throw new b();
        }
        ArrayList arrayList = new ArrayList();
        if (zA) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (zA2) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    public static boolean d(Context context) {
        LocationPermission locationPermissionA = a(context);
        return locationPermissionA == LocationPermission.whileInUse || locationPermissionA == LocationPermission.always;
    }

    public final void e(Activity activity, e eVar, f fVar) throws b {
        if (activity == null) {
            fVar.b(ErrorCodes.activityMissing);
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        ArrayList arrayListC = c(activity);
        if (i10 >= 29 && b.a(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == LocationPermission.whileInUse) {
            arrayListC.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f26663b = fVar;
        this.f26664c = eVar;
        this.f26662a = activity;
        C3144a.e(activity, (String[]) arrayListC.toArray(new String[0]), 109);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        int iIndexOf;
        if (i10 != 109) {
            return false;
        }
        Activity activity = this.f26662a;
        if (activity == null) {
            Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
            f fVar = this.f26663b;
            if (fVar != null) {
                fVar.b(ErrorCodes.activityMissing);
            }
            return false;
        }
        try {
            ArrayList<String> arrayListC = c(activity);
            if (iArr.length == 0) {
                Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                return false;
            }
            LocationPermission locationPermission = LocationPermission.denied;
            byte b10 = -1;
            boolean z10 = false;
            boolean z11 = false;
            for (String str : arrayListC) {
                int iIndexOf2 = Arrays.asList(strArr).indexOf(str);
                if (iIndexOf2 >= 0) {
                    z10 = true;
                }
                if (iArr[iIndexOf2] == 0) {
                    b10 = 0;
                }
                if (C3144a.f(this.f26662a, str)) {
                    z11 = true;
                }
            }
            if (!z10) {
                Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                return false;
            }
            if (b10 == 0) {
                locationPermission = (Build.VERSION.SDK_INT < 29 || ((iIndexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) >= 0 && iArr[iIndexOf] == 0)) ? LocationPermission.always : LocationPermission.whileInUse;
            } else if (!z11) {
                locationPermission = LocationPermission.deniedForever;
            }
            e eVar = this.f26664c;
            if (eVar != null) {
                eVar.f16203a.success(Integer.valueOf(locationPermission.toInt()));
            }
            return true;
        } catch (b unused) {
            f fVar2 = this.f26663b;
            if (fVar2 != null) {
                fVar2.b(ErrorCodes.permissionDefinitionsNotFound);
            }
            return false;
        }
    }
}
