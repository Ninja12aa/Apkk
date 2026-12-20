package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum Funnels$IntegerFunnel implements f<Integer> {
    INSTANCE;

    @Override // com.google.common.hash.f
    public void funnel(Integer num, o oVar) {
        oVar.b(num.intValue());
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.integerFunnel()";
    }
}
