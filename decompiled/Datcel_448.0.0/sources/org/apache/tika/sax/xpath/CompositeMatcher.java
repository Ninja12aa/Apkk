package org.apache.tika.sax.xpath;

/* loaded from: classes.dex */
public class CompositeMatcher extends Matcher {

    /* renamed from: a, reason: collision with root package name */
    private final Matcher f14723a;

    /* renamed from: b, reason: collision with root package name */
    private final Matcher f14724b;

    public CompositeMatcher(Matcher matcher, Matcher matcher2) {
        this.f14723a = matcher;
        this.f14724b = matcher2;
    }

    @Override // org.apache.tika.sax.xpath.Matcher
    public Matcher descend(String str, String str2) {
        Matcher descend = this.f14723a.descend(str, str2);
        Matcher descend2 = this.f14724b.descend(str, str2);
        Matcher matcher = Matcher.FAIL;
        return descend == matcher ? descend2 : descend2 == matcher ? descend : (this.f14723a == descend && this.f14724b == descend2) ? this : new CompositeMatcher(descend, descend2);
    }

    @Override // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String str, String str2) {
        return this.f14723a.matchesAttribute(str, str2) || this.f14724b.matchesAttribute(str, str2);
    }

    @Override // org.apache.tika.sax.xpath.Matcher
    public boolean matchesElement() {
        return this.f14723a.matchesElement() || this.f14724b.matchesElement();
    }

    @Override // org.apache.tika.sax.xpath.Matcher
    public boolean matchesText() {
        return this.f14723a.matchesText() || this.f14724b.matchesText();
    }
}
