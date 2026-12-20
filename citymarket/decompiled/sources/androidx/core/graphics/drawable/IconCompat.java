package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f2824k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f2825a;

    /* renamed from: b, reason: collision with root package name */
    Object f2826b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f2827c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f2828d;

    /* renamed from: e, reason: collision with root package name */
    public int f2829e;

    /* renamed from: f, reason: collision with root package name */
    public int f2830f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f2831g;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f2832h;

    /* renamed from: i, reason: collision with root package name */
    public String f2833i;

    /* renamed from: j, reason: collision with root package name */
    public String f2834j;

    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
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

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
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

        static int c(Object obj) {
            StringBuilder sb2;
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                e = e10;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e("IconCompat", sb2.toString(), e);
                return -1;
            } catch (NoSuchMethodException e11) {
                e = e11;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e("IconCompat", sb2.toString(), e);
                return -1;
            } catch (InvocationTargetException e12) {
                e = e12;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e("IconCompat", sb2.toString(), e);
                return -1;
            }
        }

        static Uri d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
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

        static Drawable e(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
        
            if (r0 >= 26) goto L14;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        static Icon f(IconCompat iconCompat, Context context) {
            Bitmap bitmap;
            Icon createWithResource;
            Bitmap bitmap2;
            ColorStateList colorStateList;
            PorterDuff.Mode mode;
            switch (iconCompat.f2825a) {
                case -1:
                    return (Icon) iconCompat.f2826b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    bitmap = (Bitmap) iconCompat.f2826b;
                    createWithResource = Icon.createWithBitmap(bitmap);
                    colorStateList = iconCompat.f2831g;
                    if (colorStateList != null) {
                        createWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.f2832h;
                    if (mode != IconCompat.f2824k) {
                        createWithResource.setTintMode(mode);
                    }
                    return createWithResource;
                case 2:
                    createWithResource = Icon.createWithResource(iconCompat.f(), iconCompat.f2829e);
                    colorStateList = iconCompat.f2831g;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.f2832h;
                    if (mode != IconCompat.f2824k) {
                    }
                    return createWithResource;
                case 3:
                    createWithResource = Icon.createWithData((byte[]) iconCompat.f2826b, iconCompat.f2829e, iconCompat.f2830f);
                    colorStateList = iconCompat.f2831g;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.f2832h;
                    if (mode != IconCompat.f2824k) {
                    }
                    return createWithResource;
                case 4:
                    createWithResource = Icon.createWithContentUri((String) iconCompat.f2826b);
                    colorStateList = iconCompat.f2831g;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.f2832h;
                    if (mode != IconCompat.f2824k) {
                    }
                    return createWithResource;
                case 5:
                    if (Build.VERSION.SDK_INT >= 26) {
                        bitmap2 = (Bitmap) iconCompat.f2826b;
                        createWithResource = b.b(bitmap2);
                        colorStateList = iconCompat.f2831g;
                        if (colorStateList != null) {
                        }
                        mode = iconCompat.f2832h;
                        if (mode != IconCompat.f2824k) {
                        }
                        return createWithResource;
                    }
                    bitmap2 = (Bitmap) iconCompat.f2826b;
                    bitmap = IconCompat.a(bitmap2, false);
                    createWithResource = Icon.createWithBitmap(bitmap);
                    colorStateList = iconCompat.f2831g;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.f2832h;
                    if (mode != IconCompat.f2824k) {
                    }
                    return createWithResource;
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        createWithResource = d.a(iconCompat.h());
                        colorStateList = iconCompat.f2831g;
                        if (colorStateList != null) {
                        }
                        mode = iconCompat.f2832h;
                        if (mode != IconCompat.f2824k) {
                        }
                        return createWithResource;
                    }
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                    }
                    InputStream i11 = iconCompat.i(context);
                    if (i11 == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                    }
                    bitmap2 = BitmapFactory.decodeStream(i11);
                    break;
            }
        }
    }

    static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f2825a = -1;
        this.f2827c = null;
        this.f2828d = null;
        this.f2829e = 0;
        this.f2830f = 0;
        this.f2831g = null;
        this.f2832h = f2824k;
        this.f2833i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z10) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f10 = min;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        androidx.core.util.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f2826b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        androidx.core.util.c.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2829e = i10;
        if (resources != null) {
            try {
                iconCompat.f2826b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f2826b = str;
        }
        iconCompat.f2834j = str;
        return iconCompat;
    }

    private static String n(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap d() {
        int i10 = this.f2825a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f2826b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f2826b;
        }
        if (i10 == 5) {
            return a((Bitmap) this.f2826b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i10 = this.f2825a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.a(this.f2826b);
        }
        if (i10 == 2) {
            return this.f2829e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i10 = this.f2825a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.b(this.f2826b);
        }
        if (i10 == 2) {
            String str = this.f2834j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f2826b).split(":", -1)[0] : this.f2834j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i10 = this.f2825a;
        return (i10 != -1 || Build.VERSION.SDK_INT < 23) ? i10 : a.c(this.f2826b);
    }

    public Uri h() {
        int i10 = this.f2825a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.d(this.f2826b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f2826b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream i(Context context) {
        StringBuilder sb2;
        String str;
        Uri h10 = h();
        String scheme = h10.getScheme();
        if (FirebaseAnalytics.Param.CONTENT.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(h10);
            } catch (Exception e10) {
                e = e10;
                sb2 = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f2826b));
            } catch (FileNotFoundException e11) {
                e = e11;
                sb2 = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb2.append(str);
        sb2.append(h10);
        Log.w("IconCompat", sb2.toString(), e);
        return null;
    }

    public void j() {
        Parcelable parcelable;
        this.f2832h = PorterDuff.Mode.valueOf(this.f2833i);
        switch (this.f2825a) {
            case -1:
                parcelable = this.f2828d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f2828d;
                if (parcelable == null) {
                    byte[] bArr = this.f2827c;
                    this.f2826b = bArr;
                    this.f2825a = 3;
                    this.f2829e = 0;
                    this.f2830f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2827c, Charset.forName("UTF-16"));
                this.f2826b = str;
                if (this.f2825a == 2 && this.f2834j == null) {
                    this.f2834j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2826b = this.f2827c;
                return;
        }
        this.f2826b = parcelable;
    }

    public void k(boolean z10) {
        this.f2833i = this.f2832h.name();
        switch (this.f2825a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z10) {
                    Bitmap bitmap = (Bitmap) this.f2826b;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f2827c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f2827c = ((String) this.f2826b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2827c = (byte[]) this.f2826b;
                return;
            case 4:
            case 6:
                this.f2827c = this.f2826b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f2828d = (Parcelable) this.f2826b;
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.f(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public String toString() {
        int height;
        if (this.f2825a == -1) {
            return String.valueOf(this.f2826b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(n(this.f2825a));
        switch (this.f2825a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f2826b).getWidth());
                sb2.append("x");
                height = ((Bitmap) this.f2826b).getHeight();
                sb2.append(height);
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f2834j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f2829e);
                if (this.f2830f != 0) {
                    sb2.append(" off=");
                    height = this.f2830f;
                    sb2.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f2826b);
                break;
        }
        if (this.f2831g != null) {
            sb2.append(" tint=");
            sb2.append(this.f2831g);
        }
        if (this.f2832h != f2824k) {
            sb2.append(" mode=");
            sb2.append(this.f2832h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f2827c = null;
        this.f2828d = null;
        this.f2829e = 0;
        this.f2830f = 0;
        this.f2831g = null;
        this.f2832h = f2824k;
        this.f2833i = null;
        this.f2825a = i10;
    }
}
