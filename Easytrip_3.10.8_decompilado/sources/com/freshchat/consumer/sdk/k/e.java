package com.freshchat.consumer.sdk.k;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyButtonFragment;
import com.freshchat.consumer.sdk.j.as;

/* loaded from: classes3.dex */
public class e extends com.freshchat.consumer.sdk.k.a {
    private QuickReplyButtonFragment ns;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public enum a {
        OPTION,
        MESSAGE
    }

    public e(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
    
        if (com.freshchat.consumer.sdk.j.as.a(r2) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
    
        if (com.freshchat.consumer.sdk.j.as.a(r0) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(a aVar) {
        QuickReplyButtonFragment quickReplyButtonFragment = this.ns;
        if (quickReplyButtonFragment == null) {
            return "";
        }
        String customReplyText = quickReplyButtonFragment.getCustomReplyText();
        String label = this.ns.getLabel();
        int i = f.nt[aVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                customReplyText = "";
            }
        }
        return (as.isEmpty(customReplyText) ? "" : customReplyText).trim();
    }

    public void b(QuickReplyButtonFragment quickReplyButtonFragment) {
        this.ns = quickReplyButtonFragment;
    }

    public String hb() {
        return a(a.MESSAGE);
    }

    public String jL() {
        return a(a.OPTION);
    }
}
