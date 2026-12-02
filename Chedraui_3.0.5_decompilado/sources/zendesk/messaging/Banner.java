package zendesk.messaging;

/* loaded from: classes3.dex */
public class Banner {
    private final String buttonText;
    private final Duration duration;
    private final String label;
    private final Position position;

    /* loaded from: classes3.dex */
    public enum Duration {
        SHORT,
        INDEFINITE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum Position {
        BOTTOM
    }

    private Banner(String str, String str2, Position position, Duration duration) {
        this.label = str;
        this.buttonText = str2;
        this.position = position;
        this.duration = duration;
    }

    public String getLabel() {
        return this.label;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public Duration getDuration() {
        return this.duration;
    }

    public Position getPosition() {
        return this.position;
    }

    /* loaded from: classes3.dex */
    public static class Builder {
        private final String label;
        private String buttonText = null;
        private Position position = Position.BOTTOM;
        private Duration duration = Duration.SHORT;

        public Builder(String str) {
            this.label = str;
        }

        public Builder withButtonText(String str) {
            this.buttonText = str;
            return this;
        }

        public Builder setDuration(Duration duration) {
            this.duration = duration;
            return this;
        }

        public Banner build() {
            return new Banner(this.label, this.buttonText, this.position, this.duration);
        }
    }
}
