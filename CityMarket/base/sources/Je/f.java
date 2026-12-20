package Je;

import com.google.android.libraries.barhopper.RecognitionOptions;
import com.medallia.digital.mobilesdk.S0;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bµ\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LJe/f;", "", "", "encodeDefaults", "ignoreUnknownKeys", "isLenient", "allowStructuredMapKeys", "prettyPrint", "explicitNulls", "", "prettyPrintIndent", "coerceInputValues", "useArrayPolymorphism", "classDiscriminator", "allowSpecialFloatingPointValues", "useAlternativeNames", "LJe/w;", "namingStrategy", "decodeEnumsCaseInsensitive", "allowTrailingComma", "allowComments", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "classDiscriminatorMode", "<init>", "(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZLJe/w;ZZZLkotlinx/serialization/json/ClassDiscriminatorMode;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f4076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f4079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final ClassDiscriminatorMode f4085p;

    public f() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null);
    }

    public f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @NotNull String prettyPrintIndent, boolean z16, boolean z17, @NotNull String classDiscriminator, boolean z18, boolean z19, @Nullable w wVar, boolean z20, boolean z21, boolean z22, @NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.f4070a = z10;
        this.f4071b = z11;
        this.f4072c = z12;
        this.f4073d = z13;
        this.f4074e = z14;
        this.f4075f = z15;
        this.f4076g = prettyPrintIndent;
        this.f4077h = z16;
        this.f4078i = z17;
        this.f4079j = classDiscriminator;
        this.f4080k = z18;
        this.f4081l = z19;
        this.f4082m = z20;
        this.f4083n = z21;
        this.f4084o = z22;
        this.f4085p = classDiscriminatorMode;
    }

    public /* synthetic */ f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, w wVar, boolean z20, boolean z21, boolean z22, ClassDiscriminatorMode classDiscriminatorMode, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? S0.f24292a : str2, (i10 & 1024) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : wVar, (i10 & Segment.SIZE) != 0 ? false : z20, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z21, (i10 & RecognitionOptions.TEZ_CODE) != 0 ? false : z22, (i10 & 65536) != 0 ? ClassDiscriminatorMode.POLYMORPHIC : classDiscriminatorMode);
    }

    @NotNull
    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f4070a + ", ignoreUnknownKeys=" + this.f4071b + ", isLenient=" + this.f4072c + ", allowStructuredMapKeys=" + this.f4073d + ", prettyPrint=" + this.f4074e + ", explicitNulls=" + this.f4075f + ", prettyPrintIndent='" + this.f4076g + "', coerceInputValues=" + this.f4077h + ", useArrayPolymorphism=" + this.f4078i + ", classDiscriminator='" + this.f4079j + "', allowSpecialFloatingPointValues=" + this.f4080k + ", useAlternativeNames=" + this.f4081l + ", namingStrategy=null, decodeEnumsCaseInsensitive=" + this.f4082m + ", allowTrailingComma=" + this.f4083n + ", allowComments=" + this.f4084o + ", classDiscriminatorMode=" + this.f4085p + ')';
    }
}
