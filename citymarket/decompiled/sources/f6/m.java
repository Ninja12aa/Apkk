package f6;

import android.content.Context;
import com.genexus.android.qrscanner.QRScannerExternalObject;
import com.genexus.android.qrscanner.QRScannerInlineControl;
import j5.v;
import j5.w;

/* loaded from: classes.dex */
public final class m implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        aa.k.f(context, "context");
        com.genexus.android.core.externalapi.l.a(new com.genexus.android.core.externalapi.k(QRScannerExternalObject.NAME, QRScannerExternalObject.class));
        v.a(new w("Scanner", c.class));
        v.a(new w("ScannerInline", QRScannerInlineControl.class));
    }
}
