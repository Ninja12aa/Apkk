package com.google.crypto.tink.config;

import com.google.crypto.tink.config.internal.TinkFipsUtil;

/* loaded from: classes.dex */
public abstract class TinkFips {
    public static boolean useOnlyFips() {
        return TinkFipsUtil.useOnlyFips();
    }
}
