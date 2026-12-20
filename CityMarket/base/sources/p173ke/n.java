package p173ke;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p251pd.c;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n<K, V, T extends V> extends AbstractC2973a.AbstractC0384a<K, V, T> implements c<AbstractC2973a<K, V>, V> {
    public n(int i10) {
        super(i10);
    }

    @Override // p251pd.c
    public final Object a(Object obj, j property) {
        AbstractC2973a thisRef = (AbstractC2973a) obj;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        return thisRef.b().get(this.f31106a);
    }
}
