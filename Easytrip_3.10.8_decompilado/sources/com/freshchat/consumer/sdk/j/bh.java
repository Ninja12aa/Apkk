package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Article;
import com.freshchat.consumer.sdk.beans.Category;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bh implements bg.b {
    final /* synthetic */ Context iI;
    final /* synthetic */ String lM;
    final /* synthetic */ String lN;
    final /* synthetic */ String lP;
    final /* synthetic */ String lQ;
    final /* synthetic */ boolean ro;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bh(String str, String str2, boolean z, Context context, String str3, String str4) {
        this.lM = str;
        this.lN = str2;
        this.ro = z;
        this.iI = context;
        this.lP = str3;
        this.lQ = str4;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        bg.a a3;
        bg.a a4;
        Category A;
        Article z;
        Event gz;
        a = bg.a(Event.EventName.FCEventFAQVote);
        a2 = a.a(Event.Property.FCPropertyFAQCategoryName, this.lM);
        a3 = a2.a(Event.Property.FCPropertyFAQTitle, this.lN);
        a4 = a3.a(Event.Property.FCPropertyIsHelpful, Boolean.valueOf(this.ro));
        A = bg.A(this.iI, this.lP);
        if (A != null) {
            a4.a(Event.Property.FCPropertyFAQCategoryID, A.getCategoryAlias());
        }
        z = bg.z(this.iI, this.lQ);
        if (z != null) {
            a4.a(Event.Property.FCPropertyFAQID, z.getArticleAlias());
        }
        gz = a4.gz();
        return gz;
    }
}
