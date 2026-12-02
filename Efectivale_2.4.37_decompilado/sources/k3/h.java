package k3;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
