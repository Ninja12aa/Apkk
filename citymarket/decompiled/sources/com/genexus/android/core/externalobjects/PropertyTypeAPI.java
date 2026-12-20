package com.genexus.android.core.externalobjects;

import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public final class PropertyTypeAPI extends com.genexus.android.core.externalapi.h {
    public static final a Companion = new a(null);
    public static final String METHOD_SET_EMPTY = "SetEmpty";
    public static final String PROPERTY_KEY = "Key";
    public static final String PROPERTY_VALUE = "Value";
    public static final String TYPE_NAME = "Property";
    private final h.d getKey;
    private final h.d getValue;
    private String key;
    private final h.d setEmpty;
    private final h.d setKey;
    private final h.d setValue;
    private Object value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public PropertyTypeAPI(x2.m mVar) {
        super(mVar);
        this.key = "";
        this.value = "";
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.a5
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m76getKey$lambda0;
                m76getKey$lambda0 = PropertyTypeAPI.m76getKey$lambda0(PropertyTypeAPI.this, list);
                return m76getKey$lambda0;
            }
        };
        this.getKey = dVar;
        h.d dVar2 = new h.d() { // from class: com.genexus.android.core.externalobjects.b5
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m79setKey$lambda1;
                m79setKey$lambda1 = PropertyTypeAPI.m79setKey$lambda1(PropertyTypeAPI.this, list);
                return m79setKey$lambda1;
            }
        };
        this.setKey = dVar2;
        h.d dVar3 = new h.d() { // from class: com.genexus.android.core.externalobjects.c5
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m77getValue$lambda2;
                m77getValue$lambda2 = PropertyTypeAPI.m77getValue$lambda2(PropertyTypeAPI.this, list);
                return m77getValue$lambda2;
            }
        };
        this.getValue = dVar3;
        h.d dVar4 = new h.d() { // from class: com.genexus.android.core.externalobjects.d5
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m80setValue$lambda3;
                m80setValue$lambda3 = PropertyTypeAPI.m80setValue$lambda3(PropertyTypeAPI.this, list);
                return m80setValue$lambda3;
            }
        };
        this.setValue = dVar4;
        h.d dVar5 = new h.d() { // from class: com.genexus.android.core.externalobjects.e5
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m78setEmpty$lambda4;
                m78setEmpty$lambda4 = PropertyTypeAPI.m78setEmpty$lambda4(PropertyTypeAPI.this, list);
                return m78setEmpty$lambda4;
            }
        };
        this.setEmpty = dVar5;
        addPropertyHandler(PROPERTY_KEY, dVar, dVar2);
        addPropertyHandler(PROPERTY_VALUE, dVar3, dVar4);
        addMethodHandler("SetEmpty", 0, dVar5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getKey$lambda-0, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m76getKey$lambda0(PropertyTypeAPI propertyTypeAPI, List list) {
        aa.k.f(propertyTypeAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(propertyTypeAPI.key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getValue$lambda-2, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m77getValue$lambda2(PropertyTypeAPI propertyTypeAPI, List list) {
        aa.k.f(propertyTypeAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(propertyTypeAPI.value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setEmpty$lambda-4, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m78setEmpty$lambda4(PropertyTypeAPI propertyTypeAPI, List list) {
        aa.k.f(propertyTypeAPI, "this$0");
        propertyTypeAPI.key = "";
        propertyTypeAPI.value = "";
        return com.genexus.android.core.externalapi.m.f7135e.i(propertyTypeAPI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setKey$lambda-1, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m79setKey$lambda1(PropertyTypeAPI propertyTypeAPI, List list) {
        aa.k.f(propertyTypeAPI, "this$0");
        Object obj = list.get(0);
        aa.k.d(obj, "null cannot be cast to non-null type kotlin.String");
        propertyTypeAPI.key = (String) obj;
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setValue$lambda-3, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m80setValue$lambda3(PropertyTypeAPI propertyTypeAPI, List list) {
        aa.k.f(propertyTypeAPI, "this$0");
        Object obj = list.get(0);
        aa.k.e(obj, "it[0]");
        propertyTypeAPI.value = obj;
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final void setKey(String str) {
        aa.k.f(str, "<set-?>");
        this.key = str;
    }

    public final void setValue(Object obj) {
        aa.k.f(obj, "<set-?>");
        this.value = obj;
    }
}
