package p230o8;

import java.util.concurrent.CountDownLatch;
import p214n8.c;
import p214n8.d;

/* JADX INFO: loaded from: classes.dex */
public class g {

    public static class a<TResult> implements d<TResult>, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f33967a = new CountDownLatch(1);

        @Override // p214n8.c
        public final void onFailure(Exception exc) {
            this.f33967a.countDown();
        }

        @Override // p214n8.d
        public final void onSuccess(TResult tresult) {
            this.f33967a.countDown();
        }
    }
}
