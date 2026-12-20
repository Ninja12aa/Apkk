package ld;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class u implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final int f30692a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f30693b;

    protected u(int i10, byte[] bArr) {
        this.f30692a = i10;
        this.f30693b = bArr;
    }

    public int a() {
        return this.f30692a;
    }

    public byte[] b() {
        return a0.c(this.f30693b);
    }
}
