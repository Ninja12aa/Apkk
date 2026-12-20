package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResourceLoaderUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f23070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f23071b;

    public static int getAnimId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "anim", f23071b);
    }

    public static int getColorId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "color", f23071b);
    }

    public static int getDimenId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "dimen", f23071b);
    }

    public static Drawable getDrawable(String str) {
        Context context = f23070a;
        if (context == null) {
            return null;
        }
        return context.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", f23071b);
    }

    public static int getIdId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "id", f23071b);
    }

    public static int getLayoutId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "layout", f23071b);
    }

    public static String getString(String str) {
        Context context = f23070a;
        return context == null ? "" : context.getResources().getString(getStringId(str));
    }

    public static String getString(String str, Object... objArr) {
        Context context = f23070a;
        return context == null ? "" : context.getResources().getString(getStringId(str), objArr);
    }

    public static int getStringId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "string", f23071b);
    }

    public static int getStyleId(String str) {
        Context context = f23070a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "style", f23071b);
    }

    public static Context getmContext() {
        return f23070a;
    }

    public static void setmContext(Context context) {
        f23070a = context;
        if (context != null) {
            f23071b = context.getPackageName();
        } else {
            f23071b = null;
            HMSLog.e("ResourceLoaderUtil", "context is null");
        }
    }
}
