package androidx.camera.camera2.internal.compat.quirk;

import D.InterfaceC0119z0;
import android.util.Pair;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements InterfaceC0119z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f5519a;

    static {
        HashSet hashSet = new HashSet();
        f5519a = hashSet;
        Locale locale = Locale.US;
        hashSet.add(new Pair("sprd".toLowerCase(locale), "lemp".toLowerCase(locale)));
        hashSet.add(new Pair("sprd".toLowerCase(locale), "DM20C".toLowerCase(locale)));
    }
}
