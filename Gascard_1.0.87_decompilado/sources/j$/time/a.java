package j$.time;

import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class a extends j$.com.android.tools.r8.a implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f10517b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* renamed from: a, reason: collision with root package name */
    public final ZoneId f10518a;

    public a(ZoneId zoneId) {
        this.f10518a = zoneId;
    }

    static {
        System.currentTimeMillis();
        f10517b = new a(ZoneOffset.UTC);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f10518a.equals(((a) obj).f10518a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10518a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f10518a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
    }
}
