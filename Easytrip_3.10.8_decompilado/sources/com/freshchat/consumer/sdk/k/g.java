package com.freshchat.consumer.sdk.k;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyButtonFragment;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyDropDownFragment;
import com.freshchat.consumer.sdk.beans.fragment.SectionKey;
import com.freshchat.consumer.sdk.j.as;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class g extends a {
    private QuickReplyDropDownFragment nx;

    public g(Context context) {
        super(context);
    }

    private void hd() {
        if (this.nx == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<MessageFragment> fragmentsForSection = this.nx.getFragmentsForSection(SectionKey.DROP_DOWN_OPTIONS);
        if (com.freshchat.consumer.sdk.j.k.isEmpty(fragmentsForSection)) {
            return;
        }
        for (MessageFragment messageFragment : fragmentsForSection) {
            if (messageFragment instanceof QuickReplyButtonFragment) {
                QuickReplyButtonFragment quickReplyButtonFragment = (QuickReplyButtonFragment) messageFragment;
                String label = quickReplyButtonFragment.getLabel();
                String customReplyText = quickReplyButtonFragment.getCustomReplyText();
                if (as.a(label) || as.a(customReplyText)) {
                    arrayList.add(quickReplyButtonFragment);
                }
            }
        }
        this.nx.replaceSection(SectionKey.DROP_DOWN_OPTIONS, arrayList);
    }

    public void a(QuickReplyDropDownFragment quickReplyDropDownFragment) {
        this.nx = quickReplyDropDownFragment;
        hd();
    }

    public List<MessageFragment> he() {
        QuickReplyDropDownFragment quickReplyDropDownFragment = this.nx;
        if (quickReplyDropDownFragment == null) {
            return null;
        }
        return quickReplyDropDownFragment.getFragmentsForSection(SectionKey.DROP_DOWN_OPTIONS);
    }

    public int hf() {
        QuickReplyDropDownFragment quickReplyDropDownFragment = this.nx;
        if (quickReplyDropDownFragment == null) {
            return 0;
        }
        return com.freshchat.consumer.sdk.j.k.b(quickReplyDropDownFragment.getFragmentsForSection(SectionKey.DROP_DOWN_OPTIONS));
    }
}
