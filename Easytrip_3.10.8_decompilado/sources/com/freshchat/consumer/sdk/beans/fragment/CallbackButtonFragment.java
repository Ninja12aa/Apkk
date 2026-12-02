package com.freshchat.consumer.sdk.beans.fragment;

/* loaded from: classes3.dex */
public class CallbackButtonFragment extends MessageFragment {
    private String label;
    private String payload;

    public CallbackButtonFragment() {
        super(FragmentType.CALLBACK_BUTTON.asInt());
    }

    public String getLabel() {
        return this.label;
    }

    public String getPayload() {
        return this.payload;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    @Override // com.freshchat.consumer.sdk.beans.fragment.MessageFragment
    public String toString() {
        return "CallbackButtonFragment{content='" + getContent() + "', contentType='" + getContentType() + "', fragmentType=" + getFragmentType() + ", label='" + this.label + "', payload='" + this.payload + "'}";
    }
}
