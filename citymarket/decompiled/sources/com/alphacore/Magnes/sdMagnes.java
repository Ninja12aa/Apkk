package com.alphacore.Magnes;

import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import java.util.List;
import na.d;
import na.e;
import r3.b;
import x2.h1;

/* loaded from: classes.dex */
public class sdMagnes extends h {
    private static String ErrorDescription = null;
    private static final String METHOD_GETPAYPALCMID = "getPaypalClientMetaDataId";
    private static String Merch_Id = "";
    public static final String NAME = "AlphaCore.Magnes.MagnesProvider";
    private static final String TAG = "MagnesProvider";
    private static String apiKey = "";
    private static String createTokenResponse;
    private static String token;
    private final h.d mGetPayPalCMId;
    private b sdtCard;
    private static Integer Error_Code = 98;
    private static Boolean productionMode = Boolean.FALSE;

    class a implements h.d {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            h1 context = sdMagnes.this.getContext();
            d.h().i(new e.b(context).j());
            return m.i(d.h().f(context).b());
        }
    }

    public sdMagnes(x2.m mVar) {
        super(mVar);
        a aVar = new a();
        this.mGetPayPalCMId = aVar;
        addMethodHandler(METHOD_GETPAYPALCMID, 0, aVar);
    }
}
