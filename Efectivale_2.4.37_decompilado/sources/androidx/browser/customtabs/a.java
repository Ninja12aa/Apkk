package androidx.browser.customtabs;

import android.os.Bundle;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f1824a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f1825b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f1826c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f1827d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.browser.customtabs.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0015a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f1828a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f1829b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f1830c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f1831d;

        public a a() {
            return new a(this.f1828a, this.f1829b, this.f1830c, this.f1831d);
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f1824a = num;
        this.f1825b = num2;
        this.f1826c = num3;
        this.f1827d = num4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f1824a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f1825b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f1826c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f1827d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
