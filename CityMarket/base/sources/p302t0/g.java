package p302t0;

import C6.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.io.IOException;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourcesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f36002a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<d, SparseArray<c>> f36003b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f36004c = new Object();

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class a {
        private a() {
        }

        public static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        public static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class b {
        private b() {
        }

        public static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        @NonNull
        public static ColorStateList b(@NonNull Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f36005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f36006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36007c;

        public c(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration, Resources.Theme theme) {
            this.f36005a = colorStateList;
            this.f36006b = configuration;
            this.f36007c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f36008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources.Theme f36009b;

        public d(@NonNull Resources resources, Resources.Theme theme) {
            this.f36008a = resources;
            this.f36009b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f36008a.equals(dVar.f36008a) && Objects.equals(this.f36009b, dVar.f36009b);
        }

        public final int hashCode() {
            return Objects.hash(this.f36008a, this.f36009b);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static abstract class e {
        public final void a(int i10) {
            new Handler(Looper.getMainLooper()).post(new f(this, i10, 2));
        }

        public abstract void b(int i10);

        public abstract void c(@NonNull Typeface typeface);
    }

    private g() {
    }

    public static Typeface a(@NonNull Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i10, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    public static Typeface b(@NonNull Context context, int i10, @NonNull TypedValue typedValue, int i11, e eVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i12 = typedValue.assetCookie;
            p080f0.g<String, Typeface> gVar = p318u0.e.f36485b;
            Typeface typefaceB = gVar.b(p318u0.e.b(resources, i10, string, i12, i11));
            if (typefaceB != null) {
                if (eVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC2457z(13, eVar, typefaceB));
                }
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        t0.e.b bVarA = p302t0.e.a(resources.getXml(i10), resources);
                        if (bVarA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (eVar != null) {
                                eVar.a(-3);
                            }
                        } else {
                            typefaceA = p318u0.e.a(context, bVarA, resources, i10, string, typedValue.assetCookie, i11, eVar, z10);
                        }
                    } else {
                        int i13 = typedValue.assetCookie;
                        typefaceB = p318u0.e.f36484a.d(context, resources, i10, string, i11);
                        if (typefaceB != null) {
                            gVar.c(p318u0.e.b(resources, i10, string, i13, i11), typefaceB);
                        }
                        if (eVar != null) {
                            if (typefaceB != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC2457z(13, eVar, typefaceB));
                            } else {
                                eVar.a(-3);
                            }
                        }
                    }
                } catch (IOException e10) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e10);
                    if (eVar != null) {
                        eVar.a(-3);
                    }
                } catch (XmlPullParserException e11) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e11);
                    if (eVar != null) {
                        eVar.a(-3);
                    }
                }
            }
            typefaceA = typefaceB;
        } else if (eVar != null) {
            eVar.a(-3);
        }
        if (typefaceA != null || eVar != null || z11) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }
}
