package p174kotlin.reflect.jvm.internal.impl.renderer;

import androidx.camera.camera2.pipe.internal.j;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.n;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {
    @NotNull
    public static final String a(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        String strC = fVar.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        if (!A.f32528a.contains(strC)) {
            for (int i10 = 0; i10 < strC.length(); i10++) {
                char cCharAt = strC.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strC.length() != 0 && Character.isJavaIdentifierStart(strC.codePointAt(0))) {
                String strC2 = fVar.c();
                Intrinsics.checkNotNullExpressionValue(strC2, "asString(...)");
                return strC2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strC3 = fVar.c();
        Intrinsics.checkNotNullExpressionValue(strC3, "asString(...)");
        sb2.append("`" + strC3);
        sb2.append('`');
        return sb2.toString();
    }

    @NotNull
    public static final String b(@NotNull List<f> pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        for (f fVar : pathSegments) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(a(fVar));
        }
        return sb2.toString();
    }

    @Nullable
    public static final String c(@NotNull String lowerRendered, @NotNull String lowerPrefix, @NotNull String upperRendered, @NotNull String upperPrefix, @NotNull String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (!n.q(lowerRendered, lowerPrefix, false) || !n.q(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strL = j.l(foldedPrefix, strSubstring);
        if (Intrinsics.a(strSubstring, strSubstring2)) {
            return strL;
        }
        if (!d(strSubstring, strSubstring2)) {
            return null;
        }
        return strL + '!';
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0036  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x0036, please report this as an issue */
    public static final boolean d(@NotNull String lower, @NotNull String upper) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        if (!Intrinsics.a(lower, n.o(upper, "?", ""))) {
            if (n.i(upper, "?", false)) {
                if (!Intrinsics.a(lower + '?', upper)) {
                    if (Intrinsics.a("(" + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (Intrinsics.a("(" + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
