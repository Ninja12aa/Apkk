package com.freshchat.consumer.sdk.g;

import android.content.Context;
import androidx.loader.content.AsyncTaskLoader;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class c<T> extends AsyncTaskLoader<List<T>> {
    private List<T> eQ;

    public c(Context context) {
        super(context);
    }

    protected abstract List<T> dd();

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: de, reason: merged with bridge method [inline-methods] */
    public List<T> loadInBackground() {
        return dd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
        onStopLoading();
        List<T> list = this.eQ;
        if (list != null && list.size() > 0) {
            this.eQ.clear();
        }
        this.eQ = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        List<T> list = this.eQ;
        if (list != null) {
            deliverResult(list);
        }
        if (takeContentChanged() || this.eQ == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        cancelLoad();
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void deliverResult(List<T> list) {
        if (isReset()) {
            if (list != null) {
                list.clear();
                return;
            }
            return;
        }
        List<T> list2 = this.eQ;
        this.eQ = list;
        if (isStarted()) {
            super.deliverResult(list);
        }
        if (list2 == null || list2 == list || list2.size() <= 0) {
            return;
        }
        list2.clear();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onCanceled(List<T> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        list.clear();
    }
}
