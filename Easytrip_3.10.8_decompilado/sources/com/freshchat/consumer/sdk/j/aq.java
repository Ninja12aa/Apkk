package com.freshchat.consumer.sdk.j;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.freshchat.consumer.sdk.R;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class aq {
    public static int a(Context context, int i, int i2) {
        try {
            return aw.fa() ? context.getResources().getColor(i, context.getTheme()) : context.getResources().getColor(i);
        } catch (Resources.NotFoundException unused) {
            return i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r1.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        k(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (0 != 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context, int i, int i2, boolean z) {
        int i3 = -1;
        TypedArray typedArray = null;
        try {
            typedArray = i == 0 ? context.getTheme().obtainStyledAttributes(new int[]{i2}) : context.obtainStyledAttributes(i, new int[]{i2});
            if (typedArray != null && typedArray.getIndexCount() != 0) {
                i3 = typedArray.getResourceId(0, -1);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                typedArray.recycle();
            }
            throw th;
        }
    }

    public static int a(Context context, int i, boolean z) {
        return a(context, 0, i, z);
    }

    public static TypedValue a(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        return typedValue;
    }

    public static Drawable getDrawable(Context context, int i) {
        if (context == null) {
            return null;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null && aw.eY()) {
            drawable.setAutoMirrored(true);
        }
        return drawable;
    }

    public static int j(Context context, int i) {
        return a(context, i, true);
    }

    private static final void k(Context context, final int i) {
        String l = l(context, i);
        if (as.isEmpty(l)) {
            new Thread(new Runnable() { // from class: com.freshchat.consumer.sdk.j.aq.1
                @Override // java.lang.Runnable
                public void run() {
                    for (Field field : R.attr.class.getFields()) {
                        try {
                            if (field.getInt(null) == i) {
                                ai.e("FRESHCHAT", com.freshchat.consumer.sdk.b.c.THEME_ATTRIBUTE_MISSING.toString().replace("{{resource_name}}", field.getName()));
                            }
                        } catch (IllegalAccessException unused) {
                        }
                    }
                }
            }).start();
        } else {
            ai.e("FRESHCHAT", com.freshchat.consumer.sdk.b.c.THEME_ATTRIBUTE_MISSING.toString().replace("{{resource_name}}", l));
        }
    }

    public static String l(Context context, int i) {
        if (context != null && i > 0 && context.getResources() != null) {
            try {
                return context.getResources().getResourceEntryName(i);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return "";
    }

    public static int o(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }
}
