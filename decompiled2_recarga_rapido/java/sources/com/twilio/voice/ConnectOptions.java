package com.twilio.voice;

import android.util.Pair;
import com.twilio.voice.AudioOptions;
import com.twilio.voice.Call;
import com.twilio.voice.CallOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConnectOptions extends CallOptions {
    private final String accessToken;
    private Call.EventListener eventListener;
    private final Map<String, String> params;

    private native long nativeCreate(String str, String[] strArr, String[] strArr2, LocalAudioTrack[] localAudioTrackArr, IceOptions iceOptions, boolean z, boolean z2, AudioCodec[] audioCodecArr, PlatformInfo platformInfo);

    private ConnectOptions() {
        this.accessToken = "";
        this.params = new HashMap();
    }

    private ConnectOptions(Builder builder) {
        List<LocalAudioTrack> arrayList;
        AudioOptions audioOptions;
        this.accessToken = builder.accessToken;
        if (builder.audioTracks != null) {
            arrayList = builder.audioTracks;
        } else {
            arrayList = new ArrayList<>();
        }
        this.audioTracks = arrayList;
        this.iceOptions = builder.iceOptions;
        this.preferredAudioCodecs = builder.preferredAudioCodecs;
        this.params = builder.params == null ? new HashMap<>() : builder.params;
        this.platformInfo = new PlatformInfo();
        this.eventListener = builder.eventListener;
        this.enableDscp = builder.enableDscp;
        this.enableIceGatheringOnAnyAddressPorts = builder.enableIceGatheringOnAnyAddressPorts;
        this.callMessageListener = builder.callMessageListener;
        if (builder.audioOptions == null) {
            audioOptions = new AudioOptions.Builder().build();
        } else {
            audioOptions = builder.audioOptions;
        }
        this.audioOptions = audioOptions;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Map<String, String> getParams() {
        return this.params;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Call.EventListener getEventListener() {
        return this.eventListener;
    }

    private long createNativeConnectOptionsBuilder() {
        checkAudioTracksReleased(this.audioTracks);
        Pair<String[], String[]> mapToArrays = Utils.mapToArrays(this.params);
        return nativeCreate(this.accessToken, (String[]) mapToArrays.first, (String[]) mapToArrays.second, getLocalAudioTracksArray(), this.iceOptions, this.enableDscp, this.enableIceGatheringOnAnyAddressPorts, getAudioCodecsArray(), this.platformInfo);
    }

    /* loaded from: classes3.dex */
    public static class Builder extends CallOptions.Builder {
        private final String accessToken;
        private Map<String, String> params;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.twilio.voice.CallOptions.Builder
        public /* bridge */ /* synthetic */ CallOptions.Builder audioTracks(List list) {
            return audioTracks((List<LocalAudioTrack>) list);
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public /* bridge */ /* synthetic */ CallOptions.Builder preferAudioCodecs(List list) {
            return preferAudioCodecs((List<AudioCodec>) list);
        }

        public Builder(String str) {
            Preconditions.checkNotNull(str, "accessToken must not be null");
            this.accessToken = str;
        }

        public Builder params(Map<String, String> map) {
            Preconditions.checkNotNull(map, "params must not be null");
            this.params = map;
            return this;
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

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder eventListener(Call.EventListener eventListener) {
            this.eventListener = eventListener;
            return this;
        }

        @Override // com.twilio.voice.CallOptions.Builder
        public Builder audioOptions(AudioOptions audioOptions) {
            Preconditions.checkNotNull(audioOptions, "audioOptions must not be null.");
            super.audioOptions(audioOptions);
            return this;
        }

        public ConnectOptions build() {
            CallOptions.checkAudioTracksReleased(this.audioTracks);
            Map<String, String> map = this.params;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    boolean z = true;
                    Preconditions.checkState(entry.getKey() != null, "params entry key should not be null");
                    if (entry.getValue() == null) {
                        z = false;
                    }
                    Preconditions.checkState(z, "params entry value should not be null");
                }
            }
            return new ConnectOptions(this);
        }
    }
}
