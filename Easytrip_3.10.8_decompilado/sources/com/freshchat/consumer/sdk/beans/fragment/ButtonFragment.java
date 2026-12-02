package com.freshchat.consumer.sdk.beans.fragment;

/* loaded from: classes3.dex */
public class ButtonFragment extends MessageFragment {
    private String androidUri;
    private String iosUri;
    private String label;

    public ButtonFragment() {
        super(FragmentType.BUTTON.asInt());
    }

    public String getAndroidUri() {
        return this.androidUri;
    }

    public String getIosUri() {
        return this.iosUri;
    }

    public String getLabel() {
        return this.label;
    }

    public void setAndroidUri(String str) {
        this.androidUri = str;
    }

    public void setIosUri(String str) {
        this.iosUri = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    @Override // com.freshchat.consumer.sdk.beans.fragment.MessageFragment
    public String toString() {
        return "ButtonFragment{label='" + this.label + "', androidUri='" + this.androidUri + "', iosUri='" + this.iosUri + "'} " + super.toString();
    }
}
