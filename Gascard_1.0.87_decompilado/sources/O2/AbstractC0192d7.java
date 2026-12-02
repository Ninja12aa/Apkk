package O2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import e0.AbstractC0917c;
import java.util.WeakHashMap;
import n.C1430k0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.d7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0192d7 {
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.f7285c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList a(Context context, int i6) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        e0.h hVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        e0.i iVar = new e0.i(resources, theme);
        synchronized (e0.j.f7290c) {
            try {
                SparseArray sparseArray = (SparseArray) e0.j.f7289b.get(iVar);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (hVar = (e0.h) sparseArray.get(i6)) != null) {
                    if (hVar.f7284b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (hVar.f7285c != 0) {
                            }
                            colorStateList2 = hVar.f7283a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i6);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = e0.j.f7288a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i6, typedValue, true);
        int i7 = typedValue.type;
        if (i7 < 28 || i7 > 31) {
            try {
                colorStateList = AbstractC0917c.a(resources, resources.getXml(i6), theme);
            } catch (Exception e5) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            }
        }
        if (colorStateList != null) {
            synchronized (e0.j.f7290c) {
                try {
                    WeakHashMap weakHashMap = e0.j.f7289b;
                    SparseArray sparseArray2 = (SparseArray) weakHashMap.get(iVar);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        weakHashMap.put(iVar, sparseArray2);
                    }
                    sparseArray2.append(i6, new e0.h(colorStateList, iVar.f7286a.getConfiguration(), theme));
                } finally {
                }
            }
            return colorStateList;
        }
        return resources.getColorStateList(i6, theme);
    }

    public static Drawable b(Context context, int i6) {
        return C1430k0.b().c(context, i6);
    }
}
