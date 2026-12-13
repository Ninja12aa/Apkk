package v0;

import java.util.HashSet;

/* renamed from: v0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1382y {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f17015a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static String f17016b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (AbstractC1382y.class) {
            if (f17015a.add(str)) {
                f17016b += ", " + str;
            }
        }
    }
}
