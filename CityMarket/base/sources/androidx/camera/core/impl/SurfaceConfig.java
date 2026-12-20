package androidx.camera.core.impl;

import O.o0;
import android.util.Size;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurfaceConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig;", "", "Landroidx/camera/core/impl/SurfaceConfig$ConfigType;", "configType", "Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;", "configSize", "Landroidx/camera/core/impl/StreamUseCase;", "streamUseCase", "<init>", "(Landroidx/camera/core/impl/SurfaceConfig$ConfigType;Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;Landroidx/camera/core/impl/StreamUseCase;)V", "a", "ConfigType", "ConfigSource", "ConfigSize", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SurfaceConfig {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f13671e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final StreamUseCase f13672f = StreamUseCase.DEFAULT;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final ConfigSize[] f13673g = {ConfigSize.S720P_16_9, ConfigSize.S1080P_4_3, ConfigSize.S1080P_16_9, ConfigSize.S1440P_16_9, ConfigSize.UHD, ConfigSize.X_VGA};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Object f13674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f13675i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConfigType f13676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConfigSize f13677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final StreamUseCase f13678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13679d;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PREVIEW' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;", "", "id", "", "relatedFixedSize", "Landroid/util/Size;", "<init>", "(Ljava/lang/String;IILandroid/util/Size;)V", "getId", "()I", "getRelatedFixedSize", "()Landroid/util/Size;", "VGA", "X_VGA", "S720P_16_9", "PREVIEW", "S1080P_4_3", "S1080P_16_9", "S1440P_4_3", "S1440P_16_9", "UHD", "RECORD", "MAXIMUM", "MAXIMUM_4_3", "MAXIMUM_16_9", "ULTRA_MAXIMUM", "NOT_SUPPORT", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ConfigSize {
        private static final /* synthetic */ p092fd.a $ENTRIES;
        private static final /* synthetic */ ConfigSize[] $VALUES;
        public static final ConfigSize MAXIMUM_16_9;
        public static final ConfigSize MAXIMUM_4_3;
        public static final ConfigSize NOT_SUPPORT;
        public static final ConfigSize PREVIEW;
        public static final ConfigSize RECORD;
        public static final ConfigSize ULTRA_MAXIMUM;
        private final int id;

        @Nullable
        private final Size relatedFixedSize;
        public static final ConfigSize VGA = new ConfigSize("VGA", 0, 0, new Size(640, 480));
        public static final ConfigSize X_VGA = new ConfigSize("X_VGA", 1, 1, new Size(1024, 768));
        public static final ConfigSize S720P_16_9 = new ConfigSize("S720P_16_9", 2, 2, new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720));
        public static final ConfigSize S1080P_4_3 = new ConfigSize("S1080P_4_3", 4, 4, new Size(1440, 1080));
        public static final ConfigSize S1080P_16_9 = new ConfigSize("S1080P_16_9", 5, 5, new Size(1920, 1080));
        public static final ConfigSize S1440P_4_3 = new ConfigSize("S1440P_4_3", 6, 6, new Size(1920, 1440));
        public static final ConfigSize S1440P_16_9 = new ConfigSize("S1440P_16_9", 7, 7, new Size(2560, 1440));
        public static final ConfigSize UHD = new ConfigSize("UHD", 8, 8, new Size(3840, 2160));
        public static final ConfigSize MAXIMUM = new ConfigSize("MAXIMUM", 10, 10, null, 2, null);

        private static final /* synthetic */ ConfigSize[] $values() {
            return new ConfigSize[]{VGA, X_VGA, S720P_16_9, PREVIEW, S1080P_4_3, S1080P_16_9, S1440P_4_3, S1440P_16_9, UHD, RECORD, MAXIMUM, MAXIMUM_4_3, MAXIMUM_16_9, ULTRA_MAXIMUM, NOT_SUPPORT};
        }

        static {
            Size size = null;
            int i10 = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            PREVIEW = new ConfigSize("PREVIEW", 3, 3, size, i10, defaultConstructorMarker);
            RECORD = new ConfigSize("RECORD", 9, 9, size, i10, defaultConstructorMarker);
            Size size2 = null;
            int i11 = 2;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            MAXIMUM_4_3 = new ConfigSize("MAXIMUM_4_3", 11, 11, size2, i11, defaultConstructorMarker2);
            Size size3 = null;
            int i12 = 2;
            DefaultConstructorMarker defaultConstructorMarker3 = null;
            MAXIMUM_16_9 = new ConfigSize("MAXIMUM_16_9", 12, 12, size3, i12, defaultConstructorMarker3);
            ULTRA_MAXIMUM = new ConfigSize("ULTRA_MAXIMUM", 13, 13, size2, i11, defaultConstructorMarker2);
            NOT_SUPPORT = new ConfigSize("NOT_SUPPORT", 14, 14, size3, i12, defaultConstructorMarker3);
            ConfigSize[] configSizeArr$values = $values();
            $VALUES = configSizeArr$values;
            $ENTRIES = p092fd.b.a(configSizeArr$values);
        }

        private ConfigSize(String str, int i10, int i11, Size size) {
            super(str, i10);
            this.id = i11;
            this.relatedFixedSize = size;
        }

        public /* synthetic */ ConfigSize(String str, int i10, int i11, Size size, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, i11, (i12 & 2) != 0 ? null : size);
        }

        @NotNull
        public static p092fd.a<ConfigSize> getEntries() {
            return $ENTRIES;
        }

        public static ConfigSize valueOf(String str) {
            return (ConfigSize) Enum.valueOf(ConfigSize.class, str);
        }

        public static ConfigSize[] values() {
            return (ConfigSize[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }

        @Nullable
        public final Size getRelatedFixedSize() {
            return this.relatedFixedSize;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigSource;", "", "<init>", "(Ljava/lang/String;I)V", "FEATURE_COMBINATION_TABLE", "CAPTURE_SESSION_TABLES", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ConfigSource {
        FEATURE_COMBINATION_TABLE,
        CAPTURE_SESSION_TABLES;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<ConfigSource> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIV", "YUV", "JPEG", "JPEG_R", "RAW", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ConfigType {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<ConfigType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$a;", "", "<init>", "()V", "Landroidx/camera/core/impl/StreamUseCase;", "DEFAULT_STREAM_USE_CASE", "Landroidx/camera/core/impl/StreamUseCase;", "", "Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;", "FEATURE_COMBO_QUERY_SUPPORTED_SIZES", "[Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;", "", "Landroidx/camera/core/impl/SurfaceConfig$ConfigType;", "", "IMAGE_FORMATS_BY_CONFIG_TYPE", "Ljava/util/Map;", "CONFIG_TYPES_BY_IMAGE_FORMAT", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static SurfaceConfig a(@NotNull ConfigType type, @NotNull ConfigSize size, @NotNull StreamUseCase streamUseCase) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            return new SurfaceConfig(type, size, streamUseCase);
        }

        public static /* synthetic */ SurfaceConfig b(a aVar, ConfigType configType, ConfigSize configSize) {
            StreamUseCase streamUseCase = SurfaceConfig.f13672f;
            aVar.getClass();
            return a(configType, configSize, streamUseCase);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e9 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
        @NotNull
        public static SurfaceConfig c(int i10, @NotNull Size size, @NotNull o0 surfaceSizeDefinition, int i11, @NotNull ConfigSource configSource, @NotNull StreamUseCase streamUseCase) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            Intrinsics.checkNotNullParameter(configSource, "configSource");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            ConfigType configType = (ConfigType) SurfaceConfig.f13675i.get(Integer.valueOf(i10));
            if (configType == null) {
                configType = ConfigType.PRIV;
            }
            ConfigSize configSize = ConfigSize.NOT_SUPPORT;
            int iA = V.c.a(size);
            if (i11 == 1) {
                if (iA <= V.c.a(surfaceSizeDefinition.h().get(Integer.valueOf(i10)))) {
                    configSize = ConfigSize.S720P_16_9;
                } else if (iA <= V.c.a(surfaceSizeDefinition.g().get(Integer.valueOf(i10)))) {
                    configSize = ConfigSize.S1440P_4_3;
                }
            } else if (configSource == ConfigSource.FEATURE_COMBINATION_TABLE) {
                Size size2 = surfaceSizeDefinition.d().get(Integer.valueOf(i10));
                for (ConfigSize configSize2 : SurfaceConfig.f13673g) {
                    if (size.equals(configSize2.getRelatedFixedSize())) {
                        configSize = configSize2;
                        break;
                    }
                }
                if (configSize == ConfigSize.NOT_SUPPORT && size.equals(size2)) {
                    configSize = ConfigSize.MAXIMUM;
                }
            } else if (iA <= V.c.a(surfaceSizeDefinition.a())) {
                configSize = ConfigSize.VGA;
            } else if (iA <= V.c.a(surfaceSizeDefinition.e())) {
                configSize = ConfigSize.PREVIEW;
            } else if (iA <= V.c.a(surfaceSizeDefinition.f())) {
                configSize = ConfigSize.RECORD;
            } else {
                Size size3 = surfaceSizeDefinition.d().get(Integer.valueOf(i10));
                Size size4 = surfaceSizeDefinition.i().get(Integer.valueOf(i10));
                if (size3 != null) {
                    if (iA <= size3.getHeight() * size3.getWidth()) {
                        if (i11 != 2) {
                            configSize = ConfigSize.MAXIMUM;
                        } else if (size4 != null) {
                            if (iA <= size4.getHeight() * size4.getWidth()) {
                                configSize = ConfigSize.ULTRA_MAXIMUM;
                            }
                        }
                    } else if (size4 != null) {
                        if (iA <= size4.getHeight() * size4.getWidth()) {
                            configSize = ConfigSize.ULTRA_MAXIMUM;
                        }
                    }
                } else if (i11 != 2) {
                    configSize = ConfigSize.MAXIMUM;
                } else if (size4 != null) {
                    if (iA <= size4.getHeight() * size4.getWidth()) {
                        configSize = ConfigSize.ULTRA_MAXIMUM;
                    }
                }
            }
            return a(configType, configSize, streamUseCase);
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13681a;

        static {
            int[] iArr = new int[ConfigSize.values().length];
            try {
                iArr[ConfigSize.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConfigSize.RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConfigSize.MAXIMUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConfigSize.MAXIMUM_4_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConfigSize.MAXIMUM_16_9.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConfigSize.ULTRA_MAXIMUM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ConfigSize.NOT_SUPPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f13681a = iArr;
        }
    }

    static {
        Map mapH = I.h(new Pair(ConfigType.YUV, 35), new Pair(ConfigType.JPEG, 256), new Pair(ConfigType.JPEG_R, 4101), new Pair(ConfigType.RAW, 32), new Pair(ConfigType.PRIV, 34));
        f13674h = mapH;
        Set<Map.Entry> setEntrySet = mapH.entrySet();
        int iC = H.c(p174kotlin.collections.q.m(setEntrySet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (ConfigType) entry.getKey());
        }
        f13675i = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public SurfaceConfig(@NotNull ConfigType configType, @NotNull ConfigSize configSize, @NotNull StreamUseCase streamUseCase) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        Intrinsics.checkNotNullParameter(configSize, "configSize");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        this.f13676a = configType;
        this.f13677b = configSize;
        this.f13678c = streamUseCase;
        Integer num = (Integer) f13674h.get(configType);
        this.f13679d = num != null ? num.intValue() : 0;
    }

    public /* synthetic */ SurfaceConfig(ConfigType configType, ConfigSize configSize, StreamUseCase streamUseCase, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(configType, configSize, (i10 & 4) != 0 ? f13672f : streamUseCase);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        return this.f13676a == surfaceConfig.f13676a && this.f13677b == surfaceConfig.f13677b && this.f13678c == surfaceConfig.f13678c;
    }

    public final int hashCode() {
        return this.f13678c.hashCode() + ((this.f13677b.hashCode() + (this.f13676a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "SurfaceConfig(configType=" + this.f13676a + ", configSize=" + this.f13677b + ", streamUseCase=" + this.f13678c + ')';
    }
}
