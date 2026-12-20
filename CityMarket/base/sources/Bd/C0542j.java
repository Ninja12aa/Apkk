package Bd;

import java.util.List;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: Bd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0542j implements Function0<Zd.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0541i.b f767a;

    public C0542j(AbstractC0541i.b bVar) {
        this.f767a = bVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Zd.l invoke() {
        StringBuilder sb2 = new StringBuilder("Scope for type parameter ");
        AbstractC0541i.b bVar = this.f767a;
        sb2.append(bVar.f763a.c());
        String string = sb2.toString();
        List<p174kotlin.reflect.jvm.internal.impl.types.P> upperBounds = AbstractC0541i.this.getUpperBounds();
        Zd.y.f10431c.getClass();
        return Zd.y.a.a(string, upperBounds);
    }
}
