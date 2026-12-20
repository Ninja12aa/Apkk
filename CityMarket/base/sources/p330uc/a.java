package p330uc;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p282rc.b;

/* JADX INFO: compiled from: PreferencesHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Luc/a;", "", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "a", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"CommitPrefEdits"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f36573a;

    /* JADX INFO: renamed from: uc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferencesHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Luc/a$a;", "", "<init>", "()V", "", "PREF_API_KEY", "Ljava/lang/String;", "PREF_DEFAULT_ITEM_SECTION", "PREF_GROUPS_SHOWN_FOR_FIRST_TERM", "PREF_ID", "PREF_MEDIA_SERVICE_URL", "PREF_QUIZZES_SERVICE_URL", "PREF_SERVICE_PORT", "PREF_SERVICE_SCHEME", "PREF_SERVICE_URL", "SESSION_ID", "SESSION_LAST_ACCESS", "", "SESSION_TIME_THRESHOLD", "I", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0476a {
        private C0476a() {
        }

        public /* synthetic */ C0476a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0476a(null);
    }

    public a(@NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.f36573a = preferences;
    }

    public static int d(a aVar, b.C0453b c0453b, int i10) {
        if ((i10 & 1) != 0) {
            c0453b = null;
        }
        SharedPreferences sharedPreferences = aVar.f36573a;
        if (!sharedPreferences.contains("session_id")) {
            sharedPreferences.edit().putInt("session_id", 1).apply();
            if (c0453b == null) {
                return 1;
            }
            c0453b.invoke(String.valueOf(1));
            return 1;
        }
        if (System.currentTimeMillis() - sharedPreferences.getLong("session_last_access", System.currentTimeMillis()) > 1800000) {
            int i11 = sharedPreferences.getInt("session_id", 1) + 1;
            sharedPreferences.edit().putInt("session_id", i11).apply();
            if (c0453b != null) {
                c0453b.invoke(String.valueOf(i11));
            }
        }
        sharedPreferences.edit().putLong("session_last_access", System.currentTimeMillis()).apply();
        return sharedPreferences.getInt("session_id", 1);
    }

    @NotNull
    public final String a() {
        String string = this.f36573a.getString("api key", "");
        Intrinsics.c(string);
        Intrinsics.checkNotNullExpressionValue(string, "preferences.getString(PREF_API_KEY, \"\")!!");
        return string;
    }

    @NotNull
    public final String b() {
        String string = this.f36573a.getString("default_item_section", "");
        Intrinsics.c(string);
        Intrinsics.checkNotNullExpressionValue(string, "preferences.getString(PR…FAULT_ITEM_SECTION, \"\")!!");
        return string;
    }

    @NotNull
    public final String c() {
        String string = this.f36573a.getString("id", "");
        Intrinsics.c(string);
        Intrinsics.checkNotNullExpressionValue(string, "preferences.getString(PREF_ID, \"\")!!");
        return string;
    }
}
