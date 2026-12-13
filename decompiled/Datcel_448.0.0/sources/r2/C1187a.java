package r2;

import java.io.Serializable;

/* renamed from: r2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1187a implements Serializable {
    private static final long serialVersionUID = -2488473066578201069L;

    /* renamed from: a, reason: collision with root package name */
    public final String f15668a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15669b;

    public C1187a(String str, String str2) {
        this.f15668a = str;
        this.f15669b = str2;
    }

    private final Object readResolve() {
        return new C1188b(this.f15668a, this.f15669b);
    }
}
