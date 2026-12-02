package zendesk.chat;

/* loaded from: classes3.dex */
public class NetworkConnectivity extends ObservableData<State> {

    /* loaded from: classes3.dex */
    public enum State {
        CONNECTED,
        DISCONNECTED
    }

    public NetworkConnectivity() {
        setData(State.CONNECTED);
    }
}
