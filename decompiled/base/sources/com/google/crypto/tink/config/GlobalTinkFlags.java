package com.google.crypto.tink.config;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class GlobalTinkFlags {
    public static final TinkFlag validateKeysetsOnParsing = new TinkFlagImpl(false);

    /* loaded from: classes.dex */
    private static class TinkFlagImpl implements TinkFlag {
        private final AtomicBoolean b;

        TinkFlagImpl(boolean z) {
            this.b = new AtomicBoolean(z);
        }

        @Override // com.google.crypto.tink.config.TinkFlag
        public boolean getValue() {
            return this.b.get();
        }
    }
}
