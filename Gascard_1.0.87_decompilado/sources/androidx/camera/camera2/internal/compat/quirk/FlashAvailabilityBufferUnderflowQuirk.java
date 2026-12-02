package androidx.camera.camera2.internal.compat.quirk;

import H.InterfaceC0103u0;
import android.util.Pair;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements InterfaceC0103u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f5753a;

    static {
        HashSet hashSet = new HashSet();
        f5753a = hashSet;
        Locale locale = Locale.US;
        hashSet.add(new Pair("sprd".toLowerCase(locale), "lemp".toLowerCase(locale)));
        hashSet.add(new Pair("sprd".toLowerCase(locale), "DM20C".toLowerCase(locale)));
    }
}
