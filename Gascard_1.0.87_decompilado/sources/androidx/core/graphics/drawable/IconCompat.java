package androidx.core.graphics.drawable;

import E2.a;
import I.d;
import O2.G6;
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
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f5797k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f5798a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5799b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f5800c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f5801d;

    /* renamed from: e, reason: collision with root package name */
    public int f5802e;

    /* renamed from: f, reason: collision with root package name */
    public int f5803f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f5804g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f5805h;

    /* renamed from: i, reason: collision with root package name */
    public String f5806i;
    public String j;

    public IconCompat() {
        this.f5798a = -1;
        this.f5800c = null;
        this.f5801d = null;
        this.f5802e = 0;
        this.f5803f = 0;
        this.f5804g = null;
        this.f5805h = f5797k;
        this.f5806i = null;
    }

    public static IconCompat a(Bundle bundle) {
        int i6 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i6);
        iconCompat.f5802e = bundle.getInt("int1");
        iconCompat.f5803f = bundle.getInt("int2");
        iconCompat.j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f5804g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f5805h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i6) {
            case -1:
            case 1:
            case 5:
                iconCompat.f5799b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i6);
                return null;
            case 2:
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f5799b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f5799b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat b(Icon icon) {
        icon.getClass();
        int c6 = G6.c(icon);
        if (c6 != 2) {
            if (c6 != 4) {
                if (c6 != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.f5799b = icon;
                    return iconCompat;
                }
                Uri d6 = G6.d(icon);
                d6.getClass();
                String uri = d6.toString();
                uri.getClass();
                IconCompat iconCompat2 = new IconCompat(6);
                iconCompat2.f5799b = uri;
                return iconCompat2;
            }
            Uri d7 = G6.d(icon);
            d7.getClass();
            String uri2 = d7.toString();
            uri2.getClass();
            IconCompat iconCompat3 = new IconCompat(4);
            iconCompat3.f5799b = uri2;
            return iconCompat3;
        }
        return e(null, G6.b(icon), G6.a(icon));
    }

    public static Bitmap c(Bitmap bitmap, boolean z3) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f2 = min;
        float f6 = 0.5f * f2;
        float f7 = 0.9166667f * f6;
        if (z3) {
            float f8 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f8, 0.0f, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.setShadowLayer(f8, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f6, f6, f7, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat d(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f5799b = bitmap;
        return iconCompat;
    }

    public static IconCompat e(Resources resources, String str, int i6) {
        str.getClass();
        if (i6 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f5802e = i6;
            if (resources != null) {
                try {
                    iconCompat.f5799b = resources.getResourceName(i6);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f5799b = str;
            }
            iconCompat.j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int f() {
        int i6 = this.f5798a;
        if (i6 == -1) {
            return G6.a(this.f5799b);
        }
        if (i6 == 2) {
            return this.f5802e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri g() {
        int i6 = this.f5798a;
        if (i6 == -1) {
            return G6.d(this.f5799b);
        }
        if (i6 != 4 && i6 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f5799b);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Icon h(Context context) {
        Icon createWithBitmap;
        String str;
        InputStream openInputStream;
        int i6 = Build.VERSION.SDK_INT;
        switch (this.f5798a) {
            case -1:
                return (Icon) this.f5799b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.f5799b);
                break;
            case 2:
                int i7 = this.f5798a;
                if (i7 == -1) {
                    str = G6.b(this.f5799b);
                } else if (i7 == 2) {
                    String str2 = this.j;
                    if (str2 != null && !TextUtils.isEmpty(str2)) {
                        str = this.j;
                    } else {
                        str = ((String) this.f5799b).split(":", -1)[0];
                    }
                } else {
                    throw new IllegalStateException("called getResPackage() on " + this);
                }
                createWithBitmap = Icon.createWithResource(str, this.f5802e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.f5799b, this.f5802e, this.f5803f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.f5799b);
                break;
            case 5:
                if (i6 >= 26) {
                    createWithBitmap = a.d((Bitmap) this.f5799b);
                    break;
                } else {
                    createWithBitmap = Icon.createWithBitmap(c((Bitmap) this.f5799b, false));
                    break;
                }
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i6 >= 30) {
                    createWithBitmap = d.b(g());
                    break;
                } else if (context != null) {
                    Uri g6 = g();
                    String scheme = g6.getScheme();
                    if (!"content".equals(scheme) && !"file".equals(scheme)) {
                        try {
                            openInputStream = new FileInputStream(new File((String) this.f5799b));
                        } catch (FileNotFoundException e5) {
                            Log.w("IconCompat", "Unable to load image from path: " + g6, e5);
                            openInputStream = null;
                            if (openInputStream != null) {
                            }
                        }
                    } else {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(g6);
                        } catch (Exception e6) {
                            Log.w("IconCompat", "Unable to load image from URI: " + g6, e6);
                            openInputStream = null;
                            if (openInputStream != null) {
                            }
                        }
                    }
                    if (openInputStream != null) {
                        if (i6 >= 26) {
                            createWithBitmap = a.d(BitmapFactory.decodeStream(openInputStream));
                            break;
                        } else {
                            createWithBitmap = Icon.createWithBitmap(c(BitmapFactory.decodeStream(openInputStream), false));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + g());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + g());
                }
                break;
        }
        ColorStateList colorStateList = this.f5804g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f5805h;
        if (mode != f5797k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f5798a == -1) {
            return String.valueOf(this.f5799b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f5798a) {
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
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f5798a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f5799b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f5799b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f5802e);
                if (this.f5803f != 0) {
                    sb.append(" off=");
                    sb.append(this.f5803f);
                    break;
                }
                break;
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f5799b);
                break;
        }
        if (this.f5804g != null) {
            sb.append(" tint=");
            sb.append(this.f5804g);
        }
        if (this.f5805h != f5797k) {
            sb.append(" mode=");
            sb.append(this.f5805h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i6) {
        this.f5800c = null;
        this.f5801d = null;
        this.f5802e = 0;
        this.f5803f = 0;
        this.f5804g = null;
        this.f5805h = f5797k;
        this.f5806i = null;
        this.f5798a = i6;
    }
}
