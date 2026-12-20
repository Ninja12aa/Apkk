package p041c9;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;
import p174kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: OneSignalUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lc9/j;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f16545a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f16546b = m.b(a.f16547a);

    /* JADX INFO: compiled from: OneSignalUtils.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16547a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            String strK;
            String strK2;
            String strK3;
            j.f16545a.getClass();
            Intrinsics.checkNotNullParameter("5.11.0", "version");
            List listSplit$default = StringsKt__StringsKt.split$default("5.11.0", new String[]{"-"}, false, 2, 2, null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{"."}, false, 0, 6, null);
            String str = (String) CollectionsKt.K(0, listSplit$default2);
            String str2 = "00";
            if (str == null || (strK = StringsKt.K(2, str)) == null) {
                strK = "00";
            }
            String str3 = (String) CollectionsKt.K(1, listSplit$default2);
            if (str3 == null || (strK2 = StringsKt.K(2, str3)) == null) {
                strK2 = "00";
            }
            String str4 = (String) CollectionsKt.K(2, listSplit$default2);
            if (str4 != null && (strK3 = StringsKt.K(2, str4)) != null) {
                str2 = strK3;
            }
            String strL = Dc.a.l(strK, strK2, str2);
            if (listSplit$default.size() <= 1) {
                return strL;
            }
            return strL + '-' + ((String) listSplit$default.get(1));
        }
    }

    private j() {
    }

    @NotNull
    public static String a() {
        return (String) f16546b.getValue();
    }

    public static boolean b(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        if (email.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        return patternCompile.matcher(email).matches();
    }

    public static boolean c(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (number.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        return patternCompile.matcher(number).matches();
    }
}
