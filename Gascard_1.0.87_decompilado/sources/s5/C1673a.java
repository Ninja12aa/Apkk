package s5;

import java.io.Serializable;
import kotlin.Lazy;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1673a implements Lazy, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Object f12835H;

    public C1673a(Object obj) {
        this.f12835H = obj;
    }

    @Override // kotlin.Lazy
    public final boolean a() {
        return true;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        return this.f12835H;
    }

    public final String toString() {
        return String.valueOf(this.f12835H);
    }
}
