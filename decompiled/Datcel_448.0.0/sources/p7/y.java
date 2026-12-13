package p7;

import c0.C0510s;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class y extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15096a;

    /* renamed from: b, reason: collision with root package name */
    public int f15097b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0510s f15098c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C0510s c0510s, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f15098c = c0510s;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15096a = obj;
        this.f15097b |= Integer.MIN_VALUE;
        return this.f15098c.a(null, this);
    }
}
