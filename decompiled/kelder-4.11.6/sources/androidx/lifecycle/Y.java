package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6161a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f6162b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f6163c = false;

    public static void a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    public void b() {
    }
}
