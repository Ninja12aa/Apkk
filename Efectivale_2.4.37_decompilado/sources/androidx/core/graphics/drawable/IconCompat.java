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
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f2737k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f2738a;

    /* renamed from: b, reason: collision with root package name */
    Object f2739b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f2740c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f2741d;

    /* renamed from: e, reason: collision with root package name */
    public int f2742e;

    /* renamed from: f, reason: collision with root package name */
    public int f2743f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f2744g;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f2745h;

    /* renamed from: i, reason: collision with root package name */
    public String f2746i;

    /* renamed from: j, reason: collision with root package name */
    public String f2747j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface IconType {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon resource", e7);
                return 0;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon resource", e8);
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon package", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon package", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon package", e8);
                return null;
            }
        }

        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e6);
                return -1;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e7);
                return -1;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e8);
                return -1;
            }
        }

        @Nullable
        @DoNotInline
        static Uri d(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon uri", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon uri", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon uri", e8);
                return null;
            }
        }

        @DoNotInline
        static Drawable e(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        @DoNotInline
        static Icon f(IconCompat iconCompat, Context context) {
            Icon createWithBitmap;
            switch (iconCompat.f2738a) {
                case androidx.viewpager.widget.a.POSITION_UNCHANGED /* -1 */:
                    return (Icon) iconCompat.f2739b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2739b);
                    break;
                case 2:
                    createWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f2742e);
                    break;
                case 3:
                    createWithBitmap = Icon.createWithData((byte[]) iconCompat.f2739b, iconCompat.f2742e, iconCompat.f2743f);
                    break;
                case 4:
                    createWithBitmap = Icon.createWithContentUri((String) iconCompat.f2739b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT >= 26) {
                        createWithBitmap = b.b((Bitmap) iconCompat.f2739b);
                        break;
                    } else {
                        createWithBitmap = Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f2739b, false));
                        break;
                    }
                case 6:
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 30) {
                        createWithBitmap = d.a(iconCompat.h());
                        break;
                    } else if (context != null) {
                        InputStream i7 = iconCompat.i(context);
                        if (i7 != null) {
                            if (i6 >= 26) {
                                createWithBitmap = b.b(BitmapFactory.decodeStream(i7));
                                break;
                            } else {
                                createWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(i7), false));
                                break;
                            }
                        } else {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                    } else {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                    }
            }
            ColorStateList colorStateList = iconCompat.f2744g;
            if (colorStateList != null) {
                createWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f2745h;
            if (mode != IconCompat.f2737k) {
                createWithBitmap.setTintMode(mode);
            }
            return createWithBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {
        @DoNotInline
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        @DoNotInline
        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        @DoNotInline
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        @DoNotInline
        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        @DoNotInline
        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        @DoNotInline
        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {
        @DoNotInline
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @RestrictTo
    public IconCompat() {
        this.f2738a = -1;
        this.f2740c = null;
        this.f2741d = null;
        this.f2742e = 0;
        this.f2743f = 0;
        this.f2744g = null;
        this.f2745h = f2737k;
        this.f2746i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z6) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z6) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        androidx.core.util.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f2739b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i6) {
        androidx.core.util.b.c(str);
        if (i6 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f2742e = i6;
            if (resources != null) {
                try {
                    iconCompat.f2739b = resources.getResourceName(i6);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f2739b = str;
            }
            iconCompat.f2747j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    private static String n(int i6) {
        switch (i6) {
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
        int i6 = this.f2738a;
        if (i6 == -1) {
            Object obj = this.f2739b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i6 == 1) {
            return (Bitmap) this.f2739b;
        }
        if (i6 == 5) {
            return a((Bitmap) this.f2739b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i6 = this.f2738a;
        if (i6 == -1) {
            return a.a(this.f2739b);
        }
        if (i6 == 2) {
            return this.f2742e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i6 = this.f2738a;
        if (i6 == -1) {
            return a.b(this.f2739b);
        }
        if (i6 == 2) {
            String str = this.f2747j;
            if (str != null && !TextUtils.isEmpty(str)) {
                return this.f2747j;
            }
            return ((String) this.f2739b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i6 = this.f2738a;
        if (i6 == -1) {
            return a.c(this.f2739b);
        }
        return i6;
    }

    public Uri h() {
        int i6 = this.f2738a;
        if (i6 == -1) {
            return a.d(this.f2739b);
        }
        if (i6 != 4 && i6 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f2739b);
    }

    public InputStream i(Context context) {
        Uri h6 = h();
        String scheme = h6.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme)) {
            try {
                return new FileInputStream(new File((String) this.f2739b));
            } catch (FileNotFoundException e6) {
                Log.w("IconCompat", "Unable to load image from path: " + h6, e6);
                return null;
            }
        }
        try {
            return context.getContentResolver().openInputStream(h6);
        } catch (Exception e7) {
            Log.w("IconCompat", "Unable to load image from URI: " + h6, e7);
            return null;
        }
    }

    public void j() {
        this.f2745h = PorterDuff.Mode.valueOf(this.f2746i);
        switch (this.f2738a) {
            case androidx.viewpager.widget.a.POSITION_UNCHANGED /* -1 */:
                Parcelable parcelable = this.f2741d;
                if (parcelable != null) {
                    this.f2739b = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2741d;
                if (parcelable2 != null) {
                    this.f2739b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2740c;
                this.f2739b = bArr;
                this.f2738a = 3;
                this.f2742e = 0;
                this.f2743f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2740c, Charset.forName("UTF-16"));
                this.f2739b = str;
                if (this.f2738a == 2 && this.f2747j == null) {
                    this.f2747j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2739b = this.f2740c;
                return;
        }
    }

    public void k(boolean z6) {
        this.f2746i = this.f2745h.name();
        switch (this.f2738a) {
            case androidx.viewpager.widget.a.POSITION_UNCHANGED /* -1 */:
                if (!z6) {
                    this.f2741d = (Parcelable) this.f2739b;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z6) {
                    Bitmap bitmap = (Bitmap) this.f2739b;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f2740c = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f2741d = (Parcelable) this.f2739b;
                return;
            case 2:
                this.f2740c = ((String) this.f2739b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2740c = (byte[]) this.f2739b;
                return;
            case 4:
            case 6:
                this.f2740c = this.f2739b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        return a.f(this, context);
    }

    public String toString() {
        if (this.f2738a == -1) {
            return String.valueOf(this.f2739b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(n(this.f2738a));
        switch (this.f2738a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2739b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2739b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2747j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2742e);
                if (this.f2743f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2743f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2739b);
                break;
        }
        if (this.f2744g != null) {
            sb.append(" tint=");
            sb.append(this.f2744g);
        }
        if (this.f2745h != f2737k) {
            sb.append(" mode=");
            sb.append(this.f2745h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i6) {
        this.f2740c = null;
        this.f2741d = null;
        this.f2742e = 0;
        this.f2743f = 0;
        this.f2744g = null;
        this.f2745h = f2737k;
        this.f2746i = null;
        this.f2738a = i6;
    }
}
