package com.genexus.android.core.externalobjects;

import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public final class DesignSystemAPI extends com.genexus.android.core.externalapi.h {
    public static final a Companion = new a(null);
    public static final String METHOD_CLEAR_OPTION = "ClearOption";
    public static final String METHOD_SET_OPTION = "SetOption";
    public static final String OBJECT_NAME = "GeneXus.Common.UI.DesignSystem";
    public static final String OPTION_COLOR_SCHEMA = "color-scheme";
    public static final String OPTION_COLOR_VALUE_DARK = "dark";
    public static final String OPTION_COLOR_VALUE_LIGHT = "light";
    private final h.d methodClearOption;
    private final h.d methodSetOption;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public DesignSystemAPI(x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.w
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m3methodSetOption$lambda2;
                m3methodSetOption$lambda2 = DesignSystemAPI.m3methodSetOption$lambda2(DesignSystemAPI.this, list);
                return m3methodSetOption$lambda2;
            }
        };
        this.methodSetOption = dVar;
        h.d dVar2 = new h.d() { // from class: com.genexus.android.core.externalobjects.x
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m1methodClearOption$lambda4;
                m1methodClearOption$lambda4 = DesignSystemAPI.m1methodClearOption$lambda4(DesignSystemAPI.this, list);
                return m1methodClearOption$lambda4;
            }
        };
        this.methodClearOption = dVar2;
        addMethodHandler("SetOption", 2, dVar);
        addMethodHandler(METHOD_CLEAR_OPTION, 1, dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodClearOption$lambda-4, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m1methodClearOption$lambda4(DesignSystemAPI designSystemAPI, List list) {
        aa.k.f(designSystemAPI, "this$0");
        String obj = list.get(0).toString();
        u3.g0.f34456a.getDefinition().c(obj);
        if (y3.r2.f36316e.a() && obj.equals(OPTION_COLOR_SCHEMA)) {
            designSystemAPI.getActivity().runOnUiThread(new Runnable() { // from class: com.genexus.android.core.externalobjects.a0
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.appcompat.app.h.S(-1);
                }
            });
        }
        u3.g0.f34475t.a(designSystemAPI.getActivity());
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetOption$lambda-2, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m3methodSetOption$lambda2(DesignSystemAPI designSystemAPI, List list) {
        aa.k.f(designSystemAPI, "this$0");
        int i10 = 0;
        String obj = list.get(0).toString();
        String obj2 = list.get(1).toString();
        u3.g0.f34456a.getDefinition().R(obj, obj2);
        if (y3.r2.f36316e.a() && obj.equals(OPTION_COLOR_SCHEMA)) {
            p3.l e10 = u3.g0.f34475t.e();
            if (e10 != null) {
                String l10 = e10.l();
                i10 = designSystemAPI.getActivity().getResources().getIdentifier("ApplicationTheme" + l10, "style", designSystemAPI.getActivity().getPackageName());
            }
            if (i10 != 0 && obj2.equals(OPTION_COLOR_VALUE_DARK)) {
                designSystemAPI.getActivity().runOnUiThread(new Runnable() { // from class: com.genexus.android.core.externalobjects.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.appcompat.app.h.S(2);
                    }
                });
            } else if (i10 != 0 && obj2.equals(OPTION_COLOR_VALUE_LIGHT)) {
                final aa.s sVar = new aa.s();
                sVar.f545a = 1;
                designSystemAPI.getActivity().runOnUiThread(new Runnable() { // from class: com.genexus.android.core.externalobjects.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        DesignSystemAPI.m5methodSetOption$lambda2$lambda1(aa.s.this);
                    }
                });
            }
            y4.b.d();
            return com.genexus.android.core.externalapi.m.f7136f;
        }
        if (obj.equals(OPTION_COLOR_SCHEMA)) {
            u3.g0.f34465j.d("Change color-scheme option and Enabled preferred color scheme not enabled");
        }
        u3.g0.f34475t.a(designSystemAPI.getActivity());
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetOption$lambda-2$lambda-1, reason: not valid java name */
    public static final void m5methodSetOption$lambda2$lambda1(aa.s sVar) {
        aa.k.f(sVar, "$modeToChange");
        androidx.appcompat.app.h.S(sVar.f545a);
    }
}
