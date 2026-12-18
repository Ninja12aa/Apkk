package com.dynatrace.agent.view;

/* compiled from: ViewContextManager.kt */
/* loaded from: classes.dex */
public interface ViewContextManagerApi {
    void clearContext();

    ViewContext currentViewContext();

    void storeContext(String str, String str2);

    /* compiled from: ViewContextManager.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void storeContext$default(ViewContextManagerApi viewContextManagerApi, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeContext");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            viewContextManagerApi.storeContext(str, str2);
        }
    }
}
