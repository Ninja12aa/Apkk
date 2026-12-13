package q1;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends AbstractC1154b {

    /* renamed from: a, reason: collision with root package name */
    public final long f15431a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15432b;

    /* renamed from: c, reason: collision with root package name */
    public final List f15433c;

    public d(long j9, long j10, List list) {
        this.f15431a = j9;
        this.f15432b = j10;
        this.f15433c = Collections.unmodifiableList(list);
    }

    @Override // q1.AbstractC1154b
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.f15431a);
        sb.append(", programSplicePlaybackPositionUs= ");
        return U4.e.j(sb, this.f15432b, " }");
    }
}
