package com.facebook.appevents.gps.topics;

/* loaded from: classes.dex */
public final class TopicData {
    private final long modelVersion;
    private final long taxonomyVersion;
    private final int topicId;

    public TopicData(long j, long j6, int i5) {
        this.taxonomyVersion = j;
        this.modelVersion = j6;
        this.topicId = i5;
    }

    public static /* synthetic */ TopicData copy$default(TopicData topicData, long j, long j6, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j = topicData.taxonomyVersion;
        }
        long j7 = j;
        if ((i6 & 2) != 0) {
            j6 = topicData.modelVersion;
        }
        long j8 = j6;
        if ((i6 & 4) != 0) {
            i5 = topicData.topicId;
        }
        return topicData.copy(j7, j8, i5);
    }

    public final long component1() {
        return this.taxonomyVersion;
    }

    public final long component2() {
        return this.modelVersion;
    }

    public final int component3() {
        return this.topicId;
    }

    public final TopicData copy(long j, long j6, int i5) {
        return new TopicData(j, j6, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopicData)) {
            return false;
        }
        TopicData topicData = (TopicData) obj;
        return this.taxonomyVersion == topicData.taxonomyVersion && this.modelVersion == topicData.modelVersion && this.topicId == topicData.topicId;
    }

    public final long getModelVersion() {
        return this.modelVersion;
    }

    public final long getTaxonomyVersion() {
        return this.taxonomyVersion;
    }

    public final int getTopicId() {
        return this.topicId;
    }

    public int hashCode() {
        return Integer.hashCode(this.topicId) + ((Long.hashCode(this.modelVersion) + (Long.hashCode(this.taxonomyVersion) * 31)) * 31);
    }

    public String toString() {
        return "TopicData(taxonomyVersion=" + this.taxonomyVersion + ", modelVersion=" + this.modelVersion + ", topicId=" + this.topicId + ')';
    }
}
