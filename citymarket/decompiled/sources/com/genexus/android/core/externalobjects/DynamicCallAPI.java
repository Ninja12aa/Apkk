package com.genexus.android.core.externalobjects;

import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public final class DynamicCallAPI extends com.genexus.android.core.externalapi.h {
    public static final a Companion = new a(null);
    public static final String METHOD_SET_OPTION = "SetOption";
    public static final String OBJECT_NAME = "GeneXus.Common.DynamicCall";
    private final h.d methodSetOption;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final String a(String str) {
            aa.k.f(str, "callName");
            if (!x3.v.h(str, "sd:")) {
                return str;
            }
            String substring = str.substring(3);
            aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
            int R = ha.r.R(substring, "?", 0, false, 6, null);
            if (R < 0) {
                return substring;
            }
            String substring2 = substring.substring(0, R);
            aa.k.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring2;
        }
    }

    public DynamicCallAPI(x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.i0
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m13methodSetOption$lambda0;
                m13methodSetOption$lambda0 = DynamicCallAPI.m13methodSetOption$lambda0(list);
                return m13methodSetOption$lambda0;
            }
        };
        this.methodSetOption = dVar;
        addMethodHandler("SetOption", 3, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetOption$lambda-0, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m13methodSetOption$lambda0(List list) {
        e5.b.h(Companion.a(list.get(0).toString()), list.get(1).toString(), list.get(2).toString());
        return com.genexus.android.core.externalapi.m.f7136f;
    }
}
