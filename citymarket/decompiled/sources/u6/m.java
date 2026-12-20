package u6;

/* loaded from: classes.dex */
public class m implements l6.l {
    @Override // l6.l
    public String a(String str) {
        if (!h2.b.y()) {
            return b2.a.f5233a.e();
        }
        return h2.b.q().y("language|" + str, "culture", null);
    }

    @Override // l6.l
    public boolean b() {
        if (h2.b.y()) {
            return h2.b.q().B();
        }
        return false;
    }
}
