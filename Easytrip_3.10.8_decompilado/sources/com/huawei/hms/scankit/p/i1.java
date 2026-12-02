package com.huawei.hms.scankit.p;

import com.nimbusds.jose.shaded.ow2asm.Opcodes;

/* compiled from: DataMatrixSymbolInfo144.java */
/* loaded from: classes5.dex */
final class i1 extends d7 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i1() {
        super(false, 1558, 620, 22, 22, 36, -1, 62);
    }

    @Override // com.huawei.hms.scankit.p.d7
    public int a(int i) {
        if (i <= 8) {
            return Opcodes.IFGE;
        }
        return 155;
    }

    @Override // com.huawei.hms.scankit.p.d7
    public int d() {
        return 10;
    }
}
