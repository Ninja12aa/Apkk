package com.freshchat.consumer.sdk.beans.fragment;

/* loaded from: classes3.dex */
public class AudioFragment extends MessageFragment {
    private int duration;

    public AudioFragment() {
        super(FragmentType.AUDIO.asInt());
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    @Override // com.freshchat.consumer.sdk.beans.fragment.MessageFragment
    public String toString() {
        return "AudioFragment{duration=" + this.duration + "} " + super.toString();
    }
}
