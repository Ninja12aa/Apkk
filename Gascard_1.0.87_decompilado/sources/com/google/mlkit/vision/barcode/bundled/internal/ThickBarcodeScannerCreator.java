package com.google.mlkit.vision.barcode.bundled.internal;

import F2.a;
import F2.b;
import android.content.Context;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractBinderC0871z;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0861u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0867x;
import r4.BinderC1636a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ThickBarcodeScannerCreator extends AbstractBinderC0871z {
    public ThickBarcodeScannerCreator() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.A
    public InterfaceC0867x newBarcodeScanner(a aVar, C0861u c0861u) {
        return new BinderC1636a((Context) b.s(aVar), c0861u);
    }
}
