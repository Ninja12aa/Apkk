package Id;

import Jd.f0;
import Md.x;
import Md.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;
import p394yd.Y;

/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f3241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f3242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.h<x, f0> f3245e;

    public m(@NotNull k c10, @NotNull InterfaceC3369g containingDeclaration, @NotNull y typeParameterOwner, int i10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        this.f3241a = c10;
        this.f3242b = containingDeclaration;
        this.f3243c = i10;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        Intrinsics.checkNotNullParameter(typeParameters, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        this.f3244d = linkedHashMap;
        this.f3245e = this.f3241a.f3236a.f3202a.i(new l(this));
    }

    @Override // Id.p
    @Nullable
    public final Y a(@NotNull x javaTypeParameter) {
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        f0 f0VarInvoke = this.f3245e.invoke(javaTypeParameter);
        return f0VarInvoke != null ? f0VarInvoke : this.f3241a.f3237b.a(javaTypeParameter);
    }
}
