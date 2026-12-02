package com.huawei.location.callback;

import com.huawei.location.base.activity.callback.ARCallback;

/* loaded from: classes5.dex */
public class yn<ARCallBackInfo> extends FB {
    private static volatile yn FB;
    private static final byte[] Vw = new byte[0];

    /* renamed from: com.huawei.location.callback.yn$yn, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0105yn extends LW {
        private ARCallback FB;

        public ARCallback FB() {
            return this.FB;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if ((obj instanceof C0105yn) && this.FB.equals(((C0105yn) obj).FB)) {
                return true;
            }
            return super.equals(obj);
        }

        public int hashCode() {
            return super.hashCode();
        }

        public void yn(ARCallback aRCallback) {
            this.FB = aRCallback;
        }
    }

    private yn() {
    }

    public static yn Vw() {
        if (FB == null) {
            synchronized (Vw) {
                if (FB == null) {
                    FB = new yn();
                }
            }
        }
        return FB;
    }

    @Override // com.huawei.location.callback.FB
    public String yn() {
        return "ARCallbackManager";
    }
}
