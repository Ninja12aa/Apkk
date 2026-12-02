package O2;

import android.content.Context;
import java.util.UUID;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.f8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0213f8 {
    public static String a(Context context) {
        if (C1776k.a() == null) {
            synchronized (C1776k.c()) {
                if (C1776k.a() == null) {
                    String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                    if (!R1.a.b(C1776k.class)) {
                        try {
                            C1776k.f13458g = string;
                        } catch (Throwable th) {
                            R1.a.a(th, C1776k.class);
                        }
                    }
                    if (C1776k.a() == null) {
                        String str = "XZ" + UUID.randomUUID();
                        if (!R1.a.b(C1776k.class)) {
                            try {
                                C1776k.f13458g = str;
                            } catch (Throwable th2) {
                                R1.a.a(th2, C1776k.class);
                            }
                        }
                        context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", C1776k.a()).apply();
                    }
                }
            }
        }
        String a6 = C1776k.a();
        if (a6 != null) {
            return a6;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
