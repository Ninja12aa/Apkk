package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f14560k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f14563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f14564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f14567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f14568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14570j;

    public static class a {
        private a() {
        }

        public static IconCompat a(@NonNull Icon icon) {
            icon.getClass();
            int iD = d(icon);
            if (iD == 2) {
                return IconCompat.d(null, c(icon), b(icon));
            }
            if (iD == 4) {
                Uri uriE = e(icon);
                PorterDuff.Mode mode = IconCompat.f14560k;
                uriE.getClass();
                String string = uriE.toString();
                string.getClass();
                IconCompat iconCompat = new IconCompat(4);
                iconCompat.f14562b = string;
                return iconCompat;
            }
            if (iD != 6) {
                IconCompat iconCompat2 = new IconCompat(-1);
                iconCompat2.f14562b = icon;
                return iconCompat2;
            }
            Uri uriE2 = e(icon);
            PorterDuff.Mode mode2 = IconCompat.f14560k;
            uriE2.getClass();
            String string2 = uriE2.toString();
            string2.getClass();
            IconCompat iconCompat3 = new IconCompat(6);
            iconCompat3.f14562b = string2;
            return iconCompat3;
        }

        public static int b(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        public static String c(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        public static int d(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        public static Uri e(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        public static Drawable f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        public static Icon g(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            String strC;
            InputStream inputStreamOpenInputStream;
            switch (iconCompat.f14561a) {
                case -1:
                    return (Icon) iconCompat.f14562b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f14562b);
                    break;
                case 2:
                    int i10 = iconCompat.f14561a;
                    if (i10 == -1) {
                        strC = c(iconCompat.f14562b);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("called getResPackage() on " + iconCompat);
                        }
                        String str = iconCompat.f14570j;
                        strC = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.f14562b).split(":", -1)[0] : iconCompat.f14570j;
                    }
                    iconCreateWithBitmap = Icon.createWithResource(strC, iconCompat.f14565e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f14562b, iconCompat.f14565e, iconCompat.f14566f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f14562b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.b((Bitmap) iconCompat.f14562b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.f());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.f());
                        }
                        Uri uriF = iconCompat.f();
                        String scheme = uriF.getScheme();
                        if ("content".equals(scheme) || Constants.FILE.equals(scheme)) {
                            try {
                                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriF);
                            } catch (Exception e10) {
                                Log.w("IconCompat", "Unable to load image from URI: " + uriF, e10);
                                inputStreamOpenInputStream = null;
                            }
                        } else {
                            try {
                                inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.f14562b));
                            } catch (FileNotFoundException e11) {
                                Log.w("IconCompat", "Unable to load image from path: " + uriF, e11);
                                inputStreamOpenInputStream = null;
                            }
                        }
                        if (inputStreamOpenInputStream == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.f());
                        }
                        iconCreateWithBitmap = b.b(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f14567g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f14568h;
            if (mode != IconCompat.f14560k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    public static class b {
        private b() {
        }

        public static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        public static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    public static class c {
        private c() {
        }

        public static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        public static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        public static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        public static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    public static class d {
        private d() {
        }

        public static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f14561a = -1;
        this.f14563c = null;
        this.f14564d = null;
        this.f14565e = 0;
        this.f14566f = 0;
        this.f14567g = null;
        this.f14568h = f14560k;
        this.f14569i = null;
    }

    public IconCompat(int i10) {
        this.f14563c = null;
        this.f14564d = null;
        this.f14565e = 0;
        this.f14566f = 0;
        this.f14567g = null;
        this.f14568h = f14560k;
        this.f14569i = null;
        this.f14561a = i10;
    }

    public static IconCompat b(@NonNull Bundle bundle) {
        int i10 = bundle.getInt(S0.f24292a);
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f14565e = bundle.getInt("int1");
        iconCompat.f14566f = bundle.getInt("int2");
        iconCompat.f14570j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f14567g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f14568h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                iconCompat.f14562b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i10);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f14562b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f14562b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    @NonNull
    public static IconCompat c(@NonNull Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f14562b = bitmap;
        return iconCompat;
    }

    @NonNull
    public static IconCompat d(Resources resources, @NonNull String str, int i10) {
        str.getClass();
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f14565e = i10;
        if (resources != null) {
            try {
                iconCompat.f14562b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f14562b = str;
        }
        iconCompat.f14570j = str;
        return iconCompat;
    }

    public final int e() {
        int i10 = this.f14561a;
        if (i10 == -1) {
            return a.b(this.f14562b);
        }
        if (i10 == 2) {
            return this.f14565e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public final Uri f() {
        int i10 = this.f14561a;
        if (i10 == -1) {
            return a.e(this.f14562b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f14562b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @NonNull
    public final String toString() {
        String str;
        if (this.f14561a == -1) {
            return String.valueOf(this.f14562b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f14561a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
        }
        sb2.append(str);
        switch (this.f14561a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f14562b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f14562b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f14570j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f14565e);
                if (this.f14566f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f14566f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f14562b);
                break;
        }
        if (this.f14567g != null) {
            sb2.append(" tint=");
            sb2.append(this.f14567g);
        }
        if (this.f14568h != f14560k) {
            sb2.append(" mode=");
            sb2.append(this.f14568h);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
