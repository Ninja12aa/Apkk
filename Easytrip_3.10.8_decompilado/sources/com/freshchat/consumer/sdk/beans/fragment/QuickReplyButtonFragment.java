package com.freshchat.consumer.sdk.beans.fragment;

/* loaded from: classes3.dex */
public class QuickReplyButtonFragment extends MessageFragment {
    private String customReplyText;
    private String label;
    private String payload;

    public QuickReplyButtonFragment() {
        super(FragmentType.QUICK_REPLY_BUTTON.asInt());
    }

    public String getCustomReplyText() {
        return this.customReplyText;
    }

    public String getLabel() {
        return this.label;
    }

    public String getPayload() {
        return this.payload;
    }

    public void setCustomReplyText(String str) {
        this.customReplyText = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    @Override // com.freshchat.consumer.sdk.beans.fragment.MessageFragment
    public String toString() {
        return "QuickReplyButtonFragment{messageFragment='" + super.toString() + "', label='" + this.label + "', customReplyText='" + this.customReplyText + "', payload='" + this.payload + "'}";
    }
}
