package Bd;

import java.util.Collection;
import java.util.Iterator;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: renamed from: Bd.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0553v implements Function0<Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypeSubstitutor f796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0555x f797b;

    public C0553v(AbstractC0555x abstractC0555x, TypeSubstitutor typeSubstitutor) {
        this.f797b = abstractC0555x;
        this.f796a = typeSubstitutor;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.e> invoke() {
        p220ne.k kVar = new p220ne.k();
        Iterator<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> it = this.f797b.q().iterator();
        while (it.hasNext()) {
            kVar.add(it.next().b(this.f796a));
        }
        return kVar;
    }
}
