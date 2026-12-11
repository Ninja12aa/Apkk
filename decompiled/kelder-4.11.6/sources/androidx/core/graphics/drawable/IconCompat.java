package androidx.core.graphics.drawable;

import C0.AbstractC0038a;
import F.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import k0.l;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f5606k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f5607a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5608b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f5609c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f5610d;

    /* renamed from: e, reason: collision with root package name */
    public int f5611e;

    /* renamed from: f, reason: collision with root package name */
    public int f5612f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f5613g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f5614h;

    /* renamed from: i, reason: collision with root package name */
    public String f5615i;
    public String j;

    public IconCompat() {
        this.f5607a = -1;
        this.f5609c = null;
        this.f5610d = null;
        this.f5611e = 0;
        this.f5612f = 0;
        this.f5613g = null;
        this.f5614h = f5606k;
        this.f5615i = null;
    }

    public static Bitmap a(Bitmap bitmap, boolean z2) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z2) {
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

    public static IconCompat b(int i5) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f5611e = i5;
        iconCompat.f5608b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        iconCompat.j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        return iconCompat;
    }

    public final int c() {
        int i5 = this.f5607a;
        if (i5 != -1) {
            if (i5 == 2) {
                return this.f5611e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        Object obj = this.f5608b;
        if (Build.VERSION.SDK_INT >= 28) {
            return l.f(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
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

    public final int d() {
        int i5 = this.f5607a;
        if (i5 != -1) {
            return i5;
        }
        Object obj = this.f5608b;
        if (Build.VERSION.SDK_INT >= 28) {
            return l.n(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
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

    public final Uri e() {
        int i5 = this.f5607a;
        if (i5 != -1) {
            if (i5 == 4 || i5 == 6) {
                return Uri.parse((String) this.f5608b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        Object obj = this.f5608b;
        if (Build.VERSION.SDK_INT >= 28) {
            return l.o(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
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

    public final Icon f(Context context) {
        Icon createWithBitmap;
        int i5 = this.f5607a;
        String str = null;
        r2 = null;
        InputStream openInputStream = null;
        str = null;
        str = null;
        switch (i5) {
            case -1:
                return (Icon) this.f5608b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.f5608b);
                break;
            case 2:
                if (i5 == -1) {
                    Object obj = this.f5608b;
                    if (Build.VERSION.SDK_INT >= 28) {
                        str = l.g(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
                        } catch (IllegalAccessException e6) {
                            Log.e("IconCompat", "Unable to get icon package", e6);
                        } catch (NoSuchMethodException e7) {
                            Log.e("IconCompat", "Unable to get icon package", e7);
                        } catch (InvocationTargetException e8) {
                            Log.e("IconCompat", "Unable to get icon package", e8);
                        }
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str2 = this.j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) this.f5608b).split(":", -1)[0] : this.j;
                }
                createWithBitmap = Icon.createWithResource(str, this.f5611e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.f5608b, this.f5611e, this.f5612f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.f5608b);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    createWithBitmap = Icon.createWithBitmap(a((Bitmap) this.f5608b, false));
                    break;
                } else {
                    createWithBitmap = AbstractC0038a.c((Bitmap) this.f5608b);
                    break;
                }
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = g.b(e());
                    break;
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + e());
                    }
                    Uri e9 = e();
                    String scheme = e9.getScheme();
                    if (FirebaseAnalytics.Param.CONTENT.equals(scheme) || Constants.FILE.equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(e9);
                        } catch (Exception e10) {
                            Log.w("IconCompat", "Unable to load image from URI: " + e9, e10);
                        }
                    } else {
                        try {
                            openInputStream = new FileInputStream(new File((String) this.f5608b));
                        } catch (FileNotFoundException e11) {
                            Log.w("IconCompat", "Unable to load image from path: " + e9, e11);
                        }
                    }
                    if (openInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + e());
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        createWithBitmap = Icon.createWithBitmap(a(BitmapFactory.decodeStream(openInputStream), false));
                        break;
                    } else {
                        createWithBitmap = AbstractC0038a.c(BitmapFactory.decodeStream(openInputStream));
                        break;
                    }
                }
        }
        ColorStateList colorStateList = this.f5613g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f5614h;
        if (mode != f5606k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f5607a == -1) {
            return String.valueOf(this.f5608b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f5607a) {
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
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f5607a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f5608b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f5608b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f5611e);
                if (this.f5612f != 0) {
                    sb.append(" off=");
                    sb.append(this.f5612f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f5608b);
                break;
        }
        if (this.f5613g != null) {
            sb.append(" tint=");
            sb.append(this.f5613g);
        }
        if (this.f5614h != f5606k) {
            sb.append(" mode=");
            sb.append(this.f5614h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i5) {
        this.f5609c = null;
        this.f5610d = null;
        this.f5611e = 0;
        this.f5612f = 0;
        this.f5613g = null;
        this.f5614h = f5606k;
        this.f5615i = null;
        this.f5607a = i5;
    }
}
