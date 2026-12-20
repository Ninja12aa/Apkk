package Zd;

import java.util.ArrayList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends Td.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList<InterfaceC3369g> f10402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f10403b;

    public f(ArrayList<InterfaceC3369g> arrayList, g gVar) {
        this.f10402a = arrayList;
        this.f10403b = gVar;
    }

    @Override // Td.m
    public final void a(CallableMemberDescriptor fakeOverride) {
        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
        OverridingUtil.t(fakeOverride, null);
        this.f10402a.add(fakeOverride);
    }

    @Override // Td.l
    public final void d(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f10403b.f10405b + ": " + fromSuper + " vs " + fromCurrent).toString());
    }
}
