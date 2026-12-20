package Je;

import com.medallia.digital.mobilesdk.S0;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public static r a(Function1 builderAction) {
        AbstractC0874a.C0048a from = AbstractC0874a.f4043d;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        C0877d c0877d = new C0877d(from);
        builderAction.invoke(c0877d);
        if (c0877d.f4068p) {
            if (!Intrinsics.a(c0877d.f4060h, S0.f24292a)) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (c0877d.f4061i != ClassDiscriminatorMode.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        boolean z10 = c0877d.f4057e;
        String str = c0877d.f4058f;
        if (z10) {
            if (!Intrinsics.a(str, "    ")) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!Intrinsics.a(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new r(new f(c0877d.f4053a, c0877d.f4055c, c0877d.f4056d, c0877d.f4067o, c0877d.f4057e, c0877d.f4054b, c0877d.f4058f, c0877d.f4059g, c0877d.f4068p, c0877d.f4060h, c0877d.f4066n, c0877d.f4062j, null, c0877d.f4063k, c0877d.f4064l, c0877d.f4065m, c0877d.f4061i), c0877d.f4069q);
    }
}
