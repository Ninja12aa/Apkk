package p333v;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f36582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f36583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f36584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f36585d;

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
    public static final class C0477a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f36586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f36587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f36588c;
    }

    public a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f36582a = num;
        this.f36583b = num2;
        this.f36584c = num3;
        this.f36585d = num4;
    }

    @NonNull
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f36582a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f36583b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f36584c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f36585d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
