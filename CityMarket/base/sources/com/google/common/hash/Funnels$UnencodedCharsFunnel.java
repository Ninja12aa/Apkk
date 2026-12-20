package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum Funnels$UnencodedCharsFunnel implements f<CharSequence> {
    INSTANCE;

    @Override // com.google.common.hash.f
    public void funnel(CharSequence charSequence, o oVar) {
        c cVar = (c) oVar;
        cVar.getClass();
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            cVar.h(charSequence.charAt(i10));
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }
}
