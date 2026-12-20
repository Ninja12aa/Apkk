package Rd;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmMetadataVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends Qd.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final e f6625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final e f6626h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6627f;

    /* JADX INFO: compiled from: JvmMetadataVersion.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        e eVar = new e(2, 1, 0);
        f6625g = eVar;
        int i10 = eVar.f6359c;
        int i11 = eVar.f6358b;
        f6626h = (i11 == 1 && i10 == 9) ? new e(2, 0, 0) : new e(i11, i10 + 1, 0);
        new e(new int[0]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull int... numbers) {
        this(numbers, false);
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        this.f6627f = z10;
    }

    public final boolean b(@NotNull e metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        e eVar = f6625g;
        int i10 = this.f6358b;
        int i11 = this.f6359c;
        if (i10 == 2 && i11 == 0 && eVar.f6358b == 1 && eVar.f6359c == 8) {
            return true;
        }
        metadataVersionFromLanguageVersion.getClass();
        if (!this.f6627f) {
            eVar = f6626h;
        }
        eVar.getClass();
        int i12 = metadataVersionFromLanguageVersion.f6358b;
        int i13 = eVar.f6358b;
        if (i13 > i12 || (i13 >= i12 && eVar.f6359c > metadataVersionFromLanguageVersion.f6359c)) {
            metadataVersionFromLanguageVersion = eVar;
        }
        boolean z10 = false;
        if ((i10 == 1 && i11 == 0) || i10 == 0) {
            return false;
        }
        int i14 = metadataVersionFromLanguageVersion.f6358b;
        if (i10 > i14 || (i10 >= i14 && i11 > metadataVersionFromLanguageVersion.f6359c)) {
            z10 = true;
        }
        return !z10;
    }
}
