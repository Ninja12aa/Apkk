package com.twilio.voice;

import com.twilio.voice.AudioOptions;
import com.twilio.voice.Call;
import com.twilio.voice.CallOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class AcceptOptions extends CallOptions {
    private final Map<String, String> callInviteMessage;

    private native long nativeCreate(LocalAudioTrack[] localAudioTrackArr, IceOptions iceOptions, boolean z, boolean z2, AudioCodec[] audioCodecArr, PlatformInfo platformInfo);

    private AcceptOptions() {
        this.callInviteMessage = null;
    }

    private AcceptOptions(Builder builder) {
        List<LocalAudioTrack> arrayList;
        Map<String, String> map;
        AudioOptions audioOptions;
        if (builder.audioTracks != null) {
            arrayList = builder.audioTracks;
        } else {
            arrayList = new ArrayList<>();
        }
        this.audioTracks = arrayList;
        this.iceOptions = builder.iceOptions;
        this.enableDscp = builder.enableDscp;
        this.enableIceGatheringOnAnyAddressPorts = builder.enableIceGatheringOnAnyAddressPorts;
        this.preferredAudioCodecs = builder.preferredAudioCodecs;
        if (builder.callInvite == null) {
            map = new HashMap<>();
        } else {
            map = builder.callInvite.callInviteMessage;
        }
        this.callInviteMessage = map;
        this.platformInfo = new PlatformInfo();
        this.callMessageListener = builder.callMessageListener;
        if (builder.audioOptions == null) {
            audioOptions = new AudioOptions.Builder().build();
        } else {
            audioOptions = builder.audioOptions;
        }
        this.audioOptions = audioOptions;
    }

    private long createNativeAcceptOptionsBuilder() {
        checkAudioTracksReleased(this.audioTracks);
        return nativeCreate(getLocalAudioTracksArray(), this.iceOptions, this.enableDscp, this.enableIceGatheringOnAnyAddressPorts, getAudioCodecsArray(), this.platformInfo);
    }

    /* loaded from: classes3.dex */
    public static class Builder extends CallOptions.Builder {
        private final CallInvite callInvite;

        @Override // com.twilio.voice.CallOptions.Builder
        /* bridge */ /* synthetic */ CallOptions.Builder audioTracks(List list) {
            return audioTracks((List<LocalAudioTrack>) list);
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public /* bridge */ /* synthetic */ CallOptions.Builder preferAudioCodecs(List list) {
            return preferAudioCodecs((List<AudioCodec>) list);
        }

        public Builder() {
            this.callInvite = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder(CallInvite callInvite, boolean z) {
            Preconditions.checkNotNull(callInvite);
            this.callInvite = callInvite;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.twilio.voice.CallOptions.Builder
        public Builder audioTracks(List<LocalAudioTrack> list) {
            Preconditions.checkNotNull(list, "audioTracks must not be null");
            super.audioTracks(list);
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder iceOptions(IceOptions iceOptions) {
            Preconditions.checkNotNull(iceOptions, "iceOptions must not be null");
            super.iceOptions(iceOptions);
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder enableDscp(boolean z) {
            super.enableDscp(z);
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder enableIceGatheringOnAnyAddressPorts(boolean z) {
            super.enableIceGatheringOnAnyAddressPorts(z);
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder preferAudioCodecs(List<AudioCodec> list) {
            Preconditions.checkNotNull(list, "preferredAudioCodecs must not be null");
            CallOptions.checkAudioCodecs(list);
            super.preferAudioCodecs(list);
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder callMessageListener(Call.CallMessageListener callMessageListener) {
            return (Builder) super.callMessageListener(callMessageListener);
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder audioOptions(AudioOptions audioOptions) {
            Preconditions.checkNotNull(audioOptions, "audioOptions must not be null.");
            super.audioOptions(audioOptions);
            return this;
        }

        public AcceptOptions build() {
            CallOptions.checkAudioTracksReleased(this.audioTracks);
            return new AcceptOptions(this);
        }
    }
}
