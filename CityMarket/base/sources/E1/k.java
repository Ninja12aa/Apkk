package E1;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: Version.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LE1/k;", "", "", "major", "minor", "patch", "", "description", "<init>", "(IIILjava/lang/String;)V", "a", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class k implements Comparable<k> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f1645f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final k f1646g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f1650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f1651e;

    /* JADX INFO: compiled from: Version.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LE1/k$a;", "", "<init>", "()V", "", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static k a(@Nullable String str) {
            String strGroup;
            if (str != null && !StringsKt.G(str)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                    int i10 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 != null) {
                        int i11 = Integer.parseInt(strGroup2);
                        String strGroup3 = matcher.group(3);
                        if (strGroup3 != null) {
                            int i12 = Integer.parseInt(strGroup3);
                            String description = matcher.group(4) != null ? matcher.group(4) : "";
                            Intrinsics.checkNotNullExpressionValue(description, "description");
                            return new k(i10, i11, i12, description, null);
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Version.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<BigInteger> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final BigInteger invoke() {
            k kVar = k.this;
            return BigInteger.valueOf(kVar.f1647a).shiftLeft(32).or(BigInteger.valueOf(kVar.f1648b)).shiftLeft(32).or(BigInteger.valueOf(kVar.f1649c));
        }
    }

    static {
        new k(0, 0, 0, "");
        f1646g = new k(0, 1, 0, "");
        new k(1, 0, 0, "");
    }

    private k(int i10, int i11, int i12, String str) {
        this.f1647a = i10;
        this.f1648b = i11;
        this.f1649c = i12;
        this.f1650d = str;
        this.f1651e = m.b(new b());
    }

    public /* synthetic */ k(int i10, int i11, int i12, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str);
    }

    @Override // java.lang.Comparable
    public final int compareTo(k kVar) {
        k other = kVar;
        Intrinsics.checkNotNullParameter(other, "other");
        Object value = this.f1651e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bigInteger>(...)");
        Object value2 = other.f1651e.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f1647a == kVar.f1647a && this.f1648b == kVar.f1648b && this.f1649c == kVar.f1649c;
    }

    public final int hashCode() {
        return ((((527 + this.f1647a) * 31) + this.f1648b) * 31) + this.f1649c;
    }

    @NotNull
    public final String toString() {
        String str = this.f1650d;
        String strK = !StringsKt.G(str) ? B.l.k("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1647a);
        sb2.append('.');
        sb2.append(this.f1648b);
        sb2.append('.');
        return p183l7.h.g(sb2, this.f1649c, strK);
    }
}
