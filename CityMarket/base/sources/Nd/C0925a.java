package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Nd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0925a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0928d f5171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0928d.a f5172b;

    public C0925a(AbstractC0928d abstractC0928d, AbstractC0928d.a aVar) {
        this.f5171a = abstractC0928d;
        this.f5172b = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return Boolean.valueOf(this.f5171a.b(extractNullability, this.f5172b.f5180a));
    }
}
