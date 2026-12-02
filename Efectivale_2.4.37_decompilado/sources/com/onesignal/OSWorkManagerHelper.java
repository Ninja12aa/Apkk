package com.onesignal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.Configuration;
import androidx.work.p;
import k0.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSWorkManagerHelper {

    @NotNull
    public static final OSWorkManagerHelper INSTANCE = new OSWorkManagerHelper();

    private OSWorkManagerHelper() {
    }

    @JvmStatic
    @NotNull
    public static final synchronized p getInstance(@NotNull Context context) {
        p f6;
        synchronized (OSWorkManagerHelper.class) {
            try {
                h.f(context, "context");
                if (!INSTANCE.isInitialized()) {
                    p.g(context, new Configuration.b().a());
                }
                f6 = p.f(context);
                h.e(f6, "WorkManager.getInstance(context)");
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6;
    }

    @SuppressLint({"RestrictedApi"})
    private final boolean isInitialized() {
        if (g.l() != null) {
            return true;
        }
        return false;
    }
}
