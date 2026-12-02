package zendesk.chat;

/* loaded from: classes3.dex */
public final class ObservationToken<T> {
    private final ObservableData<T> observableData;
    private final Observer<T> observer;

    public static <T> ObservationToken<T> create(ObservableData<T> observableData, Observer<T> observer, boolean z) {
        return new ObservationToken<>(observableData, observer, z);
    }

    private ObservationToken(ObservableData<T> observableData, Observer<T> observer, boolean z) {
        this.observableData = observableData;
        this.observer = observer;
        observableData.addObserver(observer);
        if (!z || observableData.getData() == null) {
            return;
        }
        observer.update(observableData.getData());
    }

    public void cancel() {
        this.observableData.removeObserver(this.observer);
    }
}
