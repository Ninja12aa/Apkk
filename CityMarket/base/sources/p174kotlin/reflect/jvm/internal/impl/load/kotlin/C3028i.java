package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p409zd.c;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3028i implements x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x.a f31777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.a f31778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.a f31779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f31780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList<c> f31781e;

    public C3028i(x.a aVar, j.a aVar2, f fVar, ArrayList<c> arrayList) {
        this.f31778b = aVar;
        this.f31779c = aVar2;
        this.f31780d = fVar;
        this.f31781e = arrayList;
        this.f31777a = aVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final void a() {
        this.f31778b.a();
        this.f31779c.h(this.f31780d, new C3031a((c) CollectionsKt.Z(this.f31781e)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final void b(f fVar, p174kotlin.reflect.jvm.internal.impl.resolve.constants.f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f31777a.b(fVar, value);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final void c(f fVar, Object obj) {
        this.f31777a.c(fVar, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final x.a d(b classId, f fVar) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return this.f31777a.d(classId, fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final void e(f fVar, b enumClassId, f enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f31777a.e(fVar, enumClassId, enumEntryName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
    public final x.b f(f fVar) {
        return this.f31777a.f(fVar);
    }
}
