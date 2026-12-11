package com.swmansion.rnscreens.gamma.stack.header.config;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import io.sentry.protocol.FeatureFlags;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: StackHeaderInvalidationFlags.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0005J\u0010\u0010\u001f\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015\u0088\u0001\u0002¨\u0006$"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags;", "", "raw", "", "constructor-impl", "(I)I", "getRaw", "()I", "or", "other", "or-7cgdpso", "(II)I", "containsAny", "", FeatureFlags.TYPE, "containsAny-gLpVZxs", "(II)Z", "clearing", "clearing-7cgdpso", "isNotEmpty", "isNotEmpty-impl", "(I)Z", "isEmpty", "isEmpty-impl", "needsRebuild", "getNeedsRebuild-impl", "equals", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", InAppPurchaseConstants.METHOD_TO_STRING, "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
/* loaded from: classes4.dex */
public final class StackHeaderInvalidationFlags {
    private static final int ALL;
    private static final int APPEARANCE;
    private static final int BACK_BUTTON;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int NONE = m1486constructorimpl(0);
    private static final int SCROLL_FLAGS;
    private static final int STRUCTURE;
    private static final int SUBVIEWS;
    private static final int TITLE;
    private static final int TOOLBAR_MENU;
    private final int raw;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ StackHeaderInvalidationFlags m1484boximpl(int i) {
        return new StackHeaderInvalidationFlags(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m1486constructorimpl(int i) {
        return i;
    }

    /* renamed from: containsAny-gLpVZxs, reason: not valid java name */
    public static final boolean m1487containsAnygLpVZxs(int i, int i2) {
        return (i2 == 0 || (i & i2) == 0) ? false : true;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m1488equalsimpl(int i, Object obj) {
        return (obj instanceof StackHeaderInvalidationFlags) && i == ((StackHeaderInvalidationFlags) obj).m1496unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1489equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m1491hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m1492isEmptyimpl(int i) {
        return i == 0;
    }

    /* renamed from: isNotEmpty-impl, reason: not valid java name */
    public static final boolean m1493isNotEmptyimpl(int i) {
        return i != 0;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1495toStringimpl(int i) {
        return "StackHeaderInvalidationFlags(raw=" + i + ")";
    }

    public boolean equals(Object obj) {
        return m1488equalsimpl(this.raw, obj);
    }

    public int hashCode() {
        return m1491hashCodeimpl(this.raw);
    }

    public String toString() {
        return m1495toStringimpl(this.raw);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1496unboximpl() {
        return this.raw;
    }

    private /* synthetic */ StackHeaderInvalidationFlags(int i) {
        this.raw = i;
    }

    public final int getRaw() {
        return this.raw;
    }

    /* compiled from: StackHeaderInvalidationFlags.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags$Companion;", "", "<init>", "()V", "NONE", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags;", "getNONE-2a6ZA60", "()I", "I", "STRUCTURE", "getSTRUCTURE-2a6ZA60", "SUBVIEWS", "getSUBVIEWS-2a6ZA60", ShareConstants.TITLE, "getTITLE-2a6ZA60", "BACK_BUTTON", "getBACK_BUTTON-2a6ZA60", "SCROLL_FLAGS", "getSCROLL_FLAGS-2a6ZA60", "TOOLBAR_MENU", "getTOOLBAR_MENU-2a6ZA60", "APPEARANCE", "getAPPEARANCE-2a6ZA60", Rule.ALL, "getALL-2a6ZA60", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: getNONE-2a6ZA60, reason: not valid java name */
        public final int m1500getNONE2a6ZA60() {
            return StackHeaderInvalidationFlags.NONE;
        }

        /* renamed from: getSTRUCTURE-2a6ZA60, reason: not valid java name */
        public final int m1502getSTRUCTURE2a6ZA60() {
            return StackHeaderInvalidationFlags.STRUCTURE;
        }

        /* renamed from: getSUBVIEWS-2a6ZA60, reason: not valid java name */
        public final int m1503getSUBVIEWS2a6ZA60() {
            return StackHeaderInvalidationFlags.SUBVIEWS;
        }

        /* renamed from: getTITLE-2a6ZA60, reason: not valid java name */
        public final int m1504getTITLE2a6ZA60() {
            return StackHeaderInvalidationFlags.TITLE;
        }

        /* renamed from: getBACK_BUTTON-2a6ZA60, reason: not valid java name */
        public final int m1499getBACK_BUTTON2a6ZA60() {
            return StackHeaderInvalidationFlags.BACK_BUTTON;
        }

        /* renamed from: getSCROLL_FLAGS-2a6ZA60, reason: not valid java name */
        public final int m1501getSCROLL_FLAGS2a6ZA60() {
            return StackHeaderInvalidationFlags.SCROLL_FLAGS;
        }

        /* renamed from: getTOOLBAR_MENU-2a6ZA60, reason: not valid java name */
        public final int m1505getTOOLBAR_MENU2a6ZA60() {
            return StackHeaderInvalidationFlags.TOOLBAR_MENU;
        }

        /* renamed from: getAPPEARANCE-2a6ZA60, reason: not valid java name */
        public final int m1498getAPPEARANCE2a6ZA60() {
            return StackHeaderInvalidationFlags.APPEARANCE;
        }

        /* renamed from: getALL-2a6ZA60, reason: not valid java name */
        public final int m1497getALL2a6ZA60() {
            return StackHeaderInvalidationFlags.ALL;
        }
    }

    static {
        int m1486constructorimpl = m1486constructorimpl(1);
        STRUCTURE = m1486constructorimpl;
        int m1486constructorimpl2 = m1486constructorimpl(2);
        SUBVIEWS = m1486constructorimpl2;
        int m1486constructorimpl3 = m1486constructorimpl(4);
        TITLE = m1486constructorimpl3;
        int m1486constructorimpl4 = m1486constructorimpl(8);
        BACK_BUTTON = m1486constructorimpl4;
        int m1486constructorimpl5 = m1486constructorimpl(16);
        SCROLL_FLAGS = m1486constructorimpl5;
        int m1486constructorimpl6 = m1486constructorimpl(32);
        TOOLBAR_MENU = m1486constructorimpl6;
        int m1494or7cgdpso = m1494or7cgdpso(m1486constructorimpl3, m1486constructorimpl4);
        APPEARANCE = m1494or7cgdpso;
        ALL = m1494or7cgdpso(m1494or7cgdpso(m1494or7cgdpso(m1494or7cgdpso(m1486constructorimpl, m1486constructorimpl2), m1494or7cgdpso), m1486constructorimpl5), m1486constructorimpl6);
    }

    /* renamed from: or-7cgdpso, reason: not valid java name */
    public static final int m1494or7cgdpso(int i, int i2) {
        return m1486constructorimpl(i | i2);
    }

    /* renamed from: clearing-7cgdpso, reason: not valid java name */
    public static final int m1485clearing7cgdpso(int i, int i2) {
        return m1486constructorimpl(i & (~i2));
    }

    /* renamed from: getNeedsRebuild-impl, reason: not valid java name */
    public static final boolean m1490getNeedsRebuildimpl(int i) {
        return m1487containsAnygLpVZxs(i, m1494or7cgdpso(STRUCTURE, SUBVIEWS));
    }
}
