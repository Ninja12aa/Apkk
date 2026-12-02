package com.onesignal.influence.domain;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public enum OSInfluenceType {
    DIRECT,
    INDIRECT,
    UNATTRIBUTED,
    DISABLED;


    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final OSInfluenceType fromString(@Nullable String str) {
            OSInfluenceType oSInfluenceType;
            if (str != null) {
                OSInfluenceType[] values = OSInfluenceType.values();
                int length = values.length;
                while (true) {
                    length--;
                    if (length >= 0) {
                        oSInfluenceType = values[length];
                        if (l.r(oSInfluenceType.name(), str, true)) {
                            break;
                        }
                    } else {
                        oSInfluenceType = null;
                        break;
                    }
                }
                if (oSInfluenceType != null) {
                    return oSInfluenceType;
                }
            }
            return OSInfluenceType.UNATTRIBUTED;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @JvmStatic
    @NotNull
    public static final OSInfluenceType fromString(@Nullable String str) {
        return Companion.fromString(str);
    }

    public final boolean isAttributed() {
        if (!isDirect() && !isIndirect()) {
            return false;
        }
        return true;
    }

    public final boolean isDirect() {
        if (this == DIRECT) {
            return true;
        }
        return false;
    }

    public final boolean isDisabled() {
        if (this == DISABLED) {
            return true;
        }
        return false;
    }

    public final boolean isIndirect() {
        if (this == INDIRECT) {
            return true;
        }
        return false;
    }

    public final boolean isUnattributed() {
        if (this == UNATTRIBUTED) {
            return true;
        }
        return false;
    }
}
