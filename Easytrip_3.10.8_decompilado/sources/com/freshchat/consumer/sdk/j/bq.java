package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Category;
import com.freshchat.consumer.sdk.j.bg;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bq implements bg.b {
    final /* synthetic */ Context iI;
    final /* synthetic */ String lM;
    final /* synthetic */ String lP;
    final /* synthetic */ String[] lS;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bq(String str, Context context, String str2, String[] strArr) {
        this.lM = str;
        this.iI = context;
        this.lP = str2;
        this.lS = strArr;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        Category A;
        Event gz;
        a = bg.a(Event.EventName.FCEventFAQListOpen);
        a2 = a.a(Event.Property.FCPropertyFAQCategoryName, this.lM);
        A = bg.A(this.iI, this.lP);
        if (A != null) {
            a2.a(Event.Property.FCPropertyFAQCategoryID, A.getCategoryAlias());
        }
        if (as.f(this.lS)) {
            a2.a(Event.Property.FCPropertyInputTags, Arrays.toString(this.lS));
        }
        gz = a2.gz();
        return gz;
    }
}
