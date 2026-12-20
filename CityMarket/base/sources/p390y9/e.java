package p390y9;

import B8.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.s;

/* JADX INFO: compiled from: FidEnv.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ly9/e;", "", "", "googleServices", "", "agpVersion", "fidFlag", "fidRegisterApi", "defaultFirebaseApp", "firebaseInitProvider", "", "minSdk", "targetSdk", "senderMatch", "<init>", "(ZLjava/lang/String;ZZZZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f37905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final Integer f37910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Integer f37911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Boolean f37912i;

    public e(boolean z10, @Nullable String str, boolean z11, boolean z12, boolean z13, boolean z14, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool) {
        this.f37904a = z10;
        this.f37905b = str;
        this.f37906c = z11;
        this.f37907d = z12;
        this.f37908e = z13;
        this.f37909f = z14;
        this.f37910g = num;
        this.f37911h = num2;
        this.f37912i = bool;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0051  */
    @NotNull
    public final String a() {
        String strA;
        String string;
        String string2;
        String strConcat = "gs=".concat(h.t(this.f37904a));
        StringBuilder sb2 = new StringBuilder("agp=");
        String value = this.f37905b;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            StringBuilder sb3 = new StringBuilder();
            int length = value.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = value.charAt(i10);
                if (StringsKt.C("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789._+-", cCharAt)) {
                    sb3.append(cCharAt);
                }
            }
            String string3 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            strA = s.A(32, string3);
            if (strA.length() == 0) {
                strA = "-";
            }
        } else {
            strA = "-";
        }
        sb2.append(strA);
        String string4 = sb2.toString();
        String strConcat2 = "flag=".concat(h.t(this.f37906c));
        String strConcat3 = "reg=".concat(h.t(this.f37907d));
        String strConcat4 = "def=".concat(h.t(this.f37908e));
        String strConcat5 = "prov=".concat(h.t(this.f37909f));
        StringBuilder sb4 = new StringBuilder("min=");
        Integer num = this.f37910g;
        if (num == null || (string = num.toString()) == null) {
            string = "-";
        }
        sb4.append(string);
        String string5 = sb4.toString();
        StringBuilder sb5 = new StringBuilder("tgt=");
        Integer num2 = this.f37911h;
        if (num2 == null || (string2 = num2.toString()) == null) {
            string2 = "-";
        }
        sb5.append(string2);
        String string6 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("snd=");
        Boolean bool = this.f37912i;
        sb6.append(bool != null ? h.t(bool.booleanValue()) : "-");
        return CollectionsKt.N(p.g(strConcat, string4, strConcat2, strConcat3, strConcat4, strConcat5, string5, string6, sb6.toString()), ";", null, null, 0, null, 62);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f37904a == eVar.f37904a && Intrinsics.a(this.f37905b, eVar.f37905b) && this.f37906c == eVar.f37906c && this.f37907d == eVar.f37907d && this.f37908e == eVar.f37908e && this.f37909f == eVar.f37909f && Intrinsics.a(this.f37910g, eVar.f37910g) && Intrinsics.a(this.f37911h, eVar.f37911h) && Intrinsics.a(this.f37912i, eVar.f37912i);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f37904a) * 31;
        String str = this.f37905b;
        int iF = p183l7.h.f(p183l7.h.f(p183l7.h.f(p183l7.h.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f37906c), 31, this.f37907d), 31, this.f37908e), 31, this.f37909f);
        Integer num = this.f37910g;
        int iHashCode2 = (iF + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f37911h;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f37912i;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "FidEnvSnapshot(googleServices=" + this.f37904a + ", agpVersion=" + this.f37905b + ", fidFlag=" + this.f37906c + ", fidRegisterApi=" + this.f37907d + ", defaultFirebaseApp=" + this.f37908e + ", firebaseInitProvider=" + this.f37909f + ", minSdk=" + this.f37910g + ", targetSdk=" + this.f37911h + ", senderMatch=" + this.f37912i + ')';
    }
}
