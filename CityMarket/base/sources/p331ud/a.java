package p331ud;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.b;
import p174kotlin.reflect.g;
import p174kotlin.reflect.h;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.AbstractC3099z;
import p174kotlin.reflect.jvm.internal.f1;

/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final boolean a(@NotNull b<?> bVar) {
        p174kotlin.reflect.jvm.internal.calls.a<?> aVarT;
        p174kotlin.reflect.jvm.internal.calls.a<?> aVarV;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (bVar instanceof h) {
            j jVar = (j) bVar;
            Field fieldA = c.a(jVar);
            if (!(fieldA != null ? fieldA.isAccessible() : true)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(jVar, "<this>");
            Method methodB = c.b(jVar.c());
            if (!(methodB != null ? methodB.isAccessible() : true)) {
                return false;
            }
            h hVar = (h) bVar;
            Intrinsics.checkNotNullParameter(hVar, "<this>");
            Method methodB2 = c.b(hVar.g());
            if (!(methodB2 != null ? methodB2.isAccessible() : true)) {
                return false;
            }
        } else if (bVar instanceof j) {
            j jVar2 = (j) bVar;
            Field fieldA2 = c.a(jVar2);
            if (!(fieldA2 != null ? fieldA2.isAccessible() : true)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(jVar2, "<this>");
            Method methodB3 = c.b(jVar2.c());
            if (!(methodB3 != null ? methodB3.isAccessible() : true)) {
                return false;
            }
        } else if (bVar instanceof j.b) {
            Field fieldA3 = c.a(((j.b) bVar).o());
            if (!(fieldA3 != null ? fieldA3.isAccessible() : true)) {
                return false;
            }
            Method methodB4 = c.b((g) bVar);
            if (!(methodB4 != null ? methodB4.isAccessible() : true)) {
                return false;
            }
        } else if (bVar instanceof h.a) {
            Field fieldA4 = c.a(((h.a) bVar).o());
            if (!(fieldA4 != null ? fieldA4.isAccessible() : true)) {
                return false;
            }
            Method methodB5 = c.b((g) bVar);
            if (!(methodB5 != null ? methodB5.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(bVar instanceof g)) {
                throw new UnsupportedOperationException("Unknown callable: " + bVar + " (" + bVar.getClass() + ')');
            }
            g gVar = (g) bVar;
            Method methodB6 = c.b(gVar);
            if (!(methodB6 != null ? methodB6.isAccessible() : true)) {
                return false;
            }
            AbstractC3099z abstractC3099zA = f1.a(bVar);
            Object objB = (abstractC3099zA == null || (aVarV = abstractC3099zA.v()) == null) ? null : aVarV.b();
            AccessibleObject accessibleObject = objB instanceof AccessibleObject ? (AccessibleObject) objB : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            AbstractC3099z abstractC3099zA2 = f1.a(gVar);
            Member memberB = (abstractC3099zA2 == null || (aVarT = abstractC3099zA2.t()) == null) ? null : aVarT.b();
            Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }
}
