package Ie;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0660c {
    @NotNull
    public static final void a(@Nullable String str, @NotNull p174kotlin.reflect.c baseClass) {
        String string;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.q() + '\'';
        if (str == null) {
            string = Dc.a.j('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbM = B.l.m("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            Dc.a.q(sbM, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM.append(baseClass.q());
            sbM.append("' has to be sealed and '@Serializable'.");
            string = sbM.toString();
        }
        throw new Ee.g(string);
    }
}
