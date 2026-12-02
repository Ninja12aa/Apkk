package com.freshchat.consumer.sdk.activity;

import com.freshchat.consumer.sdk.beans.Category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class j implements Runnable {
    final /* synthetic */ CategoryListActivity al;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(CategoryListActivity categoryListActivity) {
        this.al = categoryListActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList e;
        CategoryListActivity categoryListActivity = this.al;
        e = categoryListActivity.e((List<Category>) categoryListActivity.ah);
        com.freshchat.consumer.sdk.j.be.eC().gF().execute(new k(this, e));
    }
}
