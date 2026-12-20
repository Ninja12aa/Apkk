package com.genexus.android.core.externalobjects;

import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public class GAMApplicationAPI extends com.genexus.android.core.externalapi.h {
    public static final String OBJECT_NAME = "GeneXusSecurity.GAMApplication";
    private h.f mMethodGetClientID;

    class a implements h.f {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.f
        public Object invoke(List list) {
            return o5.a.a();
        }
    }

    public GAMApplicationAPI(x2.m mVar) {
        super(mVar);
        a aVar = new a();
        this.mMethodGetClientID = aVar;
        addSimpleMethodHandler("GetClientId", 0, aVar);
    }
}
