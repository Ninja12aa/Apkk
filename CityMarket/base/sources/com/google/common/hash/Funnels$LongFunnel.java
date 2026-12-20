package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum Funnels$LongFunnel implements f<Long> {
    INSTANCE;

    @Override // com.google.common.hash.f
    public void funnel(Long l9, o oVar) {
        oVar.c(l9.longValue());
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.longFunnel()";
    }
}
