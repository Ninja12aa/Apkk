package zendesk.chat;

import zendesk.chat.ChatSocketConnection;
import zendesk.chat.DnModels;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ConnectionStateMachine extends ObservableData<ConnectionStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectionStateMachine() {
        setData(ConnectionStatus.DISCONNECTED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onWsStateChange(ChatSocketConnection.State state) {
        int i = AnonymousClass1.$SwitchMap$zendesk$chat$ConnectionStatus[getData().ordinal()];
        if (i == 1 || i == 2) {
            if (AnonymousClass1.$SwitchMap$zendesk$chat$ChatSocketConnection$State[state.ordinal()] != 1) {
                return;
            }
            setData(ConnectionStatus.CONNECTING);
        } else if (i == 3) {
            if (AnonymousClass1.$SwitchMap$zendesk$chat$ChatSocketConnection$State[state.ordinal()] != 2) {
                return;
            }
            setData(ConnectionStatus.DISCONNECTED);
        } else if (i == 4 && state == ChatSocketConnection.State.CLOSED) {
            setData(ConnectionStatus.DISCONNECTED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDnStatusChange(DnModels.Connection.Status status) {
        int i = AnonymousClass1.$SwitchMap$zendesk$chat$ConnectionStatus[getData().ordinal()];
        if ((i == 4 || i == 5) && AnonymousClass1.$SwitchMap$zendesk$chat$DnModels$Connection$Status[status.ordinal()] == 1) {
            setData(ConnectionStatus.CONNECTED);
        }
    }

    /* renamed from: zendesk.chat.ConnectionStateMachine$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$ChatSocketConnection$State;
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$ConnectionStatus;
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$DnModels$Connection$Status;

        static {
            int[] iArr = new int[DnModels.Connection.Status.values().length];
            $SwitchMap$zendesk$chat$DnModels$Connection$Status = iArr;
            try {
                iArr[DnModels.Connection.Status.REATTACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[ConnectionStatus.values().length];
            $SwitchMap$zendesk$chat$ConnectionStatus = iArr2;
            try {
                iArr2[ConnectionStatus.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$chat$ConnectionStatus[ConnectionStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$chat$ConnectionStatus[ConnectionStatus.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$zendesk$chat$ConnectionStatus[ConnectionStatus.CONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$chat$ConnectionStatus[ConnectionStatus.RECONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[ChatSocketConnection.State.values().length];
            $SwitchMap$zendesk$chat$ChatSocketConnection$State = iArr3;
            try {
                iArr3[ChatSocketConnection.State.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$zendesk$chat$ChatSocketConnection$State[ChatSocketConnection.State.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
