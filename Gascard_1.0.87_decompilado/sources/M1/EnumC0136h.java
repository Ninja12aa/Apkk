package M1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0136h {
    Login(0),
    Share(1),
    Message(2),
    Like(3),
    GameRequest(4),
    AppGroupCreate(5),
    AppGroupJoin(6),
    AppInvite(7),
    DeviceShare(8),
    GamingFriendFinder(9),
    GamingGroupIntegration(10),
    Referral(11),
    GamingContextCreate(12),
    GamingContextSwitch(13),
    GamingContextChoose(14),
    TournamentShareDialog(15),
    TournamentJoinDialog(16);

    private final int offset;

    EnumC0136h(int i6) {
        this.offset = i6;
    }

    public final int a() {
        t1.s sVar = t1.s.f12996a;
        AbstractC0138j.m();
        return t1.s.f13004i + this.offset;
    }
}
