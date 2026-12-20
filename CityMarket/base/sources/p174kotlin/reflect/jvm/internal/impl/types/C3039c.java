package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p125he.e;
import p125he.f;
import p125he.j;
import p125he.l;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3039c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3039c f32750a = new C3039c();

    private C3039c() {
    }

    public static boolean a(@NotNull TypeCheckerState typeCheckerState, @NotNull f type, @NotNull TypeCheckerState.b supertypesPolicy) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        l lVar = typeCheckerState.f32722c;
        if ((lVar.o0(type) && !lVar.B(type)) || lVar.P(type)) {
            return true;
        }
        typeCheckerState.c();
        ArrayDeque<f> arrayDeque = typeCheckerState.f32726g;
        Intrinsics.c(arrayDeque);
        p220ne.l lVar2 = typeCheckerState.f32727h;
        Intrinsics.c(lVar2);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            f fVarPop = arrayDeque.pop();
            Intrinsics.c(fVarPop);
            if (lVar2.add(fVarPop)) {
                TypeCheckerState.b bVar = lVar.B(fVarPop) ? TypeCheckerState.b.c.f32730a : supertypesPolicy;
                if (Intrinsics.a(bVar, TypeCheckerState.b.c.f32730a)) {
                    bVar = null;
                }
                if (bVar == null) {
                    continue;
                } else {
                    l lVar3 = typeCheckerState.f32722c;
                    Iterator<e> it = lVar3.v(lVar3.d(fVarPop)).iterator();
                    while (it.hasNext()) {
                        f fVarA = bVar.a(typeCheckerState, it.next());
                        if ((lVar.o0(fVarA) && !lVar.B(fVarA)) || lVar.P(fVarA)) {
                            typeCheckerState.a();
                            return true;
                        }
                        arrayDeque.add(fVarA);
                    }
                }
            }
        }
        typeCheckerState.a();
        return false;
    }

    public static boolean b(TypeCheckerState typeCheckerState, f fVar, j jVar) {
        l lVar = typeCheckerState.f32722c;
        if (lVar.i0(fVar)) {
            return true;
        }
        if (lVar.B(fVar)) {
            return false;
        }
        if (typeCheckerState.f32721b && lVar.j0(fVar)) {
            return true;
        }
        return lVar.m0(lVar.d(fVar), jVar);
    }
}
