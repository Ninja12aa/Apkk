package Zd;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes3.dex */
public class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeSubstitutor f10422a;

    public s(TypeSubstitutor typeSubstitutor) {
        this.f10422a = typeSubstitutor;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f10422a.g().c();
    }
}
