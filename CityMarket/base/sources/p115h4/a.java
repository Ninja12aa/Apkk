package p115h4;

/* JADX INFO: compiled from: DisplayedIam.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28651b;

    public a(String str, long j10) {
        this.f28650a = str;
        this.f28651b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f28651b != aVar.f28651b) {
            return false;
        }
        String str = aVar.f28650a;
        String str2 = this.f28650a;
        if (str2 != null) {
            return str2.equals(str);
        }
        return str == null;
    }

    public final int hashCode() {
        String str = this.f28650a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j10 = this.f28651b;
        return (iHashCode * 31) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        return "DisplayedIam{campaignId='" + this.f28650a + "', timestamp=" + this.f28651b + '}';
    }
}
