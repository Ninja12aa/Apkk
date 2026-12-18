package k3;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h extends Exception {
    /* JADX INFO: Access modifiers changed from: protected */
    public h() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str) {
        super(str);
        t1.e.h(str, "Detail message must not be empty");
    }
}
