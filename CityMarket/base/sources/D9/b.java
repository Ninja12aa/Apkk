package D9;

import java.util.Locale;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguageProviderDevice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LD9/b;", "", "Lkotlin/Function0;", "Ljava/util/Locale;", "localeProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Set<String> f1187b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Locale> f1188a;

    /* JADX INFO: compiled from: LanguageProviderDevice.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a extends C2986p implements Function0<Locale> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1189a = new a();

        public a() {
            super(0, Locale.class, "getDefault", "getDefault()Ljava/util/Locale;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Locale invoke() {
            return Locale.getDefault();
        }
    }

    /* JADX INFO: renamed from: D9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LanguageProviderDevice.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"LD9/b$b;", "", "<init>", "()V", "", "CHINESE", "Ljava/lang/String;", "HEBREW_CORRECTED", "HEBREW_INCORRECT", "INDONESIAN_CORRECTED", "INDONESIAN_INCORRECT", "SIMPLIFIED_CHINESE", "SIMPLIFIED_CHINESE_SCRIPT", "TRADITIONAL_CHINESE", "", "TRADITIONAL_CHINESE_REGIONS", "Ljava/util/Set;", "TRADITIONAL_CHINESE_SCRIPT", "YIDDISH_CORRECTED", "YIDDISH_INCORRECT", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0015b {
        private C0015b() {
        }

        public /* synthetic */ C0015b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0015b(null);
        String[] elements = {"HK", "MO", "TW"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f1187b = C2978n.I(elements);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public b(@NotNull Function0<Locale> localeProvider) {
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        this.f1188a = localeProvider;
    }

    public /* synthetic */ b(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.f1189a : function0);
    }

    @NotNull
    public final String a() {
        Locale localeInvoke = this.f1188a.invoke();
        String language = localeInvoke.getLanguage();
        if (language != null) {
            int iHashCode = language.hashCode();
            if (iHashCode != 3365) {
                if (iHashCode != 3374) {
                    if (iHashCode != 3391) {
                        if (iHashCode == 3886 && language.equals("zh")) {
                            String script = localeInvoke.getScript();
                            return (!Intrinsics.a(script, "Hans") && (Intrinsics.a(script, "Hant") || f1187b.contains(localeInvoke.getCountry()))) ? "zh-Hant" : "zh-Hans";
                        }
                    } else if (language.equals("ji")) {
                        return "yi";
                    }
                } else if (language.equals("iw")) {
                    return "he";
                }
            } else if (language.equals("in")) {
                return "id";
            }
        }
        Intrinsics.c(language);
        return language;
    }
}
