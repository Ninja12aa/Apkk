package i3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1054d {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f7739a = Logger.getLogger(AbstractC1054d.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f7740b = new AtomicBoolean(false);

    public static boolean a() {
        if (f7740b.get()) {
            return true;
        }
        return false;
    }
}
