package o3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498a {

    /* renamed from: b, reason: collision with root package name */
    public static final C1498a f12188b = new C1498a(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a, reason: collision with root package name */
    public final Map f12189a;

    public C1498a(Map map) {
        this.f12189a = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1498a)) {
            return false;
        }
        return this.f12189a.equals(((C1498a) obj).f12189a);
    }

    public final int hashCode() {
        return this.f12189a.hashCode();
    }

    public final String toString() {
        return this.f12189a.toString();
    }
}
