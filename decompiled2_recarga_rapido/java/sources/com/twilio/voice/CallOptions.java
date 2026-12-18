package com.twilio.voice;

import com.twilio.voice.Call;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class CallOptions {
    AudioOptions audioOptions;
    List<LocalAudioTrack> audioTracks;
    Call.CallMessageListener callMessageListener;
    boolean enableDscp;
    boolean enableIceGatheringOnAnyAddressPorts;
    IceOptions iceOptions;
    PlatformInfo platformInfo;
    List<AudioCodec> preferredAudioCodecs;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkAudioCodecs(List<AudioCodec> list) {
        for (AudioCodec audioCodec : list) {
            Preconditions.checkNotNull(audioCodec);
            Preconditions.checkArgument(Constants.SUPPORTED_CODECS.contains(audioCodec.getClass()), String.format("Unsupported audio codec %s", audioCodec.getName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<LocalAudioTrack> getAudioTracks() {
        return this.audioTracks;
    }

    public IceOptions getIceOptions() {
        return this.iceOptions;
    }

    public List<AudioCodec> getPreferredAudioCodecs() {
        return this.preferredAudioCodecs;
    }

    public boolean isDscpEnabled() {
        return this.enableDscp;
    }

    public boolean isIceGatheringOnAnyAddressPortsEnabled() {
        return this.enableIceGatheringOnAnyAddressPorts;
    }

    public Call.CallMessageListener getCallMessageListener() {
        return this.callMessageListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkAudioTracksReleased(List<LocalAudioTrack> list) {
        if (list != null) {
            Iterator<LocalAudioTrack> it = list.iterator();
            while (it.hasNext()) {
                Preconditions.checkState(!it.next().isReleased(), "LocalAudioTrack cannot be released");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocalAudioTrack[] getLocalAudioTracksArray() {
        LocalAudioTrack[] localAudioTrackArr = new LocalAudioTrack[0];
        if (this.audioTracks.isEmpty()) {
            return localAudioTrackArr;
        }
        return (LocalAudioTrack[]) this.audioTracks.toArray(new LocalAudioTrack[this.audioTracks.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioCodec[] getAudioCodecsArray() {
        AudioCodec[] audioCodecArr = new AudioCodec[0];
        List<AudioCodec> list = this.preferredAudioCodecs;
        if (list == null || list.isEmpty()) {
            return audioCodecArr;
        }
        return (AudioCodec[]) this.preferredAudioCodecs.toArray(new AudioCodec[this.preferredAudioCodecs.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioOptions getAudioOptions() {
        return this.audioOptions;
    }

    /* loaded from: classes3.dex */
    public static abstract class Builder {
        AudioOptions audioOptions;
        List<LocalAudioTrack> audioTracks;
        IceOptions iceOptions;
        List<AudioCodec> preferredAudioCodecs;
        boolean enableDscp = true;
        boolean enableIceGatheringOnAnyAddressPorts = false;
        Call.EventListener eventListener = null;
        Call.CallMessageListener callMessageListener = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder audioTracks(List<LocalAudioTrack> list) {
            Preconditions.checkNotNull(list, "audioTracks must not be null");
            this.audioTracks = new ArrayList(list);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder iceOptions(IceOptions iceOptions) {
            Preconditions.checkNotNull(iceOptions, "iceOptions must not be null");
            this.iceOptions = iceOptions;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder enableDscp(boolean z) {
            this.enableDscp = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder enableIceGatheringOnAnyAddressPorts(boolean z) {
            this.enableIceGatheringOnAnyAddressPorts = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder preferAudioCodecs(List<AudioCodec> list) {
            Preconditions.checkNotNull(list, "preferredAudioCodecs must not be null");
            this.preferredAudioCodecs = new ArrayList(list);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder callMessageListener(Call.CallMessageListener callMessageListener) {
            this.callMessageListener = callMessageListener;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder audioOptions(AudioOptions audioOptions) {
            Preconditions.checkNotNull(audioOptions, "audioOptions must not be null.");
            this.audioOptions = audioOptions;
            return this;
        }
    }
}
