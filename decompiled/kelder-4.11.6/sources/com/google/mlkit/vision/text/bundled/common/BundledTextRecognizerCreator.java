package com.google.mlkit.vision.text.bundled.common;

import F2.C;
import O2.b;
import P3.a;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1063f4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Z3;

@DynamiteApi
/* loaded from: classes.dex */
public class BundledTextRecognizerCreator extends Z3 {
    public BundledTextRecognizerCreator() {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1023a4
    public a newTextRecognizer(O2.a aVar) {
        throw new RemoteException("Please use newTextRecognizerWithOptions instead.");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1023a4
    public a newTextRecognizerWithOptions(O2.a aVar, C1063f4 c1063f4) {
        Context context = (Context) b.N(aVar);
        C.h(context);
        return new a(context, c1063f4.f7865S, c1063f4.f7867U, c1063f4.f7870X, c1063f4.f7871Y);
    }
}
