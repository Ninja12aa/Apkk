package com.google.android.recaptcha.internal;

import P7.h;
import P7.p;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class zzeg {
    private zzeg() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int zzc(String str) {
        String C8 = p.C("18.6.1", ".", StringUtils.EMPTY);
        int I8 = h.I(C8, "-", 0, 6);
        if (I8 != -1) {
            C8 = C8.substring(0, I8);
            k.e(C8, "substring(...)");
        }
        return Integer.parseInt(C8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzd(String str) {
        return "cesdb".concat(h.P("18.6.1", "-", StringUtils.EMPTY));
    }

    public /* synthetic */ zzeg(f fVar) {
    }
}
