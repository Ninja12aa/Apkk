package com.google.android.recaptcha.internal;

import Q7.C;
import Q7.E;
import android.webkit.WebView;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzfw {
    private final WebView zza;
    private final C zzb;

    public zzfw(WebView webView, C c3) {
        this.zza = webView;
        this.zzb = c3;
    }

    public final void zzb(String str, String... strArr) {
        E.p(this.zzb, new zzfv((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
