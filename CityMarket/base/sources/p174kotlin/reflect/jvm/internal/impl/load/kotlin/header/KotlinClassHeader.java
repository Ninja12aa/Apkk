package p174kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import Rd.e;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinClassHeader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Kind f31749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f31750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String[] f31751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String[] f31752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String[] f31753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f31754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31755g;

    /* JADX INFO: compiled from: KotlinClassHeader.kt */
    public enum Kind {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        @NotNull
        private static final Map<Integer, Kind> entryById;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f31756id;
        private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: compiled from: KotlinClassHeader.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Kind[] kindArrValues = values();
            int iC = H.c(kindArrValues.length);
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.f31756id), kind);
            }
            entryById = linkedHashMap;
        }

        Kind(int i10) {
            this.f31756id = i10;
        }

        @NotNull
        public static final Kind getById(int i10) {
            Companion.getClass();
            Kind kind = (Kind) entryById.get(Integer.valueOf(i10));
            return kind == null ? UNKNOWN : kind;
        }
    }

    public KotlinClassHeader(@NotNull Kind kind, @NotNull e metadataVersion, @Nullable String[] strArr, @Nullable String[] strArr2, @Nullable String[] strArr3, @Nullable String str, int i10, @Nullable String str2, @Nullable byte[] bArr) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f31749a = kind;
        this.f31750b = metadataVersion;
        this.f31751c = strArr;
        this.f31752d = strArr2;
        this.f31753e = strArr3;
        this.f31754f = str;
        this.f31755g = i10;
    }

    @NotNull
    public final String toString() {
        return this.f31749a + " version=" + this.f31750b;
    }
}
