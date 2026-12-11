package io.flutter.plugins.urllauncher;

import G4.l;
import java.util.List;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class BrowserOptions {
    public static final Companion Companion = new Companion(null);
    private final boolean showTitle;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final BrowserOptions fromList(List<? extends Object> list) {
            return new BrowserOptions(((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue());
        }

        private Companion() {
        }
    }

    public BrowserOptions(boolean z2) {
        this.showTitle = z2;
    }

    public static /* synthetic */ BrowserOptions copy$default(BrowserOptions browserOptions, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = browserOptions.showTitle;
        }
        return browserOptions.copy(z2);
    }

    public final boolean component1() {
        return this.showTitle;
    }

    public final BrowserOptions copy(boolean z2) {
        return new BrowserOptions(z2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(BrowserOptions.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Boolean.valueOf(this.showTitle), Boolean.valueOf(((BrowserOptions) obj).showTitle));
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public int hashCode() {
        return (BrowserOptions.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Boolean.valueOf(this.showTitle));
    }

    public final List<Object> toList() {
        return l.e(Boolean.valueOf(this.showTitle));
    }

    public String toString() {
        return "BrowserOptions(showTitle=" + this.showTitle + ")";
    }
}
