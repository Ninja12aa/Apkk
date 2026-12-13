package K;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import x.C1431i;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f4012a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f4013b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f4014c = new Object();

    public static Typeface a(Context context, int i9) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i9, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00d0 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface b(Context context, int i9, TypedValue typedValue, int i10, b bVar, boolean z8, boolean z9) {
        Resources resources = context.getResources();
        resources.getValue(i9, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i9) + "\" (" + Integer.toHexString(i9) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i11 = typedValue.assetCookie;
            C1431i c1431i = L.f.f4128b;
            Typeface typeface2 = (Typeface) c1431i.get(L.f.b(resources, i9, charSequence2, i11, i10));
            if (typeface2 != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new A6.l(18, bVar, typeface2));
                }
                typeface = typeface2;
            } else if (!z9) {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        d j9 = b.j(resources.getXml(i9), resources);
                        if (j9 == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (bVar != null) {
                                bVar.a(-3);
                            }
                        } else {
                            typeface = L.f.a(context, j9, resources, i9, charSequence2, typedValue.assetCookie, i10, bVar, z8);
                        }
                    } else {
                        int i12 = typedValue.assetCookie;
                        Typeface f9 = L.f.f4127a.f(context, resources, i9, charSequence2, i10);
                        if (f9 != null) {
                            c1431i.put(L.f.b(resources, i9, charSequence2, i12, i10), f9);
                        }
                        if (bVar != null) {
                            if (f9 != null) {
                                new Handler(Looper.getMainLooper()).post(new A6.l(18, bVar, f9));
                            } else {
                                bVar.a(-3);
                            }
                        }
                        typeface = f9;
                    }
                } catch (IOException e9) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), e9);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                } catch (XmlPullParserException e10) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), e10);
                    if (bVar != null) {
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                }
            }
        } else if (bVar != null) {
            bVar.a(-3);
        }
        if (typeface == null || bVar != null || z9) {
            return typeface;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i9) + " could not be retrieved.");
    }
}
