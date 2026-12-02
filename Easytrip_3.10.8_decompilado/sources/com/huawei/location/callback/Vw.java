package com.huawei.location.callback;

import com.huawei.location.base.activity.callback.ATCallback;

/* loaded from: classes5.dex */
public class Vw<ATCallBackInfo> extends FB {
    private static volatile Vw FB;
    private static final byte[] Vw = new byte[0];

    /* loaded from: classes5.dex */
    public static class yn extends LW {
        private ATCallback FB;

        public ATCallback FB() {
            return this.FB;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if ((obj instanceof yn) && this.FB.equals(((yn) obj).FB)) {
                return true;
            }
            return super.equals(obj);
        }

        public int hashCode() {
            return super.hashCode();
        }

        public void yn(ATCallback aTCallback) {
            this.FB = aTCallback;
        }
    }

    private Vw() {
    }

    public static Vw Vw() {
        if (FB == null) {
            synchronized (Vw) {
                if (FB == null) {
                    FB = new Vw();
                }
            }
        }
        return FB;
    }

    @Override // com.huawei.location.callback.FB
    public String yn() {
        return "ATCallBackManager";
    }
}
