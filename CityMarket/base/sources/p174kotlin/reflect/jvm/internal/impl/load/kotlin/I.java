package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final I f31720k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final I f31726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final I f31728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final I f31729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f31730j;

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31731a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31731a = iArr;
        }
    }

    static {
        new a(null);
        I i10 = null;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        I i11 = null;
        boolean z15 = false;
        I i12 = null;
        DefaultConstructorMarker defaultConstructorMarker = null;
        I i13 = new I(z11, false, z12, z13, z14, i11, z15, i12, i10, z10, 1023, defaultConstructorMarker);
        I i14 = null;
        boolean z16 = true;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = false;
        boolean z22 = false;
        I i15 = null;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        I i16 = new I(z17, z18, z19, z20, z21, null, z22, i15, i14, z16, 511, defaultConstructorMarker2);
        new I(z11, true, z12, z13, z14, i11, z15, i12, i10, z10, 1021, defaultConstructorMarker);
        int i17 = 988;
        f31720k = new I(z11, false, z12, z13, z14, i13, z15, i12, i10, z10, i17, defaultConstructorMarker);
        new I(z17, z18, z19, z20, z21, i16, z22, i15, i14, z16, 476, defaultConstructorMarker2);
        new I(z11, true, z12, z13, z14, i13, z15, i12, i10, z10, i17, defaultConstructorMarker);
        boolean z23 = false;
        boolean z24 = true;
        new I(z11, z23, z12, z24, z14, i13, z15, i12, i10, z10, 983, defaultConstructorMarker);
        new I(z11, z23, z12, z24, z14, i13, z15, i12, i10, z10, 919, defaultConstructorMarker);
        new I(z11, z23, true, false, z14, i13, z15, i12, i10, z10, 984, defaultConstructorMarker);
    }

    public I() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    public I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, @Nullable I i10, boolean z15, @Nullable I i11, @Nullable I i12, boolean z16) {
        this.f31721a = z10;
        this.f31722b = z11;
        this.f31723c = z12;
        this.f31724d = z13;
        this.f31725e = z14;
        this.f31726f = i10;
        this.f31727g = z15;
        this.f31728h = i11;
        this.f31729i = i12;
        this.f31730j = z16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, I i10, boolean z15, I i11, I i12, boolean z16, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z17 = (i13 & 1) != 0 ? true : z10;
        boolean z18 = (i13 & 2) != 0 ? true : z11;
        boolean z19 = (i13 & 4) != 0 ? false : z12;
        boolean z20 = (i13 & 8) != 0 ? false : z13;
        boolean z21 = (i13 & 16) != 0 ? false : z14;
        I i14 = (i13 & 32) != 0 ? null : i10;
        this(z17, z18, z19, z20, z21, i14, (i13 & 64) == 0 ? z15 : true, (i13 & 128) != 0 ? i14 : i11, (i13 & 256) != 0 ? i14 : i12, (i13 & 512) == 0 ? z16 : false);
    }
}
