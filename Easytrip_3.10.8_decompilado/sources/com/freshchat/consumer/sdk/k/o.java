package com.freshchat.consumer.sdk.k;

import android.content.Context;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.service.Status;

/* loaded from: classes3.dex */
public abstract class o extends n {
    private int rs;

    public o(Context context) {
        super(context);
    }

    public Status B(boolean z) {
        return z ? jl() : jd();
    }

    protected abstract void aa(int i);

    public boolean b(Status status) {
        if (jk() || this.rs == 0) {
            return true;
        }
        return status == Status.SUCCESS && this.rs == 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Status c(Status status) {
        if (this.rr == status) {
            return null;
        }
        this.rr = status;
        return this.rr;
    }

    @Override // com.freshchat.consumer.sdk.k.n
    public Status jd() {
        Status status;
        if (al.aS(getContext())) {
            aa(this.rs + 1);
            status = this.rs == 0 ? Status.INIT_LOADING : Status.LOADING_MORE;
        } else {
            status = Status.NO_INTERNET;
        }
        return c(status);
    }

    public abstract boolean jk();

    protected Status jl() {
        if (this.rr != Status.SUCCESS) {
            return this.rr;
        }
        ai.i("BasePagingViewModel", " Load more data called in View model ");
        return jd();
    }

    public Status jm() {
        if (al.aS(getContext()) && this.rr == Status.NO_INTERNET) {
            return jd();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void jn() {
        this.rs++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void jo() {
        this.rs = 0;
    }
}
