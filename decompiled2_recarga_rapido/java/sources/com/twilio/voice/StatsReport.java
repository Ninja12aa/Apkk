package com.twilio.voice;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class StatsReport {
    private final String peerConnectionId;
    private List<LocalAudioTrackStats> localAudioTrackStats = new ArrayList();
    private List<RemoteAudioTrackStats> remoteAudioTrackStats = new ArrayList();
    private List<IceCandidatePairStats> iceCandidatePairStats = new ArrayList();
    private List<IceCandidateStats> iceCandidateStats = new ArrayList();

    StatsReport(String str) {
        this.peerConnectionId = str;
    }

    public String getPeerConnectionId() {
        return this.peerConnectionId;
    }

    public List<LocalAudioTrackStats> getLocalAudioTrackStats() {
        return this.localAudioTrackStats;
    }

    public List<RemoteAudioTrackStats> getRemoteAudioTrackStats() {
        return this.remoteAudioTrackStats;
    }

    public List<IceCandidatePairStats> getIceCandidatePairStats() {
        return this.iceCandidatePairStats;
    }

    public List<IceCandidateStats> getIceCandidateStats() {
        return this.iceCandidateStats;
    }

    void addIceCandidatePairStats(IceCandidatePairStats iceCandidatePairStats) {
        this.iceCandidatePairStats.add(iceCandidatePairStats);
    }

    void addIceCandidateStats(IceCandidateStats iceCandidateStats) {
        this.iceCandidateStats.add(iceCandidateStats);
    }

    void addLocalAudioTrackStats(LocalAudioTrackStats localAudioTrackStats) {
        this.localAudioTrackStats.add(localAudioTrackStats);
    }

    void addAudioTrackStats(RemoteAudioTrackStats remoteAudioTrackStats) {
        this.remoteAudioTrackStats.add(remoteAudioTrackStats);
    }
}
