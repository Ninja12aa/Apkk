package com.genexus.android.core.externalobjects;

import android.app.Activity;
import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public class NavigationAPI extends com.genexus.android.core.externalapi.h {
    private static final h.d DUMMY_METHOD = new e();
    private static final String METHOD_COLLAPSE_TARGET = "CollapseTarget";
    private static final String METHOD_EXPAND_TARGET = "ExpandTarget";
    private static final String METHOD_HIDE_TARGET = "HideTarget";
    private static final String METHOD_SHOW_TARGET = "ShowTarget";
    public static final String OBJECT_NAME = "GeneXus.Common.UI.Navigation";

    class a implements h.d {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            NavigationAPI.showTarget(NavigationAPI.this.getActivity(), String.valueOf(list.get(0)));
            return com.genexus.android.core.externalapi.m.f7136f;
        }
    }

    class b implements h.d {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            NavigationAPI.hideTarget(NavigationAPI.this.getActivity(), String.valueOf(list.get(0)));
            return com.genexus.android.core.externalapi.m.f7136f;
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f7189a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7190b;

        c(Activity activity, String str) {
            this.f7189a = activity;
            this.f7190b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.g gVar = (e5.g) n5.d.a(e5.g.class, this.f7189a);
            if (gVar != null) {
                gVar.s().b(this.f7190b);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f7191a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7192b;

        d(Activity activity, String str) {
            this.f7191a = activity;
            this.f7192b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.g gVar = (e5.g) n5.d.a(e5.g.class, this.f7191a);
            if (gVar != null) {
                gVar.s().n(this.f7192b);
            }
        }
    }

    class e implements h.d {
        e() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            return com.genexus.android.core.externalapi.m.f7136f;
        }
    }

    public NavigationAPI(x2.m mVar) {
        super(mVar);
        addMethodHandler(METHOD_SHOW_TARGET, 1, new a());
        addMethodHandler(METHOD_HIDE_TARGET, 1, new b());
        h.d dVar = DUMMY_METHOD;
        addMethodHandler(METHOD_EXPAND_TARGET, 1, dVar);
        addMethodHandler(METHOD_COLLAPSE_TARGET, 1, dVar);
    }

    public static void hideTarget(Activity activity, String str) {
        u3.g0.f34458c.g(new d(activity, str));
    }

    public static void showTarget(Activity activity, String str) {
        u3.g0.f34458c.g(new c(activity, str));
    }
}
