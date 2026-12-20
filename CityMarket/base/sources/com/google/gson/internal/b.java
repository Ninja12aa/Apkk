package com.google.gson.internal;

import android.content.Context;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ObjectConstructor, Ic.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22450b;

    public /* synthetic */ b(String str, int i10) {
        this.f22449a = i10;
        this.f22450b = str;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$get$3(this.f22450b);
    }

    @Override // Ic.a
    public void run() {
        String searchTerm = this.f22450b;
        switch (this.f22449a) {
            case 1:
                p282rc.b bVar = p282rc.b.f35679a;
                Intrinsics.checkNotNullParameter(searchTerm, "$searchTerm");
                Context context = p282rc.b.f35683e;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                p282rc.a.f35674a.getClass();
                Ac.a.b(context, p282rc.a.f35675b, new Pair(p282rc.a.f35677d, searchTerm));
                return;
            default:
                p282rc.b bVar2 = p282rc.b.f35679a;
                Intrinsics.checkNotNullParameter(searchTerm, "$searchTerm");
                Context context2 = p282rc.b.f35683e;
                if (context2 == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                p282rc.a.f35674a.getClass();
                Ac.a.b(context2, p282rc.a.f35675b, new Pair(p282rc.a.f35677d, searchTerm));
                return;
        }
    }
}
