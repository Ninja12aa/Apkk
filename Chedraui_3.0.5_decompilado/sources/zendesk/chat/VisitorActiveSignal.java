package zendesk.chat;

import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
class VisitorActiveSignal implements Observer<ConnectionStatus> {
    private static final long INITIAL_DELAY = TimeUnit.MINUTES.toMillis(0);
    private static final long INTERVAL = TimeUnit.MINUTES.toMillis(1);
    private boolean active;
    private final VisitorActiveRunnable activeRunnable;
    private final ConnectionStateMachine connectionStateMachine;
    private final ScheduledExecutorService scheduledExecutorService;
    private ScheduledFuture scheduledFuture;

    static VisitorActiveSignal create(Connection connection, ConnectionStateMachine connectionStateMachine, ScheduledExecutorService scheduledExecutorService) {
        return new VisitorActiveSignal(connectionStateMachine, scheduledExecutorService, new VisitorActiveRunnable(connection));
    }

    VisitorActiveSignal(ConnectionStateMachine connectionStateMachine, ScheduledExecutorService scheduledExecutorService, VisitorActiveRunnable visitorActiveRunnable) {
        this.scheduledExecutorService = scheduledExecutorService;
        this.activeRunnable = visitorActiveRunnable;
        this.connectionStateMachine = connectionStateMachine;
        ObservationToken.create(connectionStateMachine, this, true);
    }

    @Override // zendesk.chat.Observer
    public void update(ConnectionStatus connectionStatus) {
        performUpdate(this.active, connectionStatus);
    }

    void setVisitorActive(boolean z) {
        if (this.active == z) {
            return;
        }
        performUpdate(z, this.connectionStateMachine.getData());
        this.active = z;
    }

    private void performUpdate(boolean z, ConnectionStatus connectionStatus) {
        if (z && connectionStatus == ConnectionStatus.CONNECTED) {
            this.scheduledFuture = this.scheduledExecutorService.scheduleAtFixedRate(this.activeRunnable, INITIAL_DELAY, INTERVAL, TimeUnit.MILLISECONDS);
            return;
        }
        ScheduledFuture scheduledFuture = this.scheduledFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.scheduledFuture = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class VisitorActiveRunnable extends TimerTask {
        private final Connection connection;

        private VisitorActiveRunnable(Connection connection) {
            this.connection = connection;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.connection.send(DnUpdateModels.createVisitorActive(), null);
        }
    }
}
