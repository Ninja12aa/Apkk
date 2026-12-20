package Wd;

import java.util.Collection;
import p174kotlin.collections.EmptyList;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class c implements ne.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9180a;

    public c(boolean z10) {
        this.f9180a = z10;
    }

    @Override // ne.b.c
    public final Iterable a(Object obj) {
        Collection<? extends CallableMemberDescriptor> collectionQ;
        CallableMemberDescriptor callableMemberDescriptorG0 = (CallableMemberDescriptor) obj;
        int i10 = e.f9182a;
        if (this.f9180a) {
            callableMemberDescriptorG0 = callableMemberDescriptorG0 != null ? callableMemberDescriptorG0.G0() : null;
        }
        return (callableMemberDescriptorG0 == null || (collectionQ = callableMemberDescriptorG0.q()) == null) ? EmptyList.f31207a : collectionQ;
    }
}
