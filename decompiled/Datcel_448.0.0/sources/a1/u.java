package a1;

import j5.InterfaceC0863a;
import v0.C1376s;

/* loaded from: classes.dex */
public final class u implements InterfaceC0863a {

    /* renamed from: a, reason: collision with root package name */
    public long f8384a = Long.MIN_VALUE;

    public C1376s a() {
        return new C1376s(this);
    }

    @Override // j5.InterfaceC0863a
    public long c() {
        return System.currentTimeMillis() + this.f8384a;
    }
}
