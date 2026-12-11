package io.flutter.plugins.imagepicker;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CacheRetrievalType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ CacheRetrievalType[] $VALUES;
    public static final Companion Companion;
    public static final CacheRetrievalType IMAGE = new CacheRetrievalType("IMAGE", 0, 0);
    public static final CacheRetrievalType VIDEO = new CacheRetrievalType("VIDEO", 1, 1);
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CacheRetrievalType ofRaw(int i5) {
            for (CacheRetrievalType cacheRetrievalType : CacheRetrievalType.values()) {
                if (cacheRetrievalType.getRaw() == i5) {
                    return cacheRetrievalType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ CacheRetrievalType[] $values() {
        return new CacheRetrievalType[]{IMAGE, VIDEO};
    }

    static {
        CacheRetrievalType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private CacheRetrievalType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static CacheRetrievalType valueOf(String str) {
        return (CacheRetrievalType) Enum.valueOf(CacheRetrievalType.class, str);
    }

    public static CacheRetrievalType[] values() {
        return (CacheRetrievalType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
