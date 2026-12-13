package r2;

import java.io.Serializable;

/* renamed from: r2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1190d implements Serializable {
    private static final long serialVersionUID = 20160803001L;

    /* renamed from: a, reason: collision with root package name */
    public final String f15675a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15676b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15677c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15678d;

    public C1190d(String str, String str2, boolean z8, boolean z9) {
        this.f15675a = str;
        this.f15676b = str2;
        this.f15677c = z8;
        this.f15678d = z9;
    }

    private final Object readResolve() {
        return new C1191e(this.f15675a, this.f15676b, this.f15677c, this.f15678d);
    }
}
