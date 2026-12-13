package D3;

import B2.x;
import E2.e;
import I.AbstractC0053b;
import J5.B;
import P7.p;
import U.InterfaceC0284i;
import U.K;
import U.L;
import X4.C0303c;
import X4.C0305e;
import Z6.n;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0608y;
import com.google.crypto.tink.shaded.protobuf.C0588d;
import com.google.crypto.tink.shaded.protobuf.d0;
import com.google.crypto.tink.shaded.protobuf.g0;
import com.google.crypto.tink.shaded.protobuf.s0;
import com.linn.datcel.R;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import o4.C1035e;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import q.c1;
import q.e1;
import q2.s;
import r2.AbstractC1198l;
import u2.i;
import u7.C1326p;
import w0.AbstractC1404c;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Context f1427a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f1428b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f1429c = false;

    /* renamed from: d, reason: collision with root package name */
    public static Method f1430d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f1431e = false;

    /* renamed from: f, reason: collision with root package name */
    public static Field f1432f;

    public static int A(AbstractActivityC0918A abstractActivityC0918A, String str) {
        if (abstractActivityC0918A != null) {
            boolean z8 = abstractActivityC0918A.getSharedPreferences(str, 0).getBoolean("sp_permission_handler_permission_was_denied_before", false);
            boolean f9 = AbstractC0053b.f(abstractActivityC0918A, str);
            if (z8) {
                f9 = !f9;
            }
            if (!z8 && f9) {
                abstractActivityC0918A.getSharedPreferences(str, 0).edit().putBoolean("sp_permission_handler_permission_was_denied_before", true).apply();
            }
            if (z8 && f9) {
                return 4;
            }
        }
        return 0;
    }

    public static boolean B(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = L.f6624a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = K.f6620d;
        K k2 = (K) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (k2 == null) {
            k2 = new K();
            k2.f6621a = null;
            k2.f6622b = null;
            k2.f6623c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, k2);
        }
        WeakReference weakReference2 = k2.f6623c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        k2.f6623c = new WeakReference(keyEvent);
        if (k2.f6622b == null) {
            k2.f6622b = new SparseArray();
        }
        SparseArray sparseArray = k2.f6622b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean C(InterfaceC0284i interfaceC0284i, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        Window window;
        boolean z8 = false;
        if (interfaceC0284i != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return interfaceC0284i.e(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window2 = activity.getWindow();
                if (window2.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f1429c) {
                            try {
                                f1430d = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f1429c = true;
                        }
                        Method method = f1430d;
                        if (method != null) {
                            try {
                                Object invoke = method.invoke(actionBar, keyEvent);
                                if (invoke != null) {
                                    z8 = ((Boolean) invoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (z8) {
                            return true;
                        }
                    }
                }
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window2.getDecorView();
                if (L.c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f1431e) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f1432f = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f1431e = true;
                }
                Field field = f1432f;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                    if (onKeyListener == null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                        return true;
                    }
                    window = dialog.getWindow();
                    if (!window.superDispatchKeyEvent(keyEvent)) {
                        return true;
                    }
                    View decorView2 = window.getDecorView();
                    if (L.c(decorView2, keyEvent)) {
                        return true;
                    }
                    return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
                }
                onKeyListener = null;
                if (onKeyListener == null) {
                }
                window = dialog.getWindow();
                if (!window.superDispatchKeyEvent(keyEvent)) {
                }
            } else if ((view != null && L.c(view, keyEvent)) || interfaceC0284i.e(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static int D(byte b9, byte b10, byte b11, byte b12) {
        return (b9 << 24) | ((b10 & ForkServer.ERROR) << 16) | ((b11 & ForkServer.ERROR) << 8) | (b12 & ForkServer.ERROR);
    }

    public static ColorStateList E(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        ColorStateList c3;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (c3 = J.d.c(context, resourceId)) == null) ? typedArray.getColorStateList(i9) : c3;
    }

    public static ColorStateList F(Context context, C1035e c1035e, int i9) {
        int resourceId;
        ColorStateList c3;
        TypedArray typedArray = (TypedArray) c1035e.f14638b;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (c3 = J.d.c(context, resourceId)) == null) ? c1035e.t(i9) : c3;
    }

    public static ColorStateList G(Drawable drawable) {
        ColorStateList colorStateList;
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !V.d.v(drawable)) {
            return null;
        }
        colorStateList = V.d.c(drawable).getColorStateList();
        return colorStateList;
    }

    public static C0305e H(String str, String str2) {
        C0303c c0303c;
        boolean z8 = false;
        if (!TextUtils.isEmpty(str2)) {
            zzan zzanVar = C0303c.f7545d;
            D.d(str2);
            try {
                c0303c = new C0303c(str2);
            } catch (IllegalArgumentException unused) {
                c0303c = null;
            }
            if (c0303c != null) {
                zzan zzanVar2 = C0303c.f7545d;
                String str3 = c0303c.f7547b;
                if ((zzanVar2.containsKey(str3) ? ((Integer) zzanVar2.get(str3)).intValue() : 3) == 4) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            return new C0305e(str, null, str2, null, false);
        }
        throw new IllegalArgumentException("Given link is not a valid email link. Please use FirebaseAuth#isSignInWithEmailLink(String) to determine this before calling this function");
    }

    public static Drawable I(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        Drawable l;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (l = AbstractC1404c.l(context, resourceId)) == null) ? typedArray.getDrawable(i9) : l;
    }

    public static ArrayList J(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length / 64;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            byte[] bArr2 = new byte[64];
            for (int i11 = 0; i11 < 64; i11++) {
                bArr2[i11] = bArr[(i10 * 64) + i11];
            }
            i9 += 64;
            arrayList.add(bArr2);
        }
        if (i9 < bArr.length) {
            byte[] bArr3 = new byte[bArr.length - i9];
            for (int i12 = 0; i12 < bArr.length - i9; i12++) {
                bArr3[i12] = bArr[i9 + i12];
            }
            arrayList.add(bArr3);
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x012f, code lost:
    
        if (r6 != false) goto L109;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList K(Context context, int i9) {
        boolean isExternalStorageLegacy;
        String z8;
        String z9;
        String z10;
        ArrayList arrayList = new ArrayList();
        switch (i9) {
            case 0:
            case 37:
                if (M(context, arrayList, "android.permission.WRITE_CALENDAR")) {
                    arrayList.add("android.permission.WRITE_CALENDAR");
                }
                if (M(context, arrayList, "android.permission.READ_CALENDAR")) {
                    arrayList.add("android.permission.READ_CALENDAR");
                }
                return arrayList;
            case 1:
                if (M(context, arrayList, "android.permission.CAMERA")) {
                    arrayList.add("android.permission.CAMERA");
                    return arrayList;
                }
                return arrayList;
            case 2:
                if (M(context, arrayList, "android.permission.READ_CONTACTS")) {
                    arrayList.add("android.permission.READ_CONTACTS");
                }
                if (M(context, arrayList, "android.permission.WRITE_CONTACTS")) {
                    arrayList.add("android.permission.WRITE_CONTACTS");
                }
                if (M(context, arrayList, "android.permission.GET_ACCOUNTS")) {
                    arrayList.add("android.permission.GET_ACCOUNTS");
                    return arrayList;
                }
                return arrayList;
            case 3:
            case 4:
            case 5:
                if (i9 != 4 || Build.VERSION.SDK_INT < 29) {
                    if (M(context, arrayList, "android.permission.ACCESS_COARSE_LOCATION")) {
                        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (M(context, arrayList, "android.permission.ACCESS_FINE_LOCATION")) {
                        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                        return arrayList;
                    }
                } else if (M(context, arrayList, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                    return arrayList;
                }
                return arrayList;
            case 6:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return null;
            case 7:
            case 14:
                if (M(context, arrayList, "android.permission.RECORD_AUDIO")) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                    return arrayList;
                }
                return arrayList;
            case 8:
                if (M(context, arrayList, "android.permission.READ_PHONE_STATE")) {
                    arrayList.add("android.permission.READ_PHONE_STATE");
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 > 29 && M(context, arrayList, "android.permission.READ_PHONE_NUMBERS")) {
                    arrayList.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (M(context, arrayList, "android.permission.CALL_PHONE")) {
                    arrayList.add("android.permission.CALL_PHONE");
                }
                if (M(context, arrayList, "android.permission.READ_CALL_LOG")) {
                    arrayList.add("android.permission.READ_CALL_LOG");
                }
                if (M(context, arrayList, "android.permission.WRITE_CALL_LOG")) {
                    arrayList.add("android.permission.WRITE_CALL_LOG");
                }
                if (M(context, arrayList, "com.android.voicemail.permission.ADD_VOICEMAIL")) {
                    arrayList.add("com.android.voicemail.permission.ADD_VOICEMAIL");
                }
                if (M(context, arrayList, "android.permission.USE_SIP")) {
                    arrayList.add("android.permission.USE_SIP");
                }
                if (i10 >= 26 && M(context, arrayList, "android.permission.ANSWER_PHONE_CALLS")) {
                    arrayList.add("android.permission.ANSWER_PHONE_CALLS");
                    return arrayList;
                }
                return arrayList;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.READ_MEDIA_IMAGES")) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                    return arrayList;
                }
                return arrayList;
            case 10:
            case 25:
            case 26:
            default:
                return arrayList;
            case 12:
                if (M(context, arrayList, "android.permission.BODY_SENSORS")) {
                    arrayList.add("android.permission.BODY_SENSORS");
                    return arrayList;
                }
                return arrayList;
            case 13:
                if (M(context, arrayList, "android.permission.SEND_SMS")) {
                    arrayList.add("android.permission.SEND_SMS");
                }
                if (M(context, arrayList, "android.permission.RECEIVE_SMS")) {
                    arrayList.add("android.permission.RECEIVE_SMS");
                }
                if (M(context, arrayList, "android.permission.READ_SMS")) {
                    arrayList.add("android.permission.READ_SMS");
                }
                if (M(context, arrayList, "android.permission.RECEIVE_WAP_PUSH")) {
                    arrayList.add("android.permission.RECEIVE_WAP_PUSH");
                }
                if (M(context, arrayList, "android.permission.RECEIVE_MMS")) {
                    arrayList.add("android.permission.RECEIVE_MMS");
                    return arrayList;
                }
                return arrayList;
            case 15:
                if (M(context, arrayList, "android.permission.READ_EXTERNAL_STORAGE")) {
                    arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    if (i11 == 29) {
                        isExternalStorageLegacy = Environment.isExternalStorageLegacy();
                        break;
                    }
                    return arrayList;
                }
                if (M(context, arrayList, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    return arrayList;
                }
                return arrayList;
            case 16:
                if (M(context, arrayList, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
                    arrayList.add("android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    return arrayList;
                }
                return arrayList;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.POST_NOTIFICATIONS")) {
                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                    return arrayList;
                }
                return arrayList;
            case 18:
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if (M(context, arrayList, "android.permission.ACCESS_MEDIA_LOCATION")) {
                    arrayList.add("android.permission.ACCESS_MEDIA_LOCATION");
                    return arrayList;
                }
                return arrayList;
            case 19:
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if (M(context, arrayList, "android.permission.ACTIVITY_RECOGNITION")) {
                    arrayList.add("android.permission.ACTIVITY_RECOGNITION");
                    return arrayList;
                }
                return arrayList;
            case 21:
                if (M(context, arrayList, "android.permission.BLUETOOTH")) {
                    arrayList.add("android.permission.BLUETOOTH");
                    return arrayList;
                }
                return arrayList;
            case 22:
                if (Build.VERSION.SDK_INT >= 30 && M(context, arrayList, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                    return arrayList;
                }
                return arrayList;
            case 23:
                if (M(context, arrayList, "android.permission.SYSTEM_ALERT_WINDOW")) {
                    arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
                    return arrayList;
                }
                return arrayList;
            case 24:
                if (M(context, arrayList, "android.permission.REQUEST_INSTALL_PACKAGES")) {
                    arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
                    return arrayList;
                }
                return arrayList;
            case 27:
                if (M(context, arrayList, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
                    arrayList.add("android.permission.ACCESS_NOTIFICATION_POLICY");
                    return arrayList;
                }
                return arrayList;
            case 28:
                if (Build.VERSION.SDK_INT >= 31 && (z8 = z(context, "android.permission.BLUETOOTH_SCAN")) != null) {
                    arrayList.add(z8);
                    return arrayList;
                }
                return arrayList;
            case 29:
                if (Build.VERSION.SDK_INT >= 31 && (z9 = z(context, "android.permission.BLUETOOTH_ADVERTISE")) != null) {
                    arrayList.add(z9);
                    return arrayList;
                }
                return arrayList;
            case 30:
                if (Build.VERSION.SDK_INT >= 31 && (z10 = z(context, "android.permission.BLUETOOTH_CONNECT")) != null) {
                    arrayList.add(z10);
                    return arrayList;
                }
                return arrayList;
            case 31:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.NEARBY_WIFI_DEVICES")) {
                    arrayList.add("android.permission.NEARBY_WIFI_DEVICES");
                    return arrayList;
                }
                return arrayList;
            case 32:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.READ_MEDIA_VIDEO")) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                    return arrayList;
                }
                return arrayList;
            case 33:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.READ_MEDIA_AUDIO")) {
                    arrayList.add("android.permission.READ_MEDIA_AUDIO");
                    return arrayList;
                }
                return arrayList;
            case 34:
                if (M(context, arrayList, "android.permission.SCHEDULE_EXACT_ALARM")) {
                    arrayList.add("android.permission.SCHEDULE_EXACT_ALARM");
                    return arrayList;
                }
                return arrayList;
            case 35:
                if (Build.VERSION.SDK_INT >= 33 && M(context, arrayList, "android.permission.BODY_SENSORS_BACKGROUND")) {
                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                    return arrayList;
                }
                return arrayList;
            case 36:
                if (M(context, arrayList, "android.permission.WRITE_CALENDAR")) {
                    arrayList.add("android.permission.WRITE_CALENDAR");
                    return arrayList;
                }
                return arrayList;
        }
    }

    public static int L(int[] iArr, int i9, boolean z8) {
        boolean z9;
        int[] iArr2 = iArr;
        int i10 = 0;
        for (int i11 : iArr2) {
            i10 += i11;
        }
        int length = iArr2.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = length - 1;
            if (i12 >= i15) {
                return i13;
            }
            int i16 = 1 << i12;
            i14 |= i16;
            int i17 = 1;
            while (i17 < iArr2[i12]) {
                int i18 = i10 - i17;
                int i19 = length - i12;
                int i20 = i19 - 2;
                int n2 = n(i18 - 1, i20);
                if (z8 && i14 == 0) {
                    int i21 = i19 - 1;
                    if (i18 - i21 >= i21) {
                        n2 -= n(i18 - i19, i20);
                    }
                }
                boolean z10 = true;
                if (i19 - 1 > 1) {
                    int i22 = i18 - i20;
                    int i23 = 0;
                    while (i22 > i9) {
                        i23 += n((i18 - i22) - 1, i19 - 3);
                        i22--;
                        z10 = z10;
                    }
                    z9 = z10;
                    n2 -= (i15 - i12) * i23;
                } else {
                    z9 = true;
                    if (i18 > i9) {
                        n2--;
                    }
                }
                i13 += n2;
                i17++;
                i14 &= ~i16;
                iArr2 = iArr;
            }
            i10 -= i17;
            i12++;
            iArr2 = iArr;
        }
    }

    public static boolean M(Context context, ArrayList arrayList, String str) {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        if (arrayList != null) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equals(str)) {
                        return true;
                    }
                }
            } catch (Exception e9) {
                Log.d("permissions_handler", "Unable to check manifest for permission: ", e9);
            }
        }
        if (context == null) {
            Log.d("permissions_handler", "Unable to detect current Activity or App Context.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            String packageName = context.getPackageName();
            of = PackageManager.PackageInfoFlags.of(4096L);
            packageInfo = packageManager.getPackageInfo(packageName, of);
        } else {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 4096);
        }
        if (packageInfo == null) {
            Log.d("permissions_handler", "Unable to get Package info, will not be able to determine permissions to request.");
            return false;
        }
        Iterator it2 = new ArrayList(Arrays.asList(packageInfo.requestedPermissions)).iterator();
        while (it2.hasNext()) {
            if (((String) it2.next()).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static int N(int i9, int i10, int i11, int[] iArr) {
        while (i10 < i11) {
            if (iArr[i10] == i9) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static boolean O(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static final L2.d P(File file) {
        k.f(file, "file");
        L2.d dVar = new L2.d();
        String name = file.getName();
        k.e(name, "file.name");
        dVar.f4319a = name;
        dVar.f4320b = p.D(name, "crash_log_") ? L2.b.f4314d : p.D(name, "shield_log_") ? L2.b.f4315e : p.D(name, "thread_check_log_") ? L2.b.f4316f : p.D(name, "analysis_log_") ? L2.b.f4312b : p.D(name, "anr_log_") ? L2.b.f4313c : L2.b.f4311a;
        JSONObject D8 = e.D(name);
        if (D8 != null) {
            dVar.f4325g = Long.valueOf(D8.optLong("timestamp", 0L));
            dVar.f4322d = D8.optString("app_version", null);
            dVar.f4323e = D8.optString("reason", null);
            dVar.f4324f = D8.optString("callstack", null);
            dVar.f4321c = D8.optJSONArray("feature_names");
        }
        return dVar;
    }

    public static int Q(Object obj, d0 d0Var, byte[] bArr, int i9, int i10, C0588d c0588d) {
        int i11 = i9 + 1;
        int i12 = bArr[i9];
        if (i12 < 0) {
            i11 = v(i12, bArr, i11, c0588d);
            i12 = c0588d.f10851a;
        }
        int i13 = i11;
        if (i12 < 0 || i12 > i10 - i13) {
            throw com.google.crypto.tink.shaded.protobuf.D.g();
        }
        int i14 = i13 + i12;
        d0Var.e(obj, bArr, i13, i14, c0588d);
        c0588d.f10853c = obj;
        return i14;
    }

    public static int T(a1.K k2, int i9, int i10, int i11) {
        AbstractC1506a.c(Math.max(Math.max(i9, i10), i11) <= 31);
        int i12 = (1 << i9) - 1;
        int i13 = (1 << i10) - 1;
        x.f(x.f(i12, i13), 1 << i11);
        if (k2.b() < i9) {
            return -1;
        }
        int i14 = k2.i(i9);
        if (i14 == i12) {
            if (k2.b() < i10) {
                return -1;
            }
            int i15 = k2.i(i10);
            i14 += i15;
            if (i15 == i13) {
                if (k2.b() < i11) {
                    return -1;
                }
                return k2.i(i11) + i14;
            }
        }
        return i14;
    }

    public static int U(long j9) {
        if (j9 > 2147483647L) {
            return f.API_PRIORITY_OTHER;
        }
        if (j9 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j9;
    }

    public static void V(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            c1.a(view, charSequence);
            return;
        }
        e1 e1Var = e1.f15273x;
        if (e1Var != null && e1Var.f15275a == view) {
            e1.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new e1(view, charSequence);
            return;
        }
        e1 e1Var2 = e1.f15274y;
        if (e1Var2 != null && e1Var2.f15275a == view) {
            e1Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void W(Z6.f binaryMessenger, final C1326p c1326p) {
        C4.k kVar;
        k.f(binaryMessenger, "binaryMessenger");
        n fVar = (c1326p == null || (kVar = c1326p.f16692a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i9) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i10 = 2;
            b10.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i10) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i11 = 6;
            b11.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i11) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i12 = 7;
            b12.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i12) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i13 = 8;
            b13.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i13) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i14 = 9;
            b14.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i14) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        B b15 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i15 = 10;
            b15.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i15) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        B b16 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i16 = 12;
            b16.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i16) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        B b17 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i17 = 13;
            b17.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i17) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b17.F(null);
        }
        B b18 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i18 = 14;
            b18.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i18) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b18.F(null);
        }
        B b19 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i19 = 11;
            b19.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i19) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b19.F(null);
        }
        B b20 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i20 = 15;
            b20.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i20) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b20.F(null);
        }
        B b21 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i21 = 16;
            b21.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i21) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b21.F(null);
        }
        B b22 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i22 = 17;
            b22.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i22) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b22.F(null);
        }
        B b23 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i23 = 18;
            b23.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i23) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b23.F(null);
        }
        B b24 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i24 = 19;
            b24.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i24) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b24.F(null);
        }
        B b25 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i25 = 20;
            b25.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i25) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b25.F(null);
        }
        B b26 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i26 = 21;
            b26.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i26) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b26.F(null);
        }
        B b27 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i27 = 22;
            b27.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i27) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b27.F(null);
        }
        B b28 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i28 = 1;
            b28.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i28) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b28.F(null);
        }
        B b29 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i29 = 3;
            b29.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i29) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b29.F(null);
        }
        B b30 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i30 = 4;
            b30.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i30) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        } else {
            b30.F(null);
        }
        B b31 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", (Object) fVar, obj, 16);
        if (c1326p == null) {
            b31.F(null);
        } else {
            final int i31 = 5;
            b31.F(new Z6.b() { // from class: u7.J
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    List K25;
                    List K26;
                    List K27;
                    List K28;
                    List K29;
                    switch (i31) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p2.f16692a.f1097b).a(c1326p2.a(), ((Long) obj3).longValue());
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
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1326p3.getClass();
                                webView.setDownloadListener(downloadListener);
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
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1326p4.f16692a.f1097b).a(webView2.getSettings(), ((Long) obj6).longValue());
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            C1310S c1310s = (C1310S) list3.get(1);
                            try {
                                c1326p5.getClass();
                                webView3.setWebChromeClient(c1310s);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj9).longValue();
                            try {
                                c1326p6.getClass();
                                webView4.setBackgroundColor((int) longValue);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                c1326p7.getClass();
                                webView5.destroy();
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1326p8.getClass();
                                webView6.loadData(str, str2, str3);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1326p9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                c1326p10.getClass();
                                webView8.loadUrl(str9, map);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                c1326p11.getClass();
                                webView9.postUrl(str10, bArr);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                c1326p12.getClass();
                                K18 = AbstractC1198l.m(webView10.getUrl());
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                c1326p13.getClass();
                                webView11.goForward();
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                c1326p14.getClass();
                                K20 = AbstractC1198l.m(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                c1326p16.getClass();
                                webView14.goBack();
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                c1326p17.getClass();
                                webView15.reload();
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        case 16:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                c1326p18.getClass();
                                webView16.clearCache(booleanValue);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                            C1335y c1335y = new C1335y(c3, 1);
                            c1326p.getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C1322l(c1335y, 1));
                            break;
                        case 18:
                            C1326p c1326p19 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                c1326p19.getClass();
                                K25 = AbstractC1198l.m(webView17.getTitle());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1311a) {
                                    C1311a c1311a18 = th18;
                                    K25 = y7.h.K(c1311a18.f16648a, c1311a18.f16649b, c1311a18.f16650c);
                                } else {
                                    K25 = y7.h.K(th18.getClass().getSimpleName(), th18.toString(), U4.e.i("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18)));
                                }
                            }
                            c3.h(K25);
                            break;
                        case 19:
                            C1326p c1326p20 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p20.getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                K26 = AbstractC1198l.m(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1311a) {
                                    C1311a c1311a19 = th19;
                                    K26 = y7.h.K(c1311a19.f16648a, c1311a19.f16649b, c1311a19.f16650c);
                                } else {
                                    K26 = y7.h.K(th19.getClass().getSimpleName(), th19.toString(), U4.e.i("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19)));
                                }
                            }
                            c3.h(K26);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            C1326p c1326p21 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1326p21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                K27 = AbstractC1198l.m(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1311a) {
                                    C1311a c1311a20 = th20;
                                    K27 = y7.h.K(c1311a20.f16648a, c1311a20.f16649b, c1311a20.f16650c);
                                } else {
                                    K27 = y7.h.K(th20.getClass().getSimpleName(), th20.toString(), U4.e.i("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20)));
                                }
                            }
                            c3.h(K27);
                            break;
                        case 21:
                            C1326p c1326p22 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1329s c1329s = (C1329s) obj35;
                            try {
                                c1326p22.getClass();
                                webView19.addJavascriptInterface(c1329s, c1329s.f16702a);
                                K28 = AbstractC1198l.m(null);
                            } catch (Throwable th21) {
                                if (th21 instanceof C1311a) {
                                    C1311a c1311a21 = th21;
                                    K28 = y7.h.K(c1311a21.f16648a, c1311a21.f16649b, c1311a21.f16650c);
                                } else {
                                    K28 = y7.h.K(th21.getClass().getSimpleName(), th21.toString(), U4.e.i("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21)));
                                }
                            }
                            c3.h(K28);
                            break;
                        default:
                            C1326p c1326p23 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                c1326p23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                K29 = AbstractC1198l.m(null);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1311a) {
                                    C1311a c1311a22 = th22;
                                    K29 = y7.h.K(c1311a22.f16648a, c1311a22.f16649b, c1311a22.f16650c);
                                } else {
                                    K29 = y7.h.K(th22.getClass().getSimpleName(), th22.toString(), U4.e.i("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22)));
                                }
                            }
                            c3.h(K29);
                            break;
                    }
                }
            });
        }
    }

    public static void X(a1.K k2) {
        k2.t(3);
        k2.t(8);
        boolean h9 = k2.h();
        boolean h10 = k2.h();
        if (h9) {
            k2.t(5);
        }
        if (h10) {
            k2.t(6);
        }
    }

    public static void Y(a1.K k2) {
        int i9;
        int i10 = k2.i(2);
        if (i10 == 0) {
            k2.t(6);
            return;
        }
        int T2 = T(k2, 5, 8, 16) + 1;
        if (i10 == 1) {
            k2.t(T2 * 7);
            return;
        }
        if (i10 == 2) {
            boolean h9 = k2.h();
            int i11 = h9 ? 1 : 5;
            int i12 = h9 ? 7 : 5;
            int i13 = h9 ? 8 : 6;
            int i14 = 0;
            while (i14 < T2) {
                if (k2.h()) {
                    k2.t(7);
                    i9 = 0;
                } else {
                    if (k2.i(2) == 3 && k2.i(i12) * i11 != 0) {
                        k2.s();
                    }
                    i9 = k2.i(i13) * i11;
                    if (i9 != 0 && i9 != 180) {
                        k2.s();
                    }
                    k2.s();
                }
                if (i9 != 0 && i9 != 180 && k2.h()) {
                    i14++;
                }
                i14++;
            }
        }
    }

    public static Integer Z(HashSet hashSet) {
        if (hashSet.contains(4)) {
            return 4;
        }
        if (hashSet.contains(2)) {
            return 2;
        }
        if (hashSet.contains(0)) {
            return 0;
        }
        return hashSet.contains(3) ? 3 : 1;
    }

    public static int[] a0(Collection collection) {
        if (collection instanceof A4.b) {
            A4.b bVar = (A4.b) collection;
            return Arrays.copyOfRange(bVar.f114a, bVar.f115b, bVar.f116c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            Object obj = array[i9];
            obj.getClass();
            iArr[i9] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int b0(AbstractActivityC0918A abstractActivityC0918A, String str, int i9) {
        if (i9 == -1) {
            return A(abstractActivityC0918A, str);
        }
        return 1;
    }

    public static Integer c0(String str) {
        byte b9;
        Long valueOf;
        byte b10;
        str.getClass();
        if (!str.isEmpty()) {
            int i9 = str.charAt(0) == '-' ? 1 : 0;
            if (i9 != str.length()) {
                int i10 = i9 + 1;
                char charAt = str.charAt(i9);
                if (charAt < 128) {
                    b9 = A4.c.f117a[charAt];
                } else {
                    byte[] bArr = A4.c.f117a;
                    b9 = -1;
                }
                if (b9 >= 0 && b9 < 10) {
                    long j9 = -b9;
                    long j10 = 10;
                    long j11 = Long.MIN_VALUE / j10;
                    while (true) {
                        if (i10 < str.length()) {
                            int i11 = i10 + 1;
                            char charAt2 = str.charAt(i10);
                            if (charAt2 < 128) {
                                b10 = A4.c.f117a[charAt2];
                            } else {
                                byte[] bArr2 = A4.c.f117a;
                                b10 = -1;
                            }
                            if (b10 < 0 || b10 >= 10 || j9 < j11) {
                                break;
                            }
                            long j12 = j9 * j10;
                            int i12 = i9;
                            long j13 = b10;
                            if (j12 < j13 - Long.MIN_VALUE) {
                                break;
                            }
                            j9 = j12 - j13;
                            i10 = i11;
                            i9 = i12;
                        } else if (i9 != 0) {
                            valueOf = Long.valueOf(j9);
                        } else if (j9 != Long.MIN_VALUE) {
                            valueOf = Long.valueOf(-j9);
                        }
                    }
                }
            }
        }
        valueOf = null;
        if (valueOf == null || valueOf.longValue() != valueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(valueOf.intValue());
    }

    public static List h(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new A4.b(0, iArr.length, iArr);
    }

    public static final L2.d i(String str, String str2) {
        L2.d dVar = new L2.d();
        dVar.f4320b = L2.b.f4313c;
        Context a2 = s.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        dVar.f4322d = str3;
        dVar.f4323e = str;
        dVar.f4324f = str2;
        Long valueOf = Long.valueOf(System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
        dVar.f4325g = valueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(valueOf));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        k.e(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
        dVar.f4319a = stringBuffer2;
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[LOOP:1: B:13:0x004a->B:14:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final L2.d j(Throwable th, L2.b bVar) {
        String str;
        PackageInfo packageInfo;
        L2.d dVar = new L2.d();
        dVar.f4320b = bVar;
        Context a2 = s.a();
        Throwable th2 = null;
        try {
            packageInfo = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfo != null) {
            str = packageInfo.versionName;
            dVar.f4322d = str;
            dVar.f4323e = th.getCause() != null ? th.toString() : String.valueOf(th.getCause());
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                k.e(stackTrace, "t.stackTrace");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            dVar.f4324f = jSONArray.toString();
            Long valueOf = Long.valueOf(System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
            dVar.f4325g = valueOf;
            StringBuffer stringBuffer = new StringBuffer();
            int ordinal = bVar.ordinal();
            stringBuffer.append(ordinal == 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? ordinal != 5 ? "Unknown" : "thread_check_log_" : "shield_log_" : "crash_log_" : "anr_log_" : "analysis_log_");
            stringBuffer.append(String.valueOf(valueOf));
            stringBuffer.append(".json");
            String stringBuffer2 = stringBuffer.toString();
            k.e(stringBuffer2, "StringBuffer().append(t.…ppend(\".json\").toString()");
            dVar.f4319a = stringBuffer2;
            return dVar;
        }
        str = null;
        dVar.f4322d = str;
        dVar.f4323e = th.getCause() != null ? th.toString() : String.valueOf(th.getCause());
        JSONArray jSONArray2 = new JSONArray();
        while (th != null) {
            StackTraceElement[] stackTrace2 = th.getStackTrace();
            k.e(stackTrace2, "t.stackTrace");
            while (r5 < r4) {
            }
            th2 = th;
            th = th.getCause();
        }
        dVar.f4324f = jSONArray2.toString();
        Long valueOf2 = Long.valueOf(System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
        dVar.f4325g = valueOf2;
        StringBuffer stringBuffer3 = new StringBuffer();
        int ordinal2 = bVar.ordinal();
        stringBuffer3.append(ordinal2 == 1 ? ordinal2 != 2 ? ordinal2 != 3 ? ordinal2 != 4 ? ordinal2 != 5 ? "Unknown" : "thread_check_log_" : "shield_log_" : "crash_log_" : "anr_log_" : "analysis_log_");
        stringBuffer3.append(String.valueOf(valueOf2));
        stringBuffer3.append(".json");
        String stringBuffer22 = stringBuffer3.toString();
        k.e(stringBuffer22, "StringBuffer().append(t.…ppend(\".json\").toString()");
        dVar.f4319a = stringBuffer22;
        return dVar;
    }

    public static void k(String str, long j9) {
        if (j9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j9 + ") must be >= 0");
    }

    public static int l(long j9) {
        int i9 = (int) j9;
        i.i(((long) i9) == j9, "Out of range: %s", j9);
        return i9;
    }

    public static int m(int i9, int i10, int i11) {
        return i9 < i10 ? i10 : i9 > i11 ? i11 : i9;
    }

    public static int n(int i9, int i10) {
        int i11 = i9 - i10;
        if (i11 > i10) {
            i11 = i10;
            i10 = i11;
        }
        int i12 = 1;
        int i13 = 1;
        while (i9 > i10) {
            i12 *= i9;
            if (i13 <= i11) {
                i12 /= i13;
                i13++;
            }
            i9--;
        }
        while (i13 <= i11) {
            i12 /= i13;
            i13++;
        }
        return i12;
    }

    public static int o(byte[] bArr, int i9, C0588d c0588d) {
        int w9 = w(bArr, i9, c0588d);
        int i10 = c0588d.f10851a;
        if (i10 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.e();
        }
        if (i10 > bArr.length - w9) {
            throw com.google.crypto.tink.shaded.protobuf.D.g();
        }
        if (i10 == 0) {
            c0588d.f10853c = AbstractC0593i.f10868b;
            return w9;
        }
        c0588d.f10853c = AbstractC0593i.w(bArr, w9, i10);
        return w9 + i10;
    }

    public static int p(byte[] bArr, int i9) {
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16);
    }

    public static long q(byte[] bArr, int i9) {
        return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
    }

    public static int r(d0 d0Var, int i9, byte[] bArr, int i10, int i11, A a2, C0588d c0588d) {
        Object newInstance = d0Var.newInstance();
        d0 d0Var2 = d0Var;
        byte[] bArr2 = bArr;
        int i12 = i11;
        C0588d c0588d2 = c0588d;
        int Q8 = Q(newInstance, d0Var2, bArr2, i10, i12, c0588d2);
        d0Var2.b(newInstance);
        c0588d2.f10853c = newInstance;
        a2.add(newInstance);
        while (Q8 < i12) {
            C0588d c0588d3 = c0588d2;
            int i13 = i12;
            int w9 = w(bArr2, Q8, c0588d3);
            if (i9 != c0588d3.f10851a) {
                break;
            }
            byte[] bArr3 = bArr2;
            d0 d0Var3 = d0Var2;
            Object newInstance2 = d0Var3.newInstance();
            Q8 = Q(newInstance2, d0Var3, bArr3, w9, i13, c0588d3);
            d0Var2 = d0Var3;
            bArr2 = bArr3;
            i12 = i13;
            c0588d2 = c0588d3;
            d0Var2.b(newInstance2);
            c0588d2.f10853c = newInstance2;
            a2.add(newInstance2);
        }
        return Q8;
    }

    public static int s(byte[] bArr, int i9, C0588d c0588d) {
        int w9 = w(bArr, i9, c0588d);
        int i10 = c0588d.f10851a;
        if (i10 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.e();
        }
        if (i10 == 0) {
            c0588d.f10853c = StringUtils.EMPTY;
            return w9;
        }
        c0588d.f10853c = new String(bArr, w9, i10, com.google.crypto.tink.shaded.protobuf.B.f10792a);
        return w9 + i10;
    }

    public static int t(byte[] bArr, int i9, C0588d c0588d) {
        int w9 = w(bArr, i9, c0588d);
        int i10 = c0588d.f10851a;
        if (i10 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.e();
        }
        if (i10 == 0) {
            c0588d.f10853c = StringUtils.EMPTY;
            return w9;
        }
        c0588d.f10853c = s0.f10915a.k(bArr, w9, i10);
        return w9 + i10;
    }

    public static int u(int i9, byte[] bArr, int i10, int i11, g0 g0Var, C0588d c0588d) {
        if ((i9 >>> 3) == 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.a();
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            int y8 = y(bArr, i10, c0588d);
            g0Var.d(i9, Long.valueOf(c0588d.f10852b));
            return y8;
        }
        if (i12 == 1) {
            g0Var.d(i9, Long.valueOf(q(bArr, i10)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int w9 = w(bArr, i10, c0588d);
            int i13 = c0588d.f10851a;
            if (i13 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.D.e();
            }
            if (i13 > bArr.length - w9) {
                throw com.google.crypto.tink.shaded.protobuf.D.g();
            }
            if (i13 == 0) {
                g0Var.d(i9, AbstractC0593i.f10868b);
            } else {
                g0Var.d(i9, AbstractC0593i.w(bArr, w9, i13));
            }
            return w9 + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.D.a();
            }
            g0Var.d(i9, Integer.valueOf(p(bArr, i10)));
            return i10 + 4;
        }
        g0 c3 = g0.c();
        int i14 = (i9 & (-8)) | 4;
        int i15 = 0;
        while (true) {
            if (i10 >= i11) {
                break;
            }
            int w10 = w(bArr, i10, c0588d);
            i15 = c0588d.f10851a;
            if (i15 == i14) {
                i10 = w10;
                break;
            }
            i10 = u(i15, bArr, w10, i11, c3, c0588d);
        }
        if (i10 > i11 || i15 != i14) {
            throw com.google.crypto.tink.shaded.protobuf.D.f();
        }
        g0Var.d(i9, c3);
        return i10;
    }

    public static int v(int i9, byte[] bArr, int i10, C0588d c0588d) {
        int i11 = i9 & 127;
        int i12 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            c0588d.f10851a = i11 | (b9 << 7);
            return i12;
        }
        int i13 = i11 | ((b9 & Byte.MAX_VALUE) << 7);
        int i14 = i10 + 2;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            c0588d.f10851a = i13 | (b10 << 14);
            return i14;
        }
        int i15 = i13 | ((b10 & Byte.MAX_VALUE) << 14);
        int i16 = i10 + 3;
        byte b11 = bArr[i14];
        if (b11 >= 0) {
            c0588d.f10851a = i15 | (b11 << 21);
            return i16;
        }
        int i17 = i15 | ((b11 & Byte.MAX_VALUE) << 21);
        int i18 = i10 + 4;
        byte b12 = bArr[i16];
        if (b12 >= 0) {
            c0588d.f10851a = i17 | (b12 << 28);
            return i18;
        }
        int i19 = i17 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                c0588d.f10851a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int w(byte[] bArr, int i9, C0588d c0588d) {
        int i10 = i9 + 1;
        byte b9 = bArr[i9];
        if (b9 < 0) {
            return v(b9, bArr, i10, c0588d);
        }
        c0588d.f10851a = b9;
        return i10;
    }

    public static int x(int i9, byte[] bArr, int i10, int i11, A a2, C0588d c0588d) {
        AbstractC0608y abstractC0608y = (AbstractC0608y) a2;
        int w9 = w(bArr, i10, c0588d);
        abstractC0608y.k(c0588d.f10851a);
        while (w9 < i11) {
            int w10 = w(bArr, w9, c0588d);
            if (i9 != c0588d.f10851a) {
                break;
            }
            w9 = w(bArr, w10, c0588d);
            abstractC0608y.k(c0588d.f10851a);
        }
        return w9;
    }

    public static int y(byte[] bArr, int i9, C0588d c0588d) {
        int i10 = i9 + 1;
        long j9 = bArr[i9];
        if (j9 >= 0) {
            c0588d.f10852b = j9;
            return i10;
        }
        int i11 = i9 + 2;
        byte b9 = bArr[i10];
        long j10 = (j9 & 127) | ((b9 & Byte.MAX_VALUE) << 7);
        int i12 = 7;
        while (b9 < 0) {
            int i13 = i11 + 1;
            i12 += 7;
            j10 |= (r10 & Byte.MAX_VALUE) << i12;
            b9 = bArr[i11];
            i11 = i13;
        }
        c0588d.f10852b = j10;
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String z(Context context, String str) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 31 && M(context, null, str)) {
            return str;
        }
        if (i9 < 29) {
            if (!M(context, null, "android.permission.ACCESS_FINE_LOCATION")) {
                if (M(context, null, "android.permission.ACCESS_COARSE_LOCATION")) {
                    return "android.permission.ACCESS_COARSE_LOCATION";
                }
                return null;
            }
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        if (M(context, null, "android.permission.ACCESS_FINE_LOCATION")) {
            return "android.permission.ACCESS_FINE_LOCATION";
        }
    }

    public void S() {
    }

    public void R(int i9) {
    }
}
