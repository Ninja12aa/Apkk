package com.freshchat.consumer.sdk.c;

import android.content.Context;
import android.database.Cursor;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Tag;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class d extends b {
    private final Context context;

    public d(Context context) {
        super(context);
        this.context = context;
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        return null;
    }

    public void bW() {
        try {
            try {
                cs().beginTransaction();
                c cVar = new c(this.context);
                List<Channel> gn = cVar.gn();
                super.v(false);
                cVar.a(gn, (List<Tag>) null);
                cs().setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            cs().endTransaction();
            com.freshchat.consumer.sdk.b.a.g(this.context);
        } catch (Throwable th) {
            cs().endTransaction();
            throw th;
        }
    }

    public void cx() {
        super.ct();
    }

    public void iR() {
        try {
            super.iQ();
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }
}
