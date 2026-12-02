package u1;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1766a implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final String f13431H;

    /* renamed from: L, reason: collision with root package name */
    public final String f13432L;

    public C1766a(String str, String str2) {
        this.f13431H = str;
        this.f13432L = str2;
    }

    private final Object readResolve() {
        return new C1767b(this.f13431H, this.f13432L);
    }
}
